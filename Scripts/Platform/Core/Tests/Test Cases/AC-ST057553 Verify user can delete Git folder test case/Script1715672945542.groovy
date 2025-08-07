import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.DropdownList
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.CreateFolderPopUp
import katalon.pages.platform.tests.DeletePopUp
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

'Duplicate Folder Test case to Folder'
Page.nav(TestCasesPage).clickRepository(repositoryName)
	.hoverTestFolder(testFolderName)
	.clickTestFolderKebabMenuIcon(testFolderName)
	
Page.nav(DropdownList).clickItem("Duplicate")
Page.nav(FolderPopUp).clickDuplicateBtn()

'Duplicated Test folder number increases'
Page.nav(TestCasesPage)
	.verifyTestFolderVisible(testFolderName + " (1)")
	.clickTestFolderNameInTable(testFolderName + " (1)")

'Duplicate Folder Test case to Folder'
Page.nav(TestCasesPage).clickRepository(repositoryName)
	.hoverTestFolder(testFolderName + " (1)")
	.clickTestFolderKebabMenuIcon(testFolderName + " (1)")

String gitMsg = Page.nav(FolderPopUp).getCommitMsg()
	
Page.nav(DropdownList).clickItem("Delete")

'Click Delete button'
Page.nav(DeletePopUp).clickDeleteButton()
	
'Verify the commit at Git page'
Page.nav(GitHubPage).navigateToGit(gitUrl)
	.verifyDeleteFolderCommit(gitMsg)
		
@SetUp
def setUp() {
	unique = new DateTimeUtility().getCurrentDateTime()	
}

