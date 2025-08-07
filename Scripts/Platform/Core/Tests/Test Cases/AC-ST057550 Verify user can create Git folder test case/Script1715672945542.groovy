import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.DropdownList
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.CreateFolderPopUp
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

testFolderName = "AC-ST057550 Automation Folder " + unique
updatedTestFolderName = "_${testFolderName}(),.- updated"

'Select the Repository'
Page.nav(TestCasesPage).clickRepository(repositoryName)

'Create the Folder'
Page.nav(TestCasesPage).clickCreateButton()
Page.nav(DropdownList).clickItem("Folder")

Page.nav(CreateFolderPopUp).inputName(testFolderName)
	.clickCreateBtn()

'Move Test case to Folder'
Page.nav(TestCasesPage).searchTestCase(testCaseName)
	.hoverTestCase(testCaseName)
	.clickTestCaseKebabMenuIcon(testCaseName)
Page.nav(DropdownList).clickItem("Move to")

Page.nav(MoveToPopUp).selectNewFolder(testFolderName)
String gitMsg = Page.nav(MoveToPopUp).getCommitMsg()

Page.nav(MoveToPopUp).clickMoveBtn()

Page.nav(GitHubPage).navigateToGit(gitUrl)
	.verifyCRUDTestCaseCommit(gitMsg)
	.back()

'Move Test case to Folder'
Page.nav(TestCasesPage).searchTestCase(testCaseName)
	.hoverTestCase(testCaseName)
	.clickTestCaseKebabMenuIcon(testCaseName)
Page.nav(DropdownList).clickItem("Move to")

Page.nav(MoveToPopUp).selectNewFolder(repositoryName)

@SetUp
def setUp() {
	unique = new DateTimeUtility().getCurrentDateTime()	
}


