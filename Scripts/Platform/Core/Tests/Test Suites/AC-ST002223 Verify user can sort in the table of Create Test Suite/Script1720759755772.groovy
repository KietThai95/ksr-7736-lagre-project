import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.CreateTestSuitePopUp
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

'Click TEST SUITE button to Create test suite'
Page.nav(TestSuitesPage).clickCreateTestSuite()

'Click Add Test Case tab'
Page.nav(CreateTestSuitePopUp).clickAddTestCaseTab()

'Click Folder > Get list of "Name" and list of "Avg duration" in current table'
Page.nav(CreateTestSuitePopUp).clickFolder("API")

'Click the column title Name'
Page.nav(CreateTestSuitePopUp).clickColumnHeader("Name")

'Get list of test case name'
def ascList = Page.nav(CreateTestSuitePopUp).getListOfTestCaseName()

'Validation point'
'List of name should be sorted ascending order'
Page.nav(CreateTestSuitePopUp).verifyListOfStringAscending(ascList)

'Click the column title Name'
Page.nav(CreateTestSuitePopUp).clickColumnHeader("Name")

'Get list of test case name'
def descList = Page.nav(CreateTestSuitePopUp).getListOfTestCaseName()

'Validation point'
'List of name should be sorted descending order'
Page.nav(CreateTestSuitePopUp).verifyListOfStringDescending(descList)

'Click the column title Avg. Duration'
Page.nav(CreateTestSuitePopUp).clickColumnHeader("Avg. Duration")

'Get list of Avg. Duration'
descList = Page.nav(CreateTestSuitePopUp).getListOfAvgDuration()

'Validation point'
'List of Avg. Duration should be sorted descending order'
Page.nav(CreateTestSuitePopUp).verifyListOfStringDescending(descList)

'Click the column title Avg. Duration'
Page.nav(CreateTestSuitePopUp).clickColumnHeader("Avg. Duration")

'Get list of Avg. Duration'
ascList = Page.nav(CreateTestSuitePopUp).getListOfAvgDuration()

'Validation point'
'List of Avg. Duration should be sorted ascending order'
Page.nav(CreateTestSuitePopUp).verifyListOfStringAscending(ascList)