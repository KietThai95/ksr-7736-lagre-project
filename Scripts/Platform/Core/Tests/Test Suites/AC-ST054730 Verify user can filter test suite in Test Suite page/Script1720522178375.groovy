import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.TestSuitesPage

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject("Platform General")
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Test Suites tab'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(NavBar)
	.hoverTestsTab()
	.clickTestSuitesTab()
	.hoverExpand()
	
'Click Type > Automated'
Page.nav(TestSuitesPage)
	.clickFilter("Type")
	.selectFilterOption("Manual")
	.pressEsc()

'Verify'
'- Manual test suite is not displayed'
'- Clear filter button is clickable'
Page.nav(TestSuitesPage)
	.verifyAutomatedTestSuiteNotVisible()
	.verifyManualTestSuiteVisible()
	.verifyClearFilterBtnClickable()

'Click Type > Manual'
Page.nav(TestSuitesPage)
	.clickFilter("Manual")
	.selectFilterOption("Manual")
	.selectFilterOption("Automated")
	.pressEsc()

'Verify'
'- Manual test suite is not displayed'
Page.nav(TestSuitesPage)
	.verifyManualTestSuiteNotVisible()
	.verifyAutomatedTestSuiteVisible()

'Select Author'
Page.nav(TestSuitesPage)
	.clickFilter("Author")
	.selectFilterOption(author)
	.pressEsc()

'Verify'
'- Test suite author is correct'
Page.nav(TestSuitesPage)
	.verifyTestSuiteAuthorVisible(author)
	.verifyManualTestSuiteNotVisible()

'Select Author'
Page.nav(TestSuitesPage)
	.clickFilter(author)
	.selectFilterOption(author)
	.selectFilterOption("Katalon")
	.pressEsc()

'Verify'
'- Test suite author is not displayed'
Page.nav(TestSuitesPage).verifyTestSuiteAuthorNotVisible(author)

'Click Clear Filter button'
Page.nav(TestSuitesPage).clickClearFilterButton()