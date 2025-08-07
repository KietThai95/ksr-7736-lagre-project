import org.apache.commons.lang.RandomStringUtils

import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.DropdownList
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.common.ToastMessage
import katalon.pages.platform.tests.DeletePopUp
import katalon.pages.platform.tests.GitHubPage
import katalon.pages.platform.tests.TestCasesPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.tests.TestCaseService
import katalon.utilities.DateTimeUtility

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

'Hover test case -> Click Kebab menu icon -> Delete option'
Page.nav(TestCasesPage)
	.hoverTestCase(testCaseName)
	.clickTestCaseKebabMenuIcon(testCaseName)
Page.nav(DropdownList).clickItem("Delete")
	
'Click Delete button'
Page.nav(DeletePopUp).clickDeleteButton()

'Verify'
'- Toast message is displayed'
Page.nav(ToastMessage).verifyMessage("Successfully deleted Test Case '$testCaseName'.")

'Verify'
'- Test case is deleted'
Page.nav(TestCasesPage).verifyTestCaseNotVisible(testCaseName)

'Hover test case -> Click Kebab menu icon -> Delete option'
Page.nav(TestCasesPage)
	.hoverTestCase(deletedTestCaseName)
	.clickTestCaseKebabMenuIcon(deletedTestCaseName)
Page.nav(DropdownList).clickItem("Delete")
	
'Use API to delete test case before perform delete action'
Page.nav(TestCaseService).deleteTestCase(testProjectId, deletedTestCaseId)

isDeleted = true

'Click Delete button'
Page.nav(DeletePopUp).clickDeleteButton()

'Verify'
'- Error message is displayed'
Page.nav(DeletePopUp).verifyErrorMessage("Test case has been deleted since you last took action. Please reload the page and try again.")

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
	
	unique = new DateTimeUtility().getCurrentDateTime() 
		
	testCaseName = "Test Case AC-ST054709 - " + RandomStringUtils.randomNumeric(5) + " " + unique 
	deletedTestCaseName = "Deleted Test Case AC-ST054709 - " + RandomStringUtils.randomNumeric(5) + " " + unique
	
	testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Create first Test case to delete'
	def body = [
		"name": testCaseName,
		"path": path,
		"testProject": [
			"id": testProjectId
		],
		"project": [
			"id": user.projectId
		]
	]
	
	Page.nav(TestCaseService).create(body)
	
	'Create second Test case to delete'
	body = [
		"name": deletedTestCaseName,
		"path": path,
		"testProject": [
			"id": testProjectId
		],
		"project": [
			"id": user.projectId
		]
	]
	
	Page.nav(TestCaseService).create(body)
	
	testCaseId = Page.nav(SearchService).searchTestCaseByName(testCaseName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	deletedTestCaseId = Page.nav(SearchService).searchTestCaseByName(deletedTestCaseName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
}

@TearDown
def tearDown() {
	if(isDeleted)
		return
	
	'Find a user to login'
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole(role)
		.inProject(project)
		.getFirst()
		
	'Delete test case'
	Page.nav(TestCaseService).deleteTestCase(testProjectId, deletedTestCaseId)
	Page.nav(TestCaseService).deleteTestCase(testProjectId, testCaseId)
	
}