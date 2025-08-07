import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import katalon.enums.platform.tests.TestCaseStatus
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.TestCaseDetailPage
import katalon.pages.platform.tests.TestCasesPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.tests.TestCaseService
import katalon.utilities.DateTimeUtility

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Test Cases tab'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(NavBar)
	.hoverTestsTab()
	.clickTestCasesTab()
	.hoverExpand()

'Click test case name in table'
Page.nav(TestCasesPage)
	.clickSubFolderInTreeView(testCase.path)
	.clickTestCaseName(testCase.name)
	
'Input Description + Pre-condition'
Page.nav(TestCaseDetailPage)
	.inputDescription(description)
	.clickPreConditionIcon()
	.inputPrecondition(preCondition)
	.clickPreConditionIcon()
	.selectStatus(status)
	
'Verify'
'- Description and Pre-condition are corrected'
Page.nav(TestCaseDetailPage)
	.refreshPage()
	.clickPreConditionIcon()
	.verifyDescriptionText(description)
	.verifyPreConditionText(preCondition)
	.verifyStatus(status)

@SetUp
def setUp() {
	'Find a user to login'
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
	
	'Search test case'
	testProjectId = Page.nav(SearchService).searchTestProjectByName("Katalon Cloud", Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
	
	def testCaseObject = Page.nav(SearchService).searchTestCaseByName("", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0]
		
	testCase = [
		"id": testCaseObject.id,
		"name": testCaseObject.name,
		"description": testCaseObject.description,
		"preCondition": testCaseObject.preCondition,
		"status": testCaseObject.status,
		"path": testCaseObject.path.replaceFirst("Test Cases", "")
	]
	
	String suffix = new DateTimeUtility().getCurrentDateTime()
	description = "Description" + suffix
	preCondition = "Pre Condition" + suffix
	status = [TestCaseStatus.DRAFT.toString(),TestCaseStatus.INACTIVE.toString(),TestCaseStatus.PUBLISHED.toString()][new Random().nextInt(2)]
}

@TearDown
def tearDown() {
	Page.nav(TestCaseService)
		.updateDescription(testProjectId, testCase)
		.updatePrecondition(testProjectId, testCase)
		.updateStatus(testProjectId, testCase)
}