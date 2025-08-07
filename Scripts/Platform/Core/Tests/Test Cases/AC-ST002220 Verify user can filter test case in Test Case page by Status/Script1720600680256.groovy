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
					   
'In Katalon Cloud > Filter test case by Status: Draft, Ready To Review, In Review, Published, Inactive and verify list of test case displays correctly'
Page.nav(TestCasesPage).filterByStatus("Draft")
					   .pressEsc()
					   .verifyListTestCaseMatchStatusDisplay("DRAFT")
					   .resetFilter()
					   .filterByStatus("Ready To Review")
					   .pressEsc()
					   .verifyListTestCaseMatchStatusDisplay("READY TO REVIEW")
					   .resetFilter()
					   .filterByStatus("In Review")
					   .pressEsc()
					   .verifyListTestCaseMatchStatusDisplay("IN REVIEW")
					   .resetFilter()
					   .filterByStatus("Published")
					   .pressEsc()
					   .verifyListTestCaseMatchStatusDisplay("PUBLISHED")
					   .resetFilter()
					   .filterByStatus("Inactive")
					   .pressEsc()
					   .verifyListTestCaseMatchStatusDisplay("INACTIVE")

'In Git Repo > Filter test case by Status: Draft, Ready To Review, In Review, Published, Inactive and verify list of test case displays correctly'
Page.nav(TestCasesPage).clickRepository("Demo-Bulk-Operation")
					   .filterByStatus("Draft")
					   .pressEsc()
					   .verifyListTestCaseMatchStatusDisplay("DRAFT")
					   .resetFilter()
					   .filterByStatus("Ready To Review")
					   .pressEsc()
					   .verifyListTestCaseMatchStatusDisplay("READY TO REVIEW")
					   .resetFilter()
					   .filterByStatus("In Review")
					   .pressEsc()
					   .verifyListTestCaseMatchStatusDisplay("IN REVIEW")
					   .resetFilter()
					   .filterByStatus("Published")
					   .pressEsc()
					   .verifyListTestCaseMatchStatusDisplay("PUBLISHED")
					   .resetFilter()
					   .filterByStatus("Inactive")
					   .pressEsc()
					   .verifyListTestCaseMatchStatusDisplay("INACTIVE")			  