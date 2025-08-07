import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.common.ToastMessage
import katalon.pages.platform.tests.CreateTestSuitePopUp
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
	
'Click "TEST SUITE" button to Create test suite'	
Page.nav(TestSuitesPage).clickCreateTestSuite()
	
'Input name > Select automated type > Select repository > Click folder > Click add automated test case'
Page.nav(CreateTestSuitePopUp)
	.inputName(automatedTestSuiteName)
	.selectType("AUTOMATED")
	.selectRepository(testProjectName)
	.clickFolder(automatedTestCase.path)
	.search(automatedTestCase.name)
	.clickAddTestCaseButton(automatedTestCase.name)
	
'Verify'
'- Total number of test case is 1'
Page.nav(CreateTestSuitePopUp).verifyTotalNumberOfTestCase(1)
	
'Click Test Case List tab'
Page.nav(CreateTestSuitePopUp).clickTestCaseListTab()
	
'Verify'
'- Toast message is displayed'
Page.nav(CreateTestSuitePopUp).verifyTestCaseDisplayed(automatedTestCase.name)

'Click Remove test case button'
Page.nav(CreateTestSuitePopUp).clickRemoveTestCaseButton(automatedTestCase.name)

'Verify'
'- Total number of test case is 0'
'- Test case is not displayed'
Page.nav(CreateTestSuitePopUp)
	.verifyTotalNumberOfTestCase(0)
	.verifyTestCaseNotDisplayed(automatedTestCase.name)
	.verifyMessageNoDataToDisplay()

'Click Add Test Case tab > Select repository > Click folder > Click add test case'
Page.nav(CreateTestSuitePopUp)
	.clickAddTestCaseTab()
	.clickAddTestCaseButton(automatedTestCase.name)
	.clickCreateButton()

'Verify'
'- Toast message is displayed'
Page.nav(ToastMessage).verifyMessage("Successfully created new Test Suite")

'Verify'
'- Test suite is displayed'
Page.nav(TestSuitesPage).verifyTestSuiteVisible(automatedTestSuiteName)

'Click Test suite name'
Page.nav(TestSuitesPage).clickTestSuiteName(automatedTestSuiteName)

'Verify'
'- Test suite name is displayed'
'- Test case list tab is focus'
'- Test case name is displayed'
Page.nav(TestSuiteDetailPage)
	.verifyTestSuiteName(automatedTestSuiteName)
	.verifyTestCaseListTabFocus()
	.verifyTestCaseDisplayed(automatedTestCase.name)
	
'Click Test Suites tab in Navbar'
Page.nav(NavBar).hoverTestsTab().clickTestSuitesTab().hoverExpand()

'Click Katalon Cloud repository > Click "TEST SUITE" button to Create test suite'
Page.nav(TestSuitesPage)
	.clickRepository(testProjectName)
	.clickCreateTestSuite()

'Input name > Select manual type > Select repository > Click folder > Click add manual test case'
Page.nav(CreateTestSuitePopUp)
	.inputName(manualTestSuiteName)
	.selectType("MANUAL")
	.selectRepository(testProjectName)
	.clickFolder(manualTestCase.path)
	.search(manualTestCase.name)
	.clickAddTestCaseButton(manualTestCase.name)
	.clickCreateButton()

'Verify'
'- Toast message is displayed'
Page.nav(ToastMessage).verifyMessage("Successfully created new Test Suite")

'Verify'
'- Test suite is displayed'
Page.nav(TestSuitesPage).verifyTestSuiteVisible(manualTestSuiteName)

'Click Test suite name'
Page.nav(TestSuitesPage).clickTestSuiteName(manualTestSuiteName)

'Verify'
'- Test suite name is displayed'
'- Test case list tab is focus'
'- Test case name is displayed'
Page.nav(TestSuiteDetailPage)
	.verifyTestSuiteName(manualTestSuiteName)
	.verifyTestCaseListTabFocus()
	.verifyTestCaseDisplayed(manualTestCase.name)

'Click Test Suites tab in Navbar'
Page.nav(NavBar).hoverTestsTab().clickTestSuitesTab().hoverExpand()

'Click Git repository > Click folder Test Suite > Click Create Test Suite button'
Page.nav(TestSuitesPage)
	.clickRepository(repoName)
	.clickCreateTestSuite()
	
'Input name > Select repository > Click folder > Click add test case'
Page.nav(CreateTestSuitePopUp)
	.inputName(gitTestSuiteName)
	.selectRepository(repoName)
	.clickFolder(gitTestCase.path)
	.search(gitTestCase.name)
	.clickAddTestCaseButton(gitTestCase.name)
	.clickCreateButton()
	
'Verify'
'- Toast message is displayed'
Page.nav(ToastMessage).verifyMessage("Successfully created new Test Suite")

'Verify'
'- Test suite is displayed'
Page.nav(TestSuitesPage).verifyTestSuiteVisible(gitTestSuiteName)

'Click Test suite name'
Page.nav(TestSuitesPage).clickTestSuiteName(gitTestSuiteName)

'Verify'
'- Test suite name is displayed'
'- Test case list tab is focus'
'- Test case name is displayed'
Page.nav(TestSuiteDetailPage)
	.verifyTestSuiteName(gitTestSuiteName)
	.verifyTestCaseListTabFocus()
	.verifyTestCaseDisplayed(gitTestCase.name)
	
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
		
	def automatedTestCaseObject = Page.nav(SearchService).searchTestCaseByType("G4_TEST_CASE", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0]
		
	def manualTestCaseObject = Page.nav(SearchService).searchTestCaseByType("MANUAL_TEST_CASE", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0]
		
	gitTestProjectId = Page.nav(SearchService).searchTestProjectByName(repoName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	def gitTestCaseObject = Page.nav(SearchService).searchTestCaseByName("", gitTestProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0]
		
	automatedTestCase = [
		"name": automatedTestCaseObject.name,
		"path": automatedTestCaseObject.path.replaceFirst("Test Cases", "")
	]
	
	manualTestCase = [
		"name": manualTestCaseObject.name,
		"path": manualTestCaseObject.path.replaceFirst("Test Cases", "")
	]
	
	gitTestCase = [
		"name": gitTestCaseObject.name,
		"path": gitTestCaseObject.path.replaceFirst("Test Cases", "")
	]
	
	manualTestSuiteName = "Test Suite 054719 manual created by Automation - " + new DateTimeUtility().getCurrentDateTime()
	automatedTestSuiteName = "Test Suite 054719 automated created by Automation - " + new DateTimeUtility().getCurrentDateTime()
	gitTestSuiteName = "Test Suite (Git) 054719 created by Automation - " + new DateTimeUtility().getCurrentDateTime()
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