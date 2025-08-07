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

'Verify that system show corresponding project after users search one of assigned Projects'
Page.nav(HeaderBar).clickOnProjectSelector()
				.verifySearchProjectInputIsVisible()
				.enterProjectName(user.projectName)
				.clickOnAssignedProjectName()
				.verifyAssignedProjectDashboardIsVisible()

String unExistingProjectName =  "projectName " + UUID.randomUUID().toString()
				
'Verify that system show "no projects found" after users search unExisting Project'
Page.nav(HeaderBar).clickOnProjectSelector()
				.verifySearchProjectInputIsVisible()
				.enterProjectName(unExistingProjectName)
				.verifyProjectIsNotFound()
								
				