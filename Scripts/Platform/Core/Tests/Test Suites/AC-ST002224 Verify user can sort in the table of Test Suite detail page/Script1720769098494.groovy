import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.TestSuiteDetailPage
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

'Get first test suite name'
String testSuiteName = Page.nav(TestSuitesPage).getTestSuiteName(1)

'Click test suite name'
Page.nav(TestSuitesPage).clickTestSuiteName(testSuiteName)

'Test Suite Detail page'
'Click Add Test Case tab'
Page.nav(TestSuiteDetailPage).clickAddTestCaseTab()

'Click Folder API > Get list of "Name" and list of "Avg duration" in current table'
Page.nav(TestSuiteDetailPage).clickFolder("API")

'Click the column title Name'
Page.nav(TestSuiteDetailPage).clickColumnHeader("Name")

'Get list of test case name'
def ascList = Page.nav(TestSuiteDetailPage).getListOfTestCaseName()

'Validation point'
'List of name should be sorted ascending order'
Page.nav(TestSuiteDetailPage).verifyListOfStringAscending(ascList)

'Click the column title Name'
Page.nav(TestSuiteDetailPage).clickColumnHeader("Name")

'Get list of test case name'
def descList = Page.nav(TestSuiteDetailPage).getListOfTestCaseName()

'Validation point'
'List of name should be sorted descending order'
Page.nav(TestSuiteDetailPage).verifyListOfStringDescending(descList)

'Click the column title Avg. Duration'
Page.nav(TestSuiteDetailPage).clickColumnHeader("Avg. Duration")

'Get list of Avg. Duration'
descList = Page.nav(TestSuiteDetailPage).getListOfAvgDuration()

'Validation point'
'List of Avg. Duration should be sorted descending order'
Page.nav(TestSuiteDetailPage).verifyListOfStringDescending(descList)

'Click the column title Avg. Duration'
Page.nav(TestSuiteDetailPage).clickColumnHeader("Avg. Duration")

'Get list of Avg. Duration'
ascList = Page.nav(TestSuiteDetailPage).getListOfAvgDuration()

'Validation point'
'List of Avg. Duration should be sorted ascending order'
Page.nav(TestSuiteDetailPage).verifyListOfStringAscending(ascList)