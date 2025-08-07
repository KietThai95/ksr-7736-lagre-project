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
	
'-- Sort by Name --'
'Get default list of test suite name'
def listOfTestCaseName = Page.nav(TestSuitesPage).getListOfTestSuiteName()

'Click column header: Name'
Page.nav(TestSuitesPage).clickColumnHeader("Name")

'Get list of test suite name'
def ascList = Page.nav(TestSuitesPage).getListOfTestSuiteName()

'Verify'
'- List of test suite name is ascending'
Page.nav(TestSuitesPage).verifyListOfStringAscending(ascList)

'Click column header: Name'
Page.nav(TestSuitesPage).clickColumnHeader("Name")

'Get list of test suite name'
def descList = Page.nav(TestSuitesPage).getListOfTestSuiteName()

'Verify'
'- List of test suite name is descending'
Page.nav(TestSuitesPage).verifyListOfStringDescending(descList)

'Click column header: Name'
Page.nav(TestSuitesPage).clickColumnHeader("Name")

'Verify'
'- List of test suite name is as same as default'
Page.nav(TestSuitesPage).verifyListExactEqual(Page.nav(TestSuitesPage).getListOfTestSuiteName(), listOfTestCaseName)

'-- Sort by Last Updated --'
'Get default list of test suite last updated'
def listOfLastUpdated = Page.nav(TestSuitesPage).getListOfTestSuiteLastUpdated()

'Click column header: Last Updated'
Page.nav(TestSuitesPage).clickColumnHeader("Last Updated")

'Get list of test suite last updated'
ascList = Page.nav(TestSuitesPage).getListOfTestSuiteLastUpdated()

'Verify'
'- List of test suite last updated is ascending'
Page.nav(TestSuitesPage).verifyListOfDateAscending(ascList)

'Click column header: Last Updated'
Page.nav(TestSuitesPage).clickColumnHeader("Last Updated")

'Get list of test suite last updated'
descList = Page.nav(TestSuitesPage).getListOfTestSuiteLastUpdated()

'Verify'
'- List of test suite last updated is descending'
Page.nav(TestSuitesPage).verifyListOfDateDescending(descList)

'Click column header: Last Updated'
Page.nav(TestSuitesPage).clickColumnHeader("Last Updated")

'Verify'
'- List of test suite last updated is as same as default'
Page.nav(TestSuitesPage).verifyListExactEqual(Page.nav(TestSuitesPage).getListOfTestSuiteLastUpdated(), listOfLastUpdated)

'-- Sort by Last Executed --'
'Get default list of test suite last executed'
def listOfLastExecuted = Page.nav(TestSuitesPage).getListOfTestSuiteLastExecuted()

'Click column header: Last Executed'
Page.nav(TestSuitesPage).clickColumnHeader("Last Executed")

'Get list of test suite last executed'
ascList = Page.nav(TestSuitesPage).getListOfTestSuiteLastExecuted()

'Verify'
'- List of test suite last executed is ascending'
Page.nav(TestSuitesPage).verifyListOfDateAscending(ascList)

'Click column header: Last Updated'
Page.nav(TestSuitesPage).clickColumnHeader("Last Executed")

'Get list of test suite last executed'
descList = Page.nav(TestSuitesPage).getListOfTestSuiteLastExecuted()

'Verify'
'- List of test suite last executed is descending'
Page.nav(TestSuitesPage).verifyListOfDateDescending(descList)

'Click column header: Last Updated'
Page.nav(TestSuitesPage).clickColumnHeader("Last Executed")

'Verify'
'- List of test suite last updated is as same as default'
Page.nav(TestSuitesPage).verifyListExactEqual(Page.nav(TestSuitesPage).getListOfTestSuiteLastExecuted(), listOfLastExecuted)

//'-- Sort by Author --'
//'Get default list of test suite author'
//def listOfAuthor = Page.nav(TestSuitesPage).getListOfTestSuiteLastExecuted()
//
//'Click column header: Author'
//Page.nav(TestSuitesPage).clickColumnHeader("Author")
//
//'Get list of test suite author'
//ascList = Page.nav(TestSuitesPage).getListOfTestSuiteLastExecuted()
//
//'Verify'
//'- List of test suite author is ascending'
//Page.nav(TestSuitesPage).verifyListOfStringAscending(ascList)
//
//'Click column header: Author'
//Page.nav(TestSuitesPage).clickColumnHeader("Author")
//
//'Get list of test suite author'
//descList = Page.nav(TestSuitesPage).getListOfTestSuiteLastExecuted()
//
//'Verify'
//'- List of test suite author is descending'
//Page.nav(TestSuitesPage).verifyListOfStringDescending(descList)
//
//'Click column header: Author'
//Page.nav(TestSuitesPage).clickColumnHeader("Author")
//
//'Verify'
//'- List of test suite author is as same as default'
//Page.nav(TestSuitesPage).verifyListExactEqual(Page.nav(TestSuitesPage).getListOfTestSuiteLastExecuted(), listOfAuthor)