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

'The + TEST SUITE button should be displayed and can clickable'
'The Search Test Suite field should be displayed'
'The Test Suite data table should be displayed(NAME, TYPE, LAST UPDATED, LAST EXECUTED, AUTHOR)'
'The filter should be displayed'
Page.nav(TestSuitesPage).verifyCreateButtonClickable()
					    .verifySearchTestSuiteFieldVisible()
					    .verifyTestSuiteDataTableVisible()
					    .verifyFilterVisible()
						.verifyClearFilterBtnClickable()
								
'Click checkbox'
'Bulk operation should be displayed'
String testSuiteName = Page.nav(TestSuitesPage).getTestSuiteName(1)
Page.nav(TestSuitesPage)
	.hoverTestSuite(testSuiteName)
	.clickTestSuiteCheckBox(testSuiteName)
	.verifyBulkOperationVisible()
