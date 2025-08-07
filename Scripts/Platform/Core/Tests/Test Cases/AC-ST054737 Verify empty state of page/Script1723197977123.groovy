import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.AccessDeniedPage
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NotFoundPage
import katalon.pages.platform.common.SignInPage

'Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole("Owner")
	.inProject("Platform General")
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Home page'
Page.nav(HomePage).navigateTo(user.projectId)

'Navigate to url with invalid path in Tests'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/tests"
Page.nav(HomePage).navigateToUrl(url + "/invalidPath")

'Verify'
'- Show page not found'
Page.nav(NotFoundPage).verifyPageDisplayed()

"Navigate to test cases url with Another user's test case id in Tests"
Page.nav(HomePage).navigateToUrl(url + "/test-cases/1")

'Verify'
'- Show Access Denied page'
Page.nav(AccessDeniedPage).verifyPageDisplayed().verifyMessageDisplayed()

"Navigate to test suites url with Another user's test suite id in Tests"
Page.nav(HomePage).navigateToUrl(url + "/test-suites/1")

'Verify'
'- Show Access Denied page'
Page.nav(AccessDeniedPage).verifyPageDisplayed().verifyMessageDisplayed()