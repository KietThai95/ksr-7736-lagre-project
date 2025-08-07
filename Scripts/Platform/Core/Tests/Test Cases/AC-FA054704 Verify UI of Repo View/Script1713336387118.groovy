import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.TestCasesPage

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

'Verify'
'- "All repositories" is displayed'
Page.nav(TestCasesPage).verifyAllRepositoriesVisible()	

'Click Repository'
Page.nav(TestCasesPage).clickRepository(repoName)

'Verify'
'- Repository is selected'
Page.nav(TestCasesPage).verifyItemInTreeViewSelected(repoName)

'Verify'
'- Subfolder is displayed in tree view'
Page.nav(TestCasesPage)
	.verifyTestFolderInTreeViewVisible(subFolderName, repoName)

'Verify'
'- Test case data table is visible'
Page.nav(TestCasesPage).verifyTestCaseDataTableVisible()
	
'Click Test Folder in table'
Page.nav(TestCasesPage).clickTestFolderNameInTable(subFolderName)

'Verify'
'- Subfolder is selected'
Page.nav(TestCasesPage).verifyItemInTreeViewSelected(subFolderName)

'Click breadcrumb (Test Cases)'
Page.nav(TestCasesPage).clickBreadCrumbName(repoName)

'Verify'
'- Test Cases folder is selected'
Page.nav(TestCasesPage).verifyItemInTreeViewSelected(repoName)