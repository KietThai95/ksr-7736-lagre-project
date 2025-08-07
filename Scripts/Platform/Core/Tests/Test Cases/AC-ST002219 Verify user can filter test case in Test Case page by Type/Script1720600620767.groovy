import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.TestCasesPage

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole("Owner")
	.inProject("Platform General")
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Test Cases tab'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(NavBar)
	.hoverTestsTab()
	.clickTestCasesTab()
	.hoverExpand()

'Filter test case by Type: Automated/Manual and verify list of test case displays correctly'
Page.nav(TestCasesPage).filterByType("Automated")
					   .pressEsc()
					   .verifyListTestCaseAfterAppliedFilter("AUTOMATED")
					   .resetFilter()
					   .filterByType("Manual")
					   .pressEsc()
					   .verifyListTestCaseAfterAppliedFilter("MANUAL")

'Verify'
'- Location is displayed when filtering'
String testCaseName = Page.nav(TestCasesPage).getTestCaseName(1)
Page.nav(TestCasesPage).verifyTestCaseLocationVisible(testCaseName)
					   
'Git repo > Filter test case by Type: Automated/Manual and verify list of test case displays correctly'
Page.nav(TestCasesPage).clickRepository("Demo-Bulk-Operation")
					   .filterByType("Automated")
					   .pressEsc()
					   .verifyListTestCaseAfterAppliedFilter("AUTOMATED")
					   .resetFilter()
					   .filterByType("Manual")
					   .pressEsc()
					   .verifyListTestCaseAfterAppliedFilter("MANUAL")