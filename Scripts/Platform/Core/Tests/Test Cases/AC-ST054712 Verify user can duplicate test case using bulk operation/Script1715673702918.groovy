import com.kms.katalon.core.annotation.TearDown

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.common.ToastMessage
import katalon.pages.platform.tests.TestCasesPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.tests.TestCaseService

'Login to get the token'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()
	
'Valid login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Test Cases tab'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(NavBar)
	.hoverTestsTab()
	.clickTestCasesTab()
	.hoverExpand()

'Click folder'
Page.nav(TestCasesPage).clickSubFolderInTreeView(folderName)
	
'Get test case name'
firstTestCaseName = Page.nav(TestCasesPage).getTestCaseName(1)
secondTestCaseName = Page.nav(TestCasesPage).getTestCaseName(2)

'First duplication'
'Hover test case -> Click test case checkboxes -> Duplicate option'
Page.nav(TestCasesPage)
	.hoverTestCase(firstTestCaseName)
	.clickTestCaseCheckBox(firstTestCaseName)
	.hoverTestCase(secondTestCaseName)
	.clickTestCaseCheckBox(secondTestCaseName)
	.selectBulkOperationOption("Duplicate")
	
'Verify'
'- Toast message is displayed'
Page.nav(ToastMessage).verifyMessage("Successfully duplicated 2 Test Cases.")

'Verify'
'- Test cases are duplicated'
Page.nav(TestCasesPage)
	.verifyTestCaseVisible(firstTestCaseName + " (1)")
	.verifyTestCaseVisible(secondTestCaseName + " (1)")

'Second duplication'
'Hover test case -> Click test case checkboxes -> Duplicate option'
Page.nav(TestCasesPage)
	.hoverTestCase(firstTestCaseName)
	.clickTestCaseCheckBox(firstTestCaseName)
	.hoverTestCase(secondTestCaseName)
	.clickTestCaseCheckBox(secondTestCaseName)
	.selectBulkOperationOption("Duplicate")
	
'Verify'
'- Test cases are duplicated'
Page.nav(TestCasesPage)
	.verifyTestCaseVisible(firstTestCaseName + " (2)")
	.verifyTestCaseVisible(secondTestCaseName + " (2)")
	
@TearDown
def tearDown() {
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
		
	Long testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Search and delete test cases'
	Long testCaseId = Page.nav(SearchService).searchTestCaseByName(firstTestCaseName + " (1)", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Page.nav(TestCaseService).deleteTestCase(testProjectId, testCaseId)
		
	testCaseId = Page.nav(SearchService).searchTestCaseByName(secondTestCaseName + " (1)", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Page.nav(TestCaseService).deleteTestCase(testProjectId, testCaseId)
		
	testCaseId = Page.nav(SearchService).searchTestCaseByName(firstTestCaseName + " (2)", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Page.nav(TestCaseService).deleteTestCase(testProjectId, testCaseId)
	
	testCaseId = Page.nav(SearchService).searchTestCaseByName(secondTestCaseName + " (2)", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Page.nav(TestCaseService).deleteTestCase(testProjectId, testCaseId)
}