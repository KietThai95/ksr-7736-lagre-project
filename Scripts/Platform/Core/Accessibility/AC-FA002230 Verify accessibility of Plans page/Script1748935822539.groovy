import static com.kms.katalon.core.model.FailureHandling.CONTINUE_ON_FAILURE

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.plans.PlansPage

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Project'
Page.nav(HomePage).navigateTo(user.projectId)

'Click Plans tab then verify accessibility of it'
Page.nav(NavBar).clickPlansTab().checkAccessibility(CONTINUE_ON_FAILURE)