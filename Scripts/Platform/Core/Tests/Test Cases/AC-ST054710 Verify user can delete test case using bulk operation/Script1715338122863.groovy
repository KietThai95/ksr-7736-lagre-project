import org.apache.commons.lang.RandomStringUtils

import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.common.ToastMessage
import katalon.pages.platform.tests.DeletePopUp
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

'Click Subfolder'
Page.nav(TestCasesPage).clickSubFolderInTreeView(folderName)

'Hover test case -> Click Kebab menu icon -> Delete option'
Page.nav(TestCasesPage)
	.hoverTestCase(firstTestCaseName)
	.clickTestCaseCheckBox(firstTestCaseName)
	.hoverTestCase(secondTestCaseName)
	.clickTestCaseCheckBox(secondTestCaseName)
	.selectBulkOperationOption("Delete")
	
'Click Delete button'
Page.nav(DeletePopUp).clickDeleteButton()

'Verify'
'- Toast message is displayed'
Page.nav(ToastMessage).verifyMessage("Successfully deleted 2 Test Cases.")

'Verify'
'- Test case is deleted'
Page.nav(TestCasesPage)
	.verifyTestCaseNotVisible(firstTestCaseName)
	.verifyTestCaseNotVisible(secondTestCaseName)

'Hover test case -> Click Kebab menu icon -> Delete option'
Page.nav(TestCasesPage)
	.hoverTestCase(thirdTestCaseName)
	.clickTestCaseCheckBox(thirdTestCaseName)
	.hoverTestCase(fourthTestCaseName)
	.clickTestCaseCheckBox(fourthTestCaseName)
	.selectBulkOperationOption("Delete")

Page.nav(TestCaseService)
	.deleteTestCase(testProjectId, thirdTestCaseId)
	.deleteTestCase(testProjectId, fourthTestCaseId)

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
		
	testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Create Test case to delete'
	firstTestCaseName = "Test Case AC_ST054710 - " + RandomStringUtils.randomAlphabetic(5) + " " + new DateTimeUtility().getCurrentDateTime()
	secondTestCaseName = "Test Case AC_ST054710 - " + RandomStringUtils.randomAlphabetic(5) + " " + new DateTimeUtility().getCurrentDateTime()
	
	def body = [
		"name": firstTestCaseName,
		"path": path,
		"testProject": [
			"id": testProjectId
		],
		"project": [
			"id": user.projectId
		]
	]
	
	Page.nav(TestCaseService).create(body)
	
	body.name = secondTestCaseName
	Page.nav(TestCaseService).create(body)
	
	firstTestCaseId = Page.nav(SearchService).searchTestCaseByName(firstTestCaseName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	secondTestCaseId = Page.nav(SearchService).searchTestCaseByName(secondTestCaseName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Create Test cases for deleting not existent test cases'
	thirdTestCaseName = "Deleted Test Case AC_ST054710 - " + RandomStringUtils.randomAlphabetic(5) + " " + new DateTimeUtility().getCurrentDateTime()
	fourthTestCaseName = "Deleted Test Case AC_ST054710 - " + RandomStringUtils.randomAlphabetic(5) + " " + new DateTimeUtility().getCurrentDateTime()
	
	body.name = thirdTestCaseName
	Page.nav(TestCaseService).create(body)
	
	body.name = fourthTestCaseName
	Page.nav(TestCaseService).create(body)
	
	thirdTestCaseId = Page.nav(SearchService).searchTestCaseByName(thirdTestCaseName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	fourthTestCaseId = Page.nav(SearchService).searchTestCaseByName(fourthTestCaseName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
}

@TearDown
def tearDown() {
	if(isDeleted)
		return
	
	'Delete test case'
	Page.nav(TestCaseService)
		.deleteTestCase(testProjectId, fourthTestCaseId)
		.deleteTestCase(testProjectId, thirdTestCaseId)
		.deleteTestCase(testProjectId, secondTestCaseId)
		.deleteTestCase(testProjectId, firstTestCaseId)
}