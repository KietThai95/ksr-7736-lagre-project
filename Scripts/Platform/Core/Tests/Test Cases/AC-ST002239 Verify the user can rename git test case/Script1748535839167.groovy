import static com.kms.katalon.core.testdata.TestDataFactory.findTestData

import com.kms.katalon.core.annotation.TearDown
import com.kms.katalon.core.testdata.TestData

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.DropdownList
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.common.ToastMessage
import katalon.pages.platform.tests.GitHubPage
import katalon.pages.platform.tests.RenamePopUp
import katalon.pages.platform.tests.TestCasesPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.tests.TestCaseService
import katalon.utilities.DateTimeUtility

'Valid login to Platform'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()

Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Test Cases tab'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(NavBar)
	.hoverTestsTab()
	.clickTestCasesTab()
	.hoverExpand()

'Select the Repository'
Page.nav(TestCasesPage).clickRepository(repositoryName).sleepSomeTime()

testCaseName = Page.nav(TestCasesPage).getTestCaseName(1)
updatedTestCaseName = "_${testCaseName}(),.- updated"
	
'Hover test case -> Click Kebab menu icon -> Rename option'
Page.nav(TestCasesPage)
	.clickTestCaseKebabMenuIcon(testCaseName)
Page.nav(DropdownList).clickItem("Rename")

'Verify'
'- Save button is not clickable'
Page.nav(RenamePopUp).verifySaveBtnNotClickable()

'Input invalid name and verify error message'
TestData validate = findTestData("Data Files/Platform/Tests/Test Cases/AC-ST054708")

validate.getAllData().each { row ->
	def invalidName = row[0]?.toString()?.trim() ?: ""
	def errorMessage = row[1]?.toString()?.trim() ?: ""

	Page.nav(RenamePopUp)
		.inputName(invalidName)
		.verifyInstructionMessage(errorMessage)
		.verifySaveBtnNotClickable()
}

'Input valid name and commit message'

Page.nav(RenamePopUp).inputName(updatedTestCaseName)
Page.nav(TestCasesPage).inputCommitMessage("Rename Test Case $unique")
String gitMsg = Page.nav(TestCasesPage).getCommitMsg()

'Verify'
'- Save button is clickable'
Page.nav(RenamePopUp).verifySaveBtnClickable()

'Click Save button'
Page.nav(RenamePopUp).clickSaveButton()

'Verify'
'- Toast message is displayed'
Page.nav(ToastMessage).verifyMessage("Successfully renamed Test Case to '$updatedTestCaseName'.")

'Verify'
'- Test case name is updated'
Page.nav(TestCasesPage).verifyTestCaseVisible(updatedTestCaseName)

Page.nav(GitHubPage).navigateToGit(gitUrl)
	.verifyCRUDTestCaseCommit(gitMsg)
	
@com.kms.katalon.core.annotation.SetUp
def setUp() {
	unique = new DateTimeUtility().getCurrentDateTime()
}
	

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
	Long testProjectId = Page.nav(SearchService).searchTestProjectByName(repositoryName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Search test case'
	Long testCaseId = Page.nav(SearchService).searchTestCaseByName(updatedTestCaseName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Rename test case'
	Page.nav(TestCaseService).renameTestCase(testProjectId, [
		"id": testCaseId,
		"name": testCaseName
	])
}