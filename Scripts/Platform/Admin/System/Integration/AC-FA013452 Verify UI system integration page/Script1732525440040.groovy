import katalon.constants.platform.admin.SystemSubTab
import katalon.constants.platform.admin.Tab
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.system.AvailableIntegrationPopup
import katalon.pages.platform.admin.system.AzureDevOpsIntegrationSetupPage
import katalon.pages.platform.admin.system.CreateGithubRepoIntegrationPage
import katalon.pages.platform.admin.system.SystemIntegrationPage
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
Page.nav(HeaderBar).clickAdminIcon()

'User navigate to Admin > System menu'
Page.nav(NavBar).naviagteToAdminItem(Tab.SYSTEM, SystemSubTab.SYSTEM_INTEGRATIONS)

'Verify system integration page'
Page.nav(SystemIntegrationPage).verifyTitle()
								.verifyCreateIntegrationClickable()
								.verifyTable()
								
'Click create ADO connection'
Page.nav(SystemIntegrationPage).clickCreateIntegration()
Page.nav(AvailableIntegrationPopup).verifyTitle()
									.verifySearchInputPresent()
									.verifyRequestIntegrationButtonClickable()
									.verifyCodelessAutomationToolSection()
									.verifyRepositorySection()
									.verifyALMSection()
									
'Select Azure DevOps Card'
Page.nav(AvailableIntegrationPopup).clickAzureDevopsCard()

'Verify Azure Devops Integration Setup page'
Page.nav(AzureDevOpsIntegrationSetupPage).verifyTitle()
										.verifyCreateButtonClickable()
										.verifyCancelButtonClickable()
										.verifyIntegrationNameTextboxPresent()
										.verifyOrgUrlTextboxPresent()
										.verifyPATTextboxPresent()
										.verifyTestConnectionButtonClickable()
										.verifyDescriptionTextboxPresent()
										.clickCancel()
										
'Come back to System Integration List page'										
Page.nav(SystemIntegrationPage).clickCreateIntegration()

'Select Github'
Page.nav(AvailableIntegrationPopup).clickGithubCard()

'Verify UI Create Github Repo Integration Page'
Page.nav(CreateGithubRepoIntegrationPage).verifyTitle()
										.verifyCancelButtonClickable()
										.verifyCreateButtonClickable()
										.verifyTestConnectionButtonClickable()
										.verifyIntegrationNameTextboxPresent()
										.verifyOrgUrlTextboxPresent()
										.verifyPATTextboxPresent()
										.verifyDescriptionTextareaPresent()
