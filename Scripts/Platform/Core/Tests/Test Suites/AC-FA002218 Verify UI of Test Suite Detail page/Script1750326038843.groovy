import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.util.KeywordUtil

import katalon.constants.platform.core.Message
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.DuplicateTestCasePopUp
import katalon.pages.platform.tests.TestSuiteDetailPage
import katalon.pages.platform.tests.TestSuitesPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.tests.TestSuiteService
import katalon.utilities.DateTimeUtility

'Login to get the token'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()
	
'Valid login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Test Suites tab'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(NavBar)
	.hoverTestsTab()
	.clickTestSuitesTab()
	.hoverExpand()
	
'Click Test suite in table'
Page.nav(TestSuitesPage).clickTestSuiteName(testSuiteName)

'Verify'
'- Test suite detail page information is visible: name, type, last updated, test cases, duration, last execution'
'- Schedule, duplicate, delete button is clickable'
'- Tab is clickable'
'- Table of Test Case List tab is visible: Name, Avg. Duration, Flakiness (%)'
Page.nav(TestSuiteDetailPage)
	.verifyTestSuiteDetailVisible(testSuiteName, testSuiteType, ownerName, 1, "-", "-")
	.verifyDeleteButtonClickable()
	.verifyDuplicateButtonClickable()
	.verifyTabClickable()

'Click Run history tab'
Page.nav(TestSuiteDetailPage).clickRunHistoryTab()

'Verify'
'- Run History content is displayed'
Page.nav(TestSuiteDetailPage).verifyRunHistoryContentVisible()

'Click Change history tab'
Page.nav(TestSuiteDetailPage).clickChangeHistoryTab()

'Verify'
'- Change History content is displayed'
Page.nav(TestSuiteDetailPage).verifyChangeHistoryContentVisible()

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
		
	testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	gitTestProjectId = Page.nav(SearchService).searchTestProjectByName(gitTestProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	def testCaseObject = Page.nav(SearchService).searchTestCaseByName("", gitTestProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0]
		
	def testCaseKCObject = Page.nav(SearchService).searchTestCaseByName("", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0]
		
	testCase = [
		"id": testCaseObject.id,
		"name": testCaseObject.name,
		"testProject": testCaseObject.testProject.name,
		"path": testCaseObject.path.replaceFirst("Test Cases", "")
	]
	
	testCaseKatalonCloud = [
		"id": testCaseKCObject.id,
		"name": testCaseKCObject.name,
		"testProject": testCaseKCObject.testProject.name,
		"path": testCaseKCObject.path.replaceFirst("Test Cases", "")
	]
		
	testSuiteName = "Test Suite 054723 created by Automation - " + new DateTimeUtility().getCurrentDateTime()
	testSuiteType = "AUTOMATED"
		
	def body = [
		"testProjectId": testProjectId,
		"name": testSuiteName,
		"path": "Test Suites",
		"testSuiteTestType": testSuiteType,
		"testCaseIds": [testCase.id]
	]
	
	Page.nav(TestSuiteService).createTestSuite(testProjectId, body)
}

@TearDown
def tearDown() {
	'Find a user to login'
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole(role)
		.inProject(project)
		.getFirst()
		
	'Clear data'
	String testSuiteId = Page.nav(SearchService).searchTestSuiteByName(testSuiteName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Page.nav(TestSuiteService).deleteTestSuite(testProjectId, testSuiteId)
}