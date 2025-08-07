import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.util.KeywordUtil

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.CreateTestSuitePopUp
import katalon.pages.platform.tests.TestSuitesPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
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
	
'Verify'
'- Pop up is displayed: Title, name input, test suite type, author, total number of test case'
'- Add test case tab is focus'
'- Table of Add test case tab is displayed: Name, Type, Status, Avg. Duration, Author'
Page.nav(CreateTestSuitePopUp)
	.verifyPopUpDisplayed()
	.verifyAddTestCaseTabFocus()
	.verifyAddTestCaseTabDisplayed()
	
'Click Test Case List tab'
Page.nav(CreateTestSuitePopUp)
	.clickTestCaseListTab()
	
'Verify'
'- Test Case List tab is focus'
'- Table of Test Case List tab is displayed: Name, Avg. Duration, Flakiness (%)'
'- Message "There is no data to display" is displayed'
'- Cancel, X buttons are clickable'
'- Create button is not clickable'
Page.nav(CreateTestSuitePopUp)
	.verifyTestCaseListTabFocus()
	.verifyTestCaseListTabDisplayed()
	.verifyMessageNoDataToDisplay()
	.verifyCancelButtonClickable()
	.verifyXBtnClickable()
	.verifyCreateButtonNotClickable()

'Click Add Test Case tab > Input name > Click Folder > Click add test case'
Page.nav(CreateTestSuitePopUp)
	.selectType("MANUAL")
	.clickAddTestCaseTab()
	.inputName(testSuiteName)
	.clickClearFilterButton()
	.search(testCaseName)
	.clickFolder(testCasePath)
	.clickAddTestCaseButton(testCaseName)

'Verify'
'- Create button is clickable'
Page.nav(CreateTestSuitePopUp).verifyCreateButtonClickable()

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
		
	testCase = Page.nav(SearchService).searchTestCaseByName("Verify Home Page", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0]
		
	testCaseName = testCase.name
	testCasePath = testCase.path.replaceFirst("Test Cases", "")
	testSuiteName = "Test Suite 054720 created by Automation - " + new DateTimeUtility().getCurrentDateTime()
}