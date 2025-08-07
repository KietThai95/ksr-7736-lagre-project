
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW

import katalon.constants.platform.admin.AccountSubTab
import katalon.constants.platform.admin.OrganizationSubTab
import katalon.constants.platform.admin.ProjectSubTab
import katalon.constants.platform.admin.SystemSubTab
import katalon.constants.platform.admin.Tab
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.AccountPage
import katalon.pages.platform.admin.OrganizationPage
import katalon.pages.platform.admin.ProjectPage
import katalon.pages.platform.admin.SystemPage
import katalon.pages.platform.common.HeaderBar
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inAccount("G3 Admin")
	.withRole("Owner")
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'User navigates to a project'
Page.nav(HomePage).navigateTo(user.projectId)

'User click on Admin menu'
Page.nav(HeaderBar).clickAdminIcon()
Page.nav(NavBar).expand()

'Verify navbar Account'
Page.nav(NavBar).verifyDynamicSubTabPresent(AccountSubTab.LICENSE_MANAGEMENT)
					.verifyDynamicSubTabPresent(AccountSubTab.LICENSE_UTILIZATION)
					.verifyDynamicSubTabPresent(AccountSubTab.GENEREAL)

'Click on Organization menu'										
Page.nav(NavBar).expandNavItem("Toggle list of Organization")

'Verify navbar Organization page'
Page.nav(NavBar).verifyDynamicSubTabPresent(OrganizationSubTab.ORGANIZATION_MANAGEMENT)
						.verifyDynamicSubTabPresent(OrganizationSubTab.PORTFOLIO_MANAGEMENT)
						.verifyDynamicSubTabPresent(OrganizationSubTab.USER_MANAGEMENT)

'Click on System menu'
Page.nav(NavBar).expandNavItem("Toggle list of System")

'Verify navbar System page'
Page.nav(NavBar).verifyDynamicSubTabPresent(SystemSubTab.PERMISSION)
					.verifyDynamicSubTabPresent(SystemSubTab.SYSTEM_CONFIGURATIONS)
					.verifyDynamicSubTabPresent(SystemSubTab.SYSTEM_INTEGRATIONS)
					.verifyDynamicSubTabPresent(SystemSubTab.GENEREAL)
					
'Verify navbar item clickable'					
Page.nav(NavBar).verifyNavItemIsClickable("Account")
				.verifyNavItemIsClickable("Organization")
				.verifyNavItemIsClickable("System")
