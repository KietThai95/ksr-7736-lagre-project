import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import external.enums.SprintStatusTypes
import external.services.JiraService
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.plans.PlansPage
import katalon.services.platform.plans.PlansService
import katalon.utilities.DateTimeUtility

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Wait for page is displayed'
WebUI.delay(10)

'Navigate to Project'
Page.nav(HomePage).navigateTo(user.projectId)

'Click Plans tab'
Page.nav(NavBar).clickPlansTab()

'Verify'
'- Empty page: Instrution message'
'- Sync button is not clickable'
if(project.compareTo("Local Agent") == 0) {
	Page.nav(PlansPage)
		.verifyConnectToALMMessage()
		.verifySyncBtnNotClickable()
	return
}

'Verify:'
'- Sprint objects are displayed'
'- Release objects are displayed'
'- Active sprint is highlighted'
'- Active month is highlighted'
'- Sync and Today buttons are clickable'
Page.nav(PlansPage)
	.verifyTimeLineDisplayed()
	.verifySyncBtnClickable()
	.verifyTodayBtnClickable()

'Hover Sprint object'
Page.nav(PlansPage).hoverSprint(sprintName)

'Verify:'
'- Name of Sprint, Status, Start/End Date are displayed'
Page.nav(PlansPage).verifyTooltipDisplayed()

'Hover Released release object'
Page.nav(PlansPage).hoverReleasedRelease()

'Verify:'
'- Name of Sprint, Status, Start/End Date are displayed'
Page.nav(PlansPage).verifyTooltipDisplayed()

'Hover Unreleased release object'
Page.nav(PlansPage).hoverUnreleasedRelease()

'Verify:'
'- Name of Sprint, Status, Start/End Date are displayed'
Page.nav(PlansPage).verifyTooltipDisplayed()

'Click Sprint object'
Page.nav(PlansPage).clickSprint(sprintName)

'Verify:'
'- Name of Sprint, Status, Start/End Date'
'- "Filter Tester" is displayed (as Default)'
'- List of requirements are displayed (Requirement Id, Summary, Status, Number of Test case, Assignee)'
Page.nav(PlansPage)
	.verifySidebarDisplayed()
	.verifyRequirementDisplayed()
	.verifyOpenJiraClickable()

'Click Release object'
Page.nav(PlansPage)
	.clickCloseSidebarButton()
	.clickRelease()

'Verify:'
'- Name of Release, Status, Start/End Date'
'- "Filter Tester" is displayed (as Default)'
'- List of requirements are displayed (Requirement Id, Summary, Status, Number of Test case, Assignee)'
Page.nav(PlansPage)
	.verifySidebarDisplayed()
	.verifyRequirementDisplayed()
	
Page.nav(PlansPage).clickSprint(sprintName)
	
@SetUp
def setUp() {
	if(project.compareTo("Local Agent") == 0) {
		return
	}
	
	sprintName = "AC-FA054739 " + new DateTimeUtility().getCurrentDateTime()
	sprintId = Page.nav(JiraService)
		.createSprint(sprintName)
		.parseResponseBodyToJsonObject().id
		
	Page.nav(JiraService).updateSprint(sprintId, ["state": SprintStatusTypes.ACTIVE.toString()])
	
	'Get sprint name and requirement from Jira'
	def jiraRequirement = Page.nav(JiraService).searchIssueByJQLNotSprintStatus()[0].id
	
	'Add issue to sprint using API'
	Page.nav(JiraService).moveIssueToSprint([jiraRequirement], sprintId)
	
}

@TearDown
def tearDown() {
	Page.nav(JiraService).deleteSprint(sprintId)
}