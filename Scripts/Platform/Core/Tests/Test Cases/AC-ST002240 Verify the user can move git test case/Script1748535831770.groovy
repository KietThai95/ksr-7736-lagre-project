import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.DropdownList
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.common.ToastMessage
import katalon.pages.platform.tests.GitHubPage
import katalon.pages.platform.tests.MoveToPopUp
import katalon.pages.platform.tests.TestCasesPage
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
	
'Select the Repository'
Page.nav(TestCasesPage).clickRepository(repositoryName)

'Click folder'
Page.nav(TestCasesPage).clickTestFolderNameInTable(folderName)
WebUI.delay(2)

testCaseName = Page.nav(TestCasesPage).getTestCaseName(1)

'Hover test case -> Click Kebab menu icon -> Move to option'
Page.nav(TestCasesPage)
	.clickTestCaseKebabMenuIcon(testCaseName)
Page.nav(DropdownList).clickItem("Move to")

'Input commit message'
Page.nav(TestCasesPage).inputCommitMessage("Move Test Case $unique")
String gitMsg = Page.nav(TestCasesPage).getCommitMsg()
	
'Select Folder -> Click Move button'
Page.nav(MoveToPopUp).selectNewFolder(testFolderName).clickMoveBtn()

'Verify'
'- Toast message is displayed'
Page.nav(ToastMessage).verifyMessage("Successfully moved Test Case '$testCaseName'.")

'Verify'
'- Test case is displayed'
Page.nav(TestCasesPage).verifyTestCaseVisible(testCaseName)

Page.nav(GitHubPage).navigateToGit(gitUrl)
	.verifyCRUDTestCaseCommit(gitMsg)
Page.nav(GitHubPage).back()

'Move Test case back to previous folder'
WebUI.delay(5)
Page.nav(TestCasesPage).searchTestCase(testCaseName)
	.clickTestCaseKebabMenuIcon(testCaseName)
Page.nav(DropdownList).clickItem("Move to")

Page.nav(MoveToPopUp).selectNewFolder(folderName)

@SetUp
def setUp() {
	unique = new DateTimeUtility().getCurrentDateTime()
}