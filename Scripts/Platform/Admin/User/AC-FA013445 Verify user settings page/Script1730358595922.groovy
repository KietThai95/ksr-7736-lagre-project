
import katalon.enums.platform.admin.IntegrationTypeEnum
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.user.CreateAPIKeyPopup
import katalon.pages.platform.admin.user.PersonalAccessTokenSetupPage
import katalon.pages.platform.admin.user.PersonalIntegrationPage
import katalon.pages.platform.admin.user.UserSettingsPage
import katalon.pages.platform.common.HeaderBar
import katalon.pages.platform.common.HomePage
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

'Click user avatar > User Settings link'
Page.nav(HeaderBar).clickUserAvatar().clickUserSettingsLink()	
							
'Verify User Settings page'
Page.nav(UserSettingsPage).verifyTab("Katalon API Key")
							.verifyTab("Personal Integration")

'Verify Personal Integration page'
Page.nav(PersonalIntegrationPage).verifyADOTable()
								.verifyConfigureButtonClickable(integrationName, IntegrationTypeEnum.ADO.getValue())
								.clickConfigureButton(integrationName, IntegrationTypeEnum.ADO.getValue())
								
'Verify Personal Access Token Setup Page'								
Page.nav(PersonalAccessTokenSetupPage).verifyADOTitle()
									.verifyTextHelper()
									.verifyIntegrationNameAndUrl(integrationName, integrationUrl)
									.verifySaveButtonClickable()
									.verifyCancelButtonClickable()
									.verifyEmailInputField()
									.verifyTokenInputField()
									.clickCancelButton()
								
'Go to API Key tab'							
Page.nav(PersonalIntegrationPage).clickAPIKeyTab()

'Verify Katalon API Key page'
Page.nav(UserSettingsPage).verifyCreateAPIKeyButtonClickable()
						.verifyAPIKeySection()
						.verifyAPIKeyTable()
						
'Verify create api key popup'
Page.nav(UserSettingsPage).clickCreateAPIKeyButton()
Page.nav(CreateAPIKeyPopup).verifyTitle()
							.verifyKeyNamePresent()
							.verifyExpirationPresent()
							.verifyDescriptionPresent()
							.verifyCreateButtonClickable()
							.verifyCancelButtonClickable()
							.clickExpiration()
							.verifyItemListExpirationCombobox()
							
						