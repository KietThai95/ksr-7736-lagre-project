import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.common.ToastMessage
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
	
'Automated test suite'
'Click Test suite in table'
Page.nav(TestSuitesPage).clickTestSuiteName(automatedTestSuiteName)

'Verify'
'- Total number of test case is 1'
Page.nav(TestSuiteDetailPage).verifyTotalNumberOfTestCase(1)

'Add test case'
Page.nav(TestSuiteDetailPage)
	.clickAddTestCaseTab()
	.selectRepository(automatedTestCase.testProject)
	.clickFolder(automatedTestCase.path)
	.search(automatedTestCase.name)
	.clickAddTestCaseButton(automatedTestCase.name)
	
'Click Add To Test Suite button'
Page.nav(DuplicateTestCasePopUp).clickAddToTestSuiteButton()

'Click Remove test case button'
Page.nav(TestSuiteDetailPage)
	.clickTestCaseListTab()
	.clickRemoveTestCaseButton(automatedTestCase.name)

'Verify'
'- Toast message is displayed'
Page.nav(ToastMessage).verifyMessage("Successfully deleted Test Case from Test Suite")

'Click Remove test case button'
Page.nav(TestSuiteDetailPage).clickRemoveTestCaseButton(automatedTestCase.name)

'Verify'
'- Total number of test case is 0'
'- Test case is not displayed'
Page.nav(TestSuiteDetailPage)
	.verifyTotalNumberOfTestCase(0)
	.verifyTestCaseNotDisplayed(automatedTestCase.name)
	.verifyMessageNoDataToDisplay()
	
'Add cross repo test case'
Page.nav(TestSuiteDetailPage)
	.clickAddTestCaseTab()
	.selectRepository(gitTestCase.testProject)
	.clickFolder(gitTestCase.path)
	.search(gitTestCase.name)
	.clickAddTestCaseButton(gitTestCase.name)
	
'Verify'
'- Warning message is displayed'
Page.nav(TestSuiteDetailPage).verifyWarningMessage("Mixing tests across repos will be supported later. Adding them will cause execution failures now.")

'Verify'
'- Number of test case is correct'
'- Test cases are displayed'
Page.nav(TestSuiteDetailPage)
	.clickTestCaseListTab()
	.verifyTotalNumberOfTestCase(1)
	.verifyTestCaseDisplayed(gitTestCase.name)

'Click Test Suites tab in sidebar'
Page.nav(NavBar).hoverTestsTab().clickTestSuitesTab().hoverExpand()

'Manual test suite'
'Click Katalon Cloud'
Page.nav(TestSuitesPage).clickKatalonCloud()

'Click Test suite in table'
Page.nav(TestSuitesPage).clickTestSuiteName(manualTestSuiteName)

'Verify'
'- Total number of test case is 1'
Page.nav(TestSuiteDetailPage).verifyTotalNumberOfTestCase(1)

'Click Remove test case button'
Page.nav(TestSuiteDetailPage).clickRemoveTestCaseButton(manualTestCase.name)

'Verify'
'- Toast message is displayed'
Page.nav(ToastMessage).verifyMessage("Successfully deleted Test Case from Test Suite")

'Verify'
'- Total number of test case is 0'
'- Test case is not displayed'
Page.nav(TestSuiteDetailPage)
	.verifyTotalNumberOfTestCase(0)
	.verifyTestCaseNotDisplayed(manualTestCase.name)
	.verifyMessageNoDataToDisplay()
	
'Add test case'
Page.nav(TestSuiteDetailPage)
	.clickAddTestCaseTab()
	.selectRepository(manualTestCase.testProject)
	.clickFolder(manualTestCase.path)
	.search(manualTestCase.name)
	.clickAddTestCaseButton(manualTestCase.name)

'Verify'
'- Number of test case is correct'
Page.nav(TestSuiteDetailPage).verifyTotalNumberOfTestCase(1)

'Git test suite'
'Click Test Suites tab in sidebar'
Page.nav(NavBar).hoverTestsTab().clickTestSuitesTab()

