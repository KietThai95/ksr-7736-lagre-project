import org.apache.commons.lang.RandomStringUtils

import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.DropdownList
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.common.ToastMessage
import katalon.pages.platform.tests.DeletePopUp
import katalon.pages.platform.tests.DuplicateTestCasePopUp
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

'Select the Repository'
Page.nav(TestCasesPage).clickRepository(testProjectName)

'Click folder'
Page.nav(TestCasesPage).clickTestFolderNameInTable(folderName)
WebUI.delay(2)

testCaseName = Page.nav(TestCasesPage).getTestCaseName(1)

'Duplicate test case to delete'
'Hover test case -> Click Kebab menu icon -> Duplicate option'
Page.nav(TestCasesPage)
	.searchTestCase(testCaseName)
	.clickTestCaseKebabMenuIcon(testCaseName)
Page.nav(DropdownList).clickItem("Duplicate")
'Click on duplicate button'
Page.nav(DuplicateTestCasePopUp).clickDuplicateBtn()

'Hover test case -> Click Kebab menu icon -> Delete option'
Page.nav(TestCasesPage)
	.hoverTestCase(testCaseName + " (1)")
	.clickTestCaseKebabMenuIcon(testCaseName + " (1)")
Page.nav(DropdownList).clickItem("Delete")

'Input commit message'
Page.nav(TestCasesPage).inputCommitMessage("Delete Test Case $unique")
String gitMsg = Page.nav(TestCasesPage).getCommitMsg()

'Click Delete button'
Page.nav(DeletePopUp).clickDeleteButton()

'Verify'
'- Toast message is displayed'
testCaseName = testCaseName + " (1)"
Page.nav(ToastMessage).verifyMessage("Successfully deleted Test Case '$testCaseName'.")

'Verify'
'- Test case is deleted'
Page.nav(TestCasesPage).verifyTestCaseNotVisible(testCaseName)

Page.nav(GitHubPage).navigateToGit(gitUrl)
	.verifyCRUDTestCaseCommit(gitMsg)

@SetUp
def setUp() {
	unique = new DateTimeUtility().getCurrentDateTime() 
}