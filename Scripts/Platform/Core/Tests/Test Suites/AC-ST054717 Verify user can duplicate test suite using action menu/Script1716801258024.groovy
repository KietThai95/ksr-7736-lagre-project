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
	.hoverTestSuite(testSuiteName)
	.clickTestSuiteKebabMenuIcon(testSuiteName)
	.selectOption("Duplicate")
	
'Verify'
'- Toast message is displayed'
Page.nav(ToastMessage)
	.verifyMessage("Duplicating '$testSuiteName'...")
	.verifyMessage("Successfully duplicated Test Suite '$testSuiteName'.")

'Verify'
'- Test cases are duplicated'
'- Duplicated Test case number increases'
Page.nav(TestSuitesPage).verifyTestSuiteVisible(testSuiteName + " (1)")

'Second duplication'
'Hover test suite -> Click Kebab menu icon -> Duplicate option'
Page.nav(TestSuitesPage)
	.hoverTestSuite(testSuiteName)
	.clickTestSuiteKebabMenuIcon(testSuiteName)
	.selectOption("Duplicate")
	
'Verify'
'- Test cases are duplicated'
'- Duplicated Test case number increases'
Page.nav(TestSuitesPage).verifyTestSuiteVisible(testSuiteName + " (2)")
	
'Rename test suite with 255 characters'
longName = RandomStringUtils.randomAlphabetic(255)
Page.nav(TestSuiteService).renameTestSuite(testProjectId, [
	"id": testSuiteId,
	"name": longName
])

'Refresh page'
Page.nav(TestSuitesPage).refreshPage()

'Hover test suite -> Click Kebab menu icon -> Duplicate option'
Page.nav(TestSuitesPage)
	.hoverTestSuite(longName)
	.clickTestSuiteKebabMenuIcon(longName)
	.selectOption("Duplicate")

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
		
	testSuiteName = "Test Suite created by API - " + new DateTimeUtility().getCurrentDateTime()
		
	'Create new Test suite to delete'
	def body = [
		"testProjectId": testProjectId,
        "name": testSuiteName,
        "path": "Test Suites",
        "testSuiteTestType": "AUTOMATED",
        "testCaseIds": [
            testCaseId
        ]
	]
	
	Page.nav(TestSuiteService).createTestSuite(testProjectId, body)
	
	testSuiteId = Page.nav(SearchService).searchTestSuiteByName(testSuiteName, testProjectId, Long.parseLong(user.projectId))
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
	Page.nav(TestSuiteService).deleteTestSuite(testProjectId, testSuiteId)
		
	firstTestSuiteId = Page.nav(SearchService).searchTestSuiteByName(testSuiteName + " (1)", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Page.nav(TestSuiteService).deleteTestSuite(testProjectId, firstTestSuiteId)
		
	secondTestSuiteId = Page.nav(SearchService).searchTestSuiteByName(testSuiteName + " (2)", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Page.nav(TestSuiteService).deleteTestSuite(testProjectId, secondTestSuiteId)
}