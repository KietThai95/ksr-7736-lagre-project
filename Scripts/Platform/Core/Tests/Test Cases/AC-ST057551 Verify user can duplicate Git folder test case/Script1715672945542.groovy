import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.DropdownList
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.CreateFolderPopUp
import katalon.pages.platform.tests.FolderPopUp
import katalon.pages.platform.tests.GitHubPage
import katalon.pages.platform.tests.MoveToPopUp
import katalon.pages.platform.tests.RenamePopUp
import katalon.pages.platform.tests.TestCasesPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.tests.TestFolderService
import katalon.utilities.DateTimeUtility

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

'Select the Repository'
Page.nav(TestCasesPage).clickRepository(repositoryName)

Page.nav(TestCasesPage).clickTestFolderNameInTable(testFolderName)

List<String> testCaseList = Page.nav(TestCasesPage).getListOfTestCaseName()
System.println(testCaseList)

'Duplicate Folder Test case to Folder'
Page.nav(TestCasesPage).clickRepository(repositoryName)
	.hoverTestFolder(testFolderName)
	.clickTestFolderKebabMenuIcon(testFolderName)
	
Page.nav(DropdownList).clickItem("Duplicate")

String gitMsg = Page.nav(FolderPopUp).getCommitMsg()

Page.nav(FolderPopUp).clickDuplicateBtn()

'Duplicated Test folder number increases'
Page.nav(TestCasesPage)
	.verifyTestFolderVisible(testFolderName + " (1)")
	.clickTestFolderNameInTable(testFolderName + " (1)")
	.verifyTestCaseList(testCaseList)

'Verify the commit at Git page'
Page.nav(GitHubPage).navigateToGit(gitUrl)
	.verifyCRUDTestCaseCommit(gitMsg)

@SetUp
def setUp() {
	unique = new DateTimeUtility().getCurrentDateTime()	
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
		
	testProjectId = Page.nav(SearchService).searchTestProjectByName(repositoryName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Search and delete first folder'
	testFolderId = Page.nav(SearchService).searchTestFolderByName(testFolderName + " (1)", testProjectId, Long.parseLong(user.projectId))
											   .parseResponseBodyToJsonObject()
											   .content[0].id				   
											   
	Page.nav(TestFolderService).deleteTestFolder(testProjectId, testFolderId)
}

