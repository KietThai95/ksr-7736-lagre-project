import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.common.ToastMessage
import katalon.pages.platform.tests.DeletePopUp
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
	
'Hover test suite -> Click checkboxes -> Delete option'
Page.nav(TestSuitesPage)
	.hoverTestSuite(firstTestSuiteName)
	.clickTestSuiteCheckBox(firstTestSuiteName)
	.clickTestSuiteCheckBox(secondTestSuiteName)
	.selectBulkOperationOption("Delete")
	
'Click Delete button'
Page.nav(DeletePopUp).clickDeleteButton()
	
'Verify'
'- Toast message is displayed'
Page.nav(ToastMessage).verifyMessage("Successfully deleted 2 Test Suites.")

'Verify'
'- Test suites are not displayed'
Page.nav(TestSuitesPage)
	.verifyTestSuiteNotVisible(firstTestSuiteName)
	.verifyTestSuiteNotVisible(secondTestSuiteName)

'Delete test suite using API'
Page.nav(TestSuiteService).deleteTestSuite(testProjectId, deletedTestSuiteId)
isDeleted = true

'Hover test suite -> Click checkboxes -> Delete option'
Page.nav(TestSuitesPage)
	.hoverTestSuite(deletedTestSuiteName)
	.clickTestSuiteCheckBox(deletedTestSuiteName)
	.clickTestSuiteCheckBox(thirdTestSuiteName)
	.selectBulkOperationOption("Delete")
	
'Click Delete button'
Page.nav(DeletePopUp).clickDeleteButton()
	
'Verify'
'- Error message is displayed: "Test suite has been deleted since you last took action. Please reload the page and try again."'
Page.nav(DeletePopUp).verifyErrorMessage("Test suite has been deleted since you last took action. Please reload the page and try again.")
	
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
		
	Long testCaseId = Page.nav(SearchService).searchTestCaseByType("G4_TEST_CASE", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	String testSuiteName = "Test Suite 054725 created by API - " + new DateTimeUtility().getCurrentDateTime()
	firstTestSuiteName = testSuiteName + " (1)"
	secondTestSuiteName = testSuiteName + " (2)"
	thirdTestSuiteName = testSuiteName + " (3)"
	deletedTestSuiteName = "deleted " + testSuiteName
		
	'Create new Test suite to delete'
	def body = [
		"testProjectId": testProjectId,
		"name": firstTestSuiteName,
		"path": "Test Suites",
		"testSuiteTestType": "AUTOMATED",
		"testCaseIds": [
			testCaseId
		]
	]
	
	Page.nav(TestSuiteService).createTestSuite(testProjectId, body)
	
	body.name = secondTestSuiteName
	
	Page.nav(TestSuiteService).createTestSuite(testProjectId, body)
	
	body.name = thirdTestSuiteName
	
	Page.nav(TestSuiteService).createTestSuite(testProjectId, body)
	
	body.name = deletedTestSuiteName
	
	Page.nav(TestSuiteService).createTestSuite(testProjectId, body)
	
	deletedTestSuiteId = Page.nav(SearchService).searchTestSuiteByName(deletedTestSuiteName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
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
	Long testSuiteId = Page.nav(SearchService).searchTestSuiteByName(thirdTestSuiteName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Page.nav(TestSuiteService).deleteTestSuite(testProjectId, testSuiteId)
	
	testSuiteId = Page.nav(SearchService).searchTestSuiteByName(firstTestSuiteName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Page.nav(TestSuiteService).deleteTestSuite(testProjectId, testSuiteId)
	
	testSuiteId = Page.nav(SearchService).searchTestSuiteByName(secondTestSuiteName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
	
	Page.nav(TestSuiteService).deleteTestSuite(testProjectId, testSuiteId)
	
	if(isDeleted)
		return
	
	Page.nav(TestSuiteService).deleteTestSuite(testProjectId, deletedTestSuiteId)
}