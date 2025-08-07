import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HeaderBar
import katalon.pages.platform.common.SignInPage

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
						.getCredentials()
						.withRole("Owner")
						.inProject("Quality Engineers")
						.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Verify that users can view the Project selector after logging in success'
Page.nav(HeaderBar).verifyProjectSelectorIsVisible()
