import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.model.FailureHandling

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.executions.ExecutionsPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.executions.SchedulesService

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)
Page.nav(HomePage).navigateTo(user.projectId)

'Navigate to Plans page'
Page.nav(ExecutionsPage).navigateTo(user.projectId)

'Verify'
'- Create button is clickable'
'- Toolbar is displayed'
'- Date is displayed'
'- Sprint is displayed'
'- Test run attribute is displayed'
Page.nav(ExecutionsPage)
	.verifyCreateButtonClickable()
	.verifyToolbarVisible()
	.verifyDateVisible(today + " (TODAY)")
	.verifySprintVisible(today, "", false)
	.verifyScheduleRunAttribute()
	.verifyScheduleRunTooltip()
	.verifyTestRunIsRecurring(testRunName)
	.verifyTestRunActionButtonIsVisible()

'Click Create button'
Page.nav(ExecutionsPage).clickCreateButton()

'Verify'
'- Option list is displayed'
Page.nav(ExecutionsPage).verifyCreateOptionListVisible()

@SetUp
def setUp() {
	'Pre-condition: Find a user to log in'
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole(role)
		.inProject(project)
		.getFirst()

	'Login to get the token'
	Page.nav(LoginService)
		.loginWithEncryptedPwd(user.email, user.pwd, user.accountId)
		.getAccessToken()

	Page.nav(UserService).getRequestHeader(user.projectId)
	
	ZonedDateTime zonedToday = ZonedDateTime.now().withZoneSameInstant(ZoneOffset.UTC)
	int year = zonedToday.year
	int month = zonedToday.monthValue
	int day = zonedToday.dayOfMonth
	ZonedDateTime startOfDay = ZonedDateTime.of(year, month, day, 0, 1, 1, 0, ZoneOffset.UTC).minusHours(7)
	ZonedDateTime endOfDay = ZonedDateTime.of(year, month, day, 23, 59, 59, 0, ZoneOffset.UTC).minusHours(7)
	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy")
	today = zonedToday.format(formatter).toUpperCase()
	''
	def testRuns = Page.nav(SchedulesService).getTestRuns(startOfDay.toString(), endOfDay.toString())
		.parseResponseBodyToJsonObject()
	
	if(!testRuns.isEmpty())
	{
		testRunName = testRuns[0].name
	} else {
		Long projectId = Long.parseLong(user.projectId)
		Long testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, projectId)
			.parseResponseBodyToJsonObject()
			.content[0].id
		Long executionProfileId = Page.nav(SearchService).searchExecutionProfileByTestProjectId(testProjectId, projectId)
			.parseResponseBodyToJsonObject()
			.content[0].id
		Long testSuiteId = Page.nav(SearchService).searchTestSuiteByName("", testProjectId, projectId)
			.parseResponseBodyToJsonObject()
			.content[0].id
		
		testRunName = "AC-FA054746 Test Run by Automation"
		String scheduleTime = ZonedDateTime.now().plusHours(5).withZoneSameInstant(ZoneOffset.UTC).toString()
		Page.nav(SchedulesService)
			.createVisualSchedule(testRunName, testProjectId, testSuiteId, executionProfileId)
	}
}