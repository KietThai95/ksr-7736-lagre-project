import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.TestCasesPage

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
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

//Verify search function
'Input some characters that is a part of test case name to search box'
Page.nav(TestCasesPage).searchTestCase(validValue)

'Verify'
'The test case contain the inputted data are shown on the data table'
Page.nav(TestCasesPage).verifyTestCaseDataTableMatchSearchKeywordDisplayCorrectly(testCaseName)

'Click on X button'
Page.nav(TestCasesPage).clickXButton()

'Input invalid data(test case does not exist) to search box'
Page.nav(TestCasesPage).searchTestCase(invalidValue)

'Verify'
'There is no data to display'
Page.nav(TestCasesPage).verifyNoDataMessageVisible()

'Click on X button'
Page.nav(TestCasesPage).clickXButton()

'Input valid data(full test case name) to search box'
Page.nav(TestCasesPage).searchTestCase(testCaseName)

'Verify'
'The inputted data are shown on the data table'
Page.nav(TestCasesPage).verifyTestCaseDataTableMatchSearchKeywordDisplayCorrectly(testCaseName)

//Verify filter function -> Update later