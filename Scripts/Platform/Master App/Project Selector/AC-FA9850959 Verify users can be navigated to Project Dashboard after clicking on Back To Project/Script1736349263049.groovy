import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HeaderBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.common.NavBar

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
						.getCredentials()
						.withRole("Owner")
						.inProject("Quality Engineers")
						.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Verify that system navigate users to Project Dashboard when they are on one of Admin sub menu items and perform action Back to Project'
Page.nav(HeaderBar).clickOnProjectSelector()
				.verifySearchProjectInputIsVisible()
				.enterProjectName(user.projectName)
				.clickOnAssignedProjectName()
				.verifyAssignedProjectDashboardIsVisible()
Page.nav(HeaderBar).clickAdminIcon()
					.verifyBackToProjectButtonIsDisplayed()
					.clickOnBackToProject()
					.verifyAssignedProjectDashboardIsVisible()
Page.nav(HeaderBar).clickAdminIcon()
Page.nav(NavBar).clickOrgTab()
Page.nav(HeaderBar).clickOnBackToProject()
					.verifyAssignedProjectDashboardIsVisible()
Page.nav(HeaderBar).clickAdminIcon()					
Page.nav(NavBar).clickSystemTab()
Page.nav(HeaderBar).clickOnBackToProject()
					.verifyAssignedProjectDashboardIsVisible()
				