'Click Git repository'
Page.nav(TestSuitesPage).clickRepository(gitTestProjectName)
	
'Click Test suite in table'
Page.nav(TestSuitesPage).clickTestSuiteName(gitTestSuiteName)

'Click Add Test Case tab'
Page.nav(TestSuiteDetailPage).clickAddTestCaseTab()

'Click (+) to add test case to test suite'
Page.nav(TestSuiteDetailPage)
	.selectRepository(automatedTestCase.testProject)
	.clickFolder(automatedTestCase.path)
	.search(automatedTestCase.name)
	.clickAddTestCaseButton(automatedTestCase.name)
	
'Verify'
'- Warning message is displayed'
Page.nav(TestSuiteDetailPage).verifyWarningMessage("Mixing tests across repos will be supported later. Adding them will cause execution failures now.")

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
		
	def automatedTestCaseObject = Page.nav(SearchService).searchTestCaseByType("G4_TEST_CASE", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0]
		
	def manualTestCaseObject = Page.nav(SearchService).searchTestCaseByType("MANUAL_TEST_CASE", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0]
		
	def gitTestCaseObject = Page.nav(SearchService).searchTestCaseByName("", gitTestProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0]
		
	automatedTestCase = [
		testProject: automatedTestCaseObject.testProject.name,
		name: automatedTestCaseObject.name,
		path: automatedTestCaseObject.path.replaceFirst("Test Cases", "")
	]
	
	manualTestCase = [
		testProject: manualTestCaseObject.testProject.name,
		name: manualTestCaseObject.name,
		path: manualTestCaseObject.path.replaceFirst("Test Cases", "")
	]
	
	gitTestCase = [
		testProject: gitTestCaseObject.testProject.name,
		name: gitTestCaseObject.name,
		path: gitTestCaseObject.path.replaceFirst("Test Cases", "")
	]
	
	automatedTestSuiteName = "Test Suite (AUTOMATED) 054722 created by Automation - " + new DateTimeUtility().getCurrentDateTime()
	manualTestSuiteName = "Test Suite (MANUAL) 054722 created by Automation - " + new DateTimeUtility().getCurrentDateTime()
	gitTestSuiteName = "Test Suite (Git) 054722 created by Automation - " + new DateTimeUtility().getCurrentDateTime()
		
	def body = [
		"testProjectId": testProjectId,
		"name": automatedTestSuiteName,
		"path": "Test Suites",
		"testSuiteTestType": "AUTOMATED",
		"testCaseIds": [automatedTestCaseObject.id]
	]
	
	Page.nav(TestSuiteService).createTestSuite(testProjectId, body)
	
	body = [
		"testProjectId": testProjectId,
		"name": manualTestSuiteName,
		"path": "Test Suites",
		"testSuiteTestType": "MANUAL",
		"testCaseIds": [manualTestCaseObject.id]
	]
	
	Page.nav(TestSuiteService).createTestSuite(testProjectId, body)
	
	body = [
		"testProjectId": gitTestProjectId,
		"name": gitTestSuiteName,
		"path": "Test Suites",
		"testSuiteTestType": "AUTOMATED",
		"testCaseIds": [gitTestCaseObject.id]
	]
	
	Page.nav(TestSuiteService).createTestSuite(gitTestProjectId, body)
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
	def testSuiteId = Page.nav(SearchService).searchTestSuiteByName(automatedTestSuiteName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Page.nav(TestSuiteService).deleteTestSuite(testProjectId, testSuiteId)
	
	testSuiteId = Page.nav(SearchService).searchTestSuiteByName(manualTestSuiteName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Page.nav(TestSuiteService).deleteTestSuite(testProjectId, testSuiteId)
	
	testSuiteId = Page.nav(SearchService).searchTestSuiteByName(gitTestSuiteName, gitTestProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Page.nav(TestSuiteService).deleteTestSuite(gitTestProjectId, testSuiteId)
}