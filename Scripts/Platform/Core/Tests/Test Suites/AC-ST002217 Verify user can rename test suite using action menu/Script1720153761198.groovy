import com.kms.katalon.core.annotation.TearDown

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.RenamePopUp
import katalon.pages.platform.tests.TestSuitesPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.tests.TestSuiteService

'Valid login to Platform'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()

Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Test Suites tab'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(NavBar)
	.hoverTestsTab()
	.clickTestSuitesTab()
	.hoverExpand()
	
'Hover test suite -> Click Kebab menu icon -> Rename option'
testSuiteName = Page.nav(TestSuitesPage).getTestSuiteName(1)
updatedTestSuiteName = "_${testSuiteName}(),.- updated"

Page.nav(TestSuitesPage)
	.hoverTestSuite(testSuiteName)
	.clickTestSuiteKebabMenuIcon(testSuiteName)
	.selectOption("Rename")
	
'Verify'
'- Save button is not clickable'
Page.nav(RenamePopUp).verifySaveBtnNotClickable()

'Input invalid name'
Page.nav(RenamePopUp)
	.inputName(invalidName)
	.verifyInstructionMessage(errorMessage)
	.verifySaveBtnNotClickable()
	
'Input valid name'
Page.nav(RenamePopUp).inputName(updatedTestSuiteName)

'Verify'
'- Save button is clickable'
Page.nav(RenamePopUp).verifySaveBtnClickable()

'Click Save button'
Page.nav(RenamePopUp).clickSaveButton()

'Verify'
'- Test suite name is updated'
Page.nav(TestSuitesPage).verifyTestSuiteVisible(updatedTestSuiteName)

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
		
	'Search test project'
	Long testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Search test suite'
	Long testSuiteId = Page.nav(SearchService).searchTestSuiteByName(updatedTestSuiteName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Rename test suite'
	Page.nav(TestSuiteService).renameTestSuite(testProjectId, [
		"id": testSuiteId,
		"name": testSuiteName
	])
}