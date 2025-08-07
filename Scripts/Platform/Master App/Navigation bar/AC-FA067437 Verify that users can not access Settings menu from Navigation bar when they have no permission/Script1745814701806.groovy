import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.Breadcrumbs
import katalon.pages.platform.common.HeaderBar
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
						.getCredentials()
						.withRole("User")
						.inProject("Quality Engineers")
						.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Verify that users can not access Settings menu from Navigation bar when they have no permission'
Page.nav(HeaderBar).clickOnProjectSelector()
					.enterProjectName(user.projectName)
					.clickOnAssignedProjectName()

Page.nav(NavBar)
				.verifyNavItemIsClickable("Plans")
				.verifyNavItemIsClickable("Tests")
				.verifyNavItemIsClickable("Assets")
				.verifyNavItemIsClickable("Executions")
				.verifyNavItemIsClickable("Reports")
				.hoverNavItemTab("Settings")
				.verifyTextNoPermissionIsDisplayed()
