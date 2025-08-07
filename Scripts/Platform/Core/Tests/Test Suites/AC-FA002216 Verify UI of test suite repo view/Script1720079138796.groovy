import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.TestSuitesPage

'Valid login to Platform'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject("Platform General")
	.getFirst()
			
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Test Suites tab'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(NavBar)
	.hoverTestsTab()
	.clickTestSuitesTab()
	.hoverExpand()

'Click Repository'
Page.nav(TestSuitesPage).clickRepository(repoName)
	
'Verify'
'- "All repositories" is displayed'
'- Repository is selected'
Page.nav(TestSuitesPage)
	.verifyAllRepositoriesVisible()
	.verifyItemInTreeViewSelected(repoName)
	
'Verify'
'- Subfolder is displayed in tree view'
Page.nav(TestSuitesPage).verifyTestFolderInTreeViewVisible(subFolderName, repoName)
	
'Verify'
'- Test suite data table is visible'
Page.nav(TestSuitesPage).verifyTestSuiteDataTableVisible()
		
'Click Subfolder in table'
Page.nav(TestSuitesPage).clickTestFolderNameInTable(subFolderName)
	
'Verify'
'- Subfolder is selected'
Page.nav(TestSuitesPage).verifyItemInTreeViewSelected(subFolderName)

'Click breadcrumb'
Page.nav(TestSuitesPage).clickBreadCrumbName(repoName)

'Verify'
'- Repo folder is selected'
Page.nav(TestSuitesPage).verifyItemInTreeViewSelected(repoName)

