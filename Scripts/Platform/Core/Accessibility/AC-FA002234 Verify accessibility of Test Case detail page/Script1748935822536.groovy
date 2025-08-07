import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.TestCaseDetailPage
import katalon.pages.platform.tests.TestCasesPage

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Test Cases tab'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(NavBar)
	.hoverTestsTab()
	.clickTestCasesTab()
	.hoverExpand()
	
'Click first test case and get its status'
testCaseName = Page.nav(TestCasesPage).getTestCaseName(1)
testCaseStatus = Page.nav(TestCasesPage).getTestCaseStatus(testCaseName)
Page.nav(TestCasesPage).clickTestCaseName(testCaseName)

'Check accessibility testing'
Page.nav(TestCaseDetailPage).checkAccessibility()