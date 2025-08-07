import org.apache.commons.lang.RandomStringUtils

import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.common.ToastMessage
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
	
'First duplication'
'Hover test suite -> Click Kebab menu icon -> Duplicate option'
Page.nav(TestSuitesPage)
	.hoverTestSuite(firstTestSuiteName)
	.clickTestSuiteCheckBox(firstTestSuiteName)
	.clickTestSuiteCheckBox(secondTestSuiteName)
	.selectBulkOperationOption("Duplicate")
	
'Verify'
'- Toast message is displayed'
Page.nav(ToastMessage)
	.verifyMessage("Duplicating 2 test suites...")
	.verifyMessage("Successfully duplicated 2 Test Suites.")

'Verify'
'- Test cases are duplicated'
'- Duplicated Test case number increases'
Page.nav(TestSuitesPage)
	.verifyTestSuiteVisible(firstTestSuiteName + " (1)")
	.verifyTestSuiteVisible(secondTestSuiteName + " (1)")

'Second duplication'
'Hover test suite -> Click Kebab menu icon -> Duplicate option'
Page.nav(TestSuitesPage)
	.hoverTestSuite(firstTestSuiteName)
	.clickTestSuiteCheckBox(firstTestSuiteName)
	.clickTestSuiteCheckBox(secondTestSuiteName)
	.selectBulkOperationOption("Duplicate")
	
'Verify'
'- Test cases are duplicated'
'- Duplicated Test case number increases'
Page.nav(TestSuitesPage)
	.verifyTestSuiteVisible(firstTestSuiteName + " (2)")
	.verifyTestSuiteVisible(secondTestSuiteName + " (2)")
	
'Rename test suite with 255 characters'
longName = RandomStringUtils.randomAlphabetic(255)
Page.nav(TestSuiteService).renameTestSuite(testProjectId, [
	"id": firstTestSuiteId,
	"name": longName
])

'Hover test suite -> Click Kebab menu icon -> Duplicate option'
Page.nav(TestSuitesPage)
	.refreshPage()
	.hoverTestSuite(longName)
	.clickTestSuiteCheckBox(longName)
	.clickTestSuiteCheckBox(secondTestSuiteName)
	.selectBulkOperationOption("Duplicate")

'Verify'
'- Toast message is displayed'
Page.nav(ToastMessage).verifyMessage("Invalid name! Name cannot exceed 255 characters.")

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
		
	Long testCaseId = Page.nav(SearchService).searchTestCaseByName("", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	firstTestSuiteName = "Test Suite 1 created by API - " + new DateTimeUtility().getCurrentDateTime()
	secondTestSuiteName = "Test Suite 2 created by API - " + new DateTimeUtility().getCurrentDateTime()
		
	'Create first Test suite'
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
	
	firstTestSuiteId = Page.nav(SearchService).searchTestSuiteByName(firstTestSuiteName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Create second Test suite'
	body.name = secondTestSuiteName
	
	Page.nav(TestSuiteService).createTestSuite(testProjectId, body)
	
	secondTestSuiteId = Page.nav(SearchService).searchTestSuiteByName(secondTestSuiteName, testProjectId, Long.parseLong(user.projectId))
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
		
	testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Clear data'
	Page.nav(TestSuiteService).deleteTestSuite(testProjectId, firstTestSuiteId)
	Page.nav(TestSuiteService).deleteTestSuite(testProjectId, secondTestSuiteId)
		
	'Delete test suites with suffixes (1)'
	firstTestSuiteId = Page.nav(SearchService).searchTestSuiteByName(firstTestSuiteName + " (1)", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	secondTestSuiteId = Page.nav(SearchService).searchTestSuiteByName(secondTestSuiteName + " (1)", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Page.nav(TestSuiteService)
		.deleteTestSuite(testProjectId, firstTestSuiteId)
		.deleteTestSuite(testProjectId, secondTestSuiteId)
		
	'Delete test suites with suffixes (2)'
	firstTestSuiteId = Page.nav(SearchService).searchTestSuiteByName(firstTestSuiteName + " (2)", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	secondTestSuiteId = Page.nav(SearchService).searchTestSuiteByName(secondTestSuiteName + " (2)", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Page.nav(TestSuiteService)
		.deleteTestSuite(testProjectId, firstTestSuiteId)
		.deleteTestSuite(testProjectId, secondTestSuiteId)
}