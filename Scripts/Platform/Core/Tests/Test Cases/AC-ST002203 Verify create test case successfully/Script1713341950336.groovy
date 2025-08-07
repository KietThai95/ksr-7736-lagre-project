import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.DropdownList
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.CreateTestCasePopUp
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
	.inProject("Platform General")
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Test Cases tab'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(NavBar)
	.hoverTestsTab()
	.clickTestCasesTab()
	.hoverExpand()

'Click on the CREATE button > Test Case'
Page.nav(TestCasesPage).clickCreateButton()
Page.nav(DropdownList).clickItem("Test Case")

'Input Test Case Name(require) > Input Description > Input Precondition'
Page.nav(CreateTestCasePopUp).inputTestCaseName(testCaseName)
							 .inputContentOfTestCase(description, precondition)

'Select location'
Page.nav(CreateTestCasePopUp).selectItemInLocation(folderName)

'Verify'
'- "Selected path" is correct'
Page.nav(CreateTestCasePopUp).verifyLocationPath("Katalon Cloud", folderName)

'Click Create button'
Page.nav(CreateTestCasePopUp).clickCreateButton()

'Validation point'
'The test case is created successfully'
Page.nav(TestCasesPage)
	.verifyTestCaseVisible(testCaseName)
	.verifyTypeOfNewlyCreatedTCDisplayed()
							
'Click on quick access New'
Page.nav(TestCasesPage).filterByAuthor(author).sendEscKey()

'Validation point'
'Test case name is displayed'
'Test Case type of newly created test case is MANUAL'
Page.nav(TestCasesPage).verifyTestCaseVisible(testCaseName)
					   
@SetUp
def setUp() {
	unique = new DateTimeUtility().getCurrentDateTime()
	testCaseName = "Test Case - ${unique}"
	author = "QE Automation Katalon"
	folderName = "API"
}

@TearDown
def tearDown() {
	'Find a user to login'
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole(role)
		.inProject("Platform General")
		.getFirst()
		
	'Login to get the token'
	Page.nav(LoginService)
		.loginWithEncryptedPwd(user.email, user.pwd, user.accountId)
		.getAccessToken()
	
	Page.nav(UserService).getRequestHeader(user.projectId)
	
	'Delete test case'
	Long testProjectId = Page.nav(SearchService).searchTestProjectByName("Katalon Cloud", Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
	
	Long testCaseId = Page.nav(SearchService).searchTestCaseByName(testCaseName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Page.nav(TestCaseService).deleteTestCase(testProjectId, testCaseId)
}