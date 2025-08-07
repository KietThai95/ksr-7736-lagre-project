import com.kms.katalon.core.annotation.TearDown

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.DropdownList
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.RenamePopUp
import katalon.pages.platform.tests.TestCasesPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.tests.TestFolderService

'Valid login to Platform'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject("Platform General")
	.getFirst()

Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Test Cases tab'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(NavBar)
	.hoverTestsTab()
	.clickTestCasesTab()
	.hoverExpand()

testFolderName = Page.nav(TestCasesPage).getTestFolderName(1)
updatedTestFolderName = "_${testFolderName}(),.- updated"
'Hover test folder -> Click Kebab menu icon -> Rename option'
Page.nav(TestCasesPage)
	.hoverTestFolder(testFolderName)
	.clickTestFolderKebabMenuIcon(testFolderName)
Page.nav(DropdownList).clickItem("Rename")
	
'Verify'
'Save button cannot clickable'
Page.nav(RenamePopUp).verifySaveBtnNotClickable()

'Input invalid name'
Page.nav(RenamePopUp)
	.inputName(invalidName)
	.verifyInstructionMessage(errorMessage)
	.verifySaveBtnNotClickable()
	
'Input valid name'
Page.nav(RenamePopUp).inputName(updatedTestFolderName)

'Verify'
'- Save button is clickable'
Page.nav(RenamePopUp).verifySaveBtnClickable()

'Click Save button'
Page.nav(RenamePopUp).clickSaveButton()

'Verify'
'- Test folder name is updated'
Page.nav(TestCasesPage).verifyTestFolderVisible(updatedTestFolderName)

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
		
	'Search test project'
	Long testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Search test folder'
	Long testFolderId = Page.nav(SearchService).searchTestFolderByName(updatedTestFolderName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Rename test folder after test'
	Page.nav(TestFolderService).renameTestFolder(testProjectId, [
		"id": testFolderId,
		"name": testFolderName
	])
}
