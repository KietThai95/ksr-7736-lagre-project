import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.fw.lib.BasePage
'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
						.getCredentials()
						.withRole("Owner")
						.inProject("Quality Engineers")
						.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Verify that users can see the navigation bar then expand/ collapse it success'
Page.nav(NavBar).verifyNavBarVisible()
				.expand()
				.verifyCollapseIconIsDisplayed()
				.collapse()
				.verifyExpandIconIsDisplayed()
