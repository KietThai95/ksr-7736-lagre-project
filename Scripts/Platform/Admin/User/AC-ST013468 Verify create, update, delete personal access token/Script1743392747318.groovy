import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.constants.platform.admin.Message
import katalon.enums.platform.admin.IntegrationTypeEnum
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.user.PersonalAccessTokenSetupPage
import katalon.pages.platform.admin.user.PersonalIntegrationPage
import katalon.pages.platform.common.HeaderBar
import katalon.pages.platform.common.SignInPage

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inAccount("G3 Admin")
	.withRole("Owner")
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to User Settings page'
Page.nav(HeaderBar).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.USER_INTEGRATION)

'Click Configure button at a Git integration'
Page.nav(PersonalIntegrationPage).clickConfigureButton(integrationName, IntegrationTypeEnum.GITHUB.getValue())

'Verify set up Git PAT page '
Page.nav(PersonalAccessTokenSetupPage).verifyGitTitle()
										.verifyIntegrationNameAndUrl("Auto Katalon GIT", integrationUrl)
										.verifyValueEmailInputField(user.email)
										
'Verify required fields'
Page.nav(PersonalAccessTokenSetupPage).clickSaveButton()
										.verifyTokenErrorMsg("Personal Access Token is required.")

'Verify enter invalid email and invalid token'
String updatedMail = "auto@mail.com"
Page.nav(PersonalAccessTokenSetupPage).enterEmail("@")
									.enterToken("123", false)
									.clickSaveButton()
									.verifyEmailErrorMsg(Message.ENTER_VALID_EMAIL)
									.enterEmail(updatedMail)
									.clickSaveButton()
									.verifyTokenErrorMsg(Message.INVALID_PERSONAL_ACCESS_TOKEN_ERROR)
 
'Enter valid token and Save'		
Page.nav(PersonalAccessTokenSetupPage).enterToken(encryptedToken).clickSaveButton()

'Update token and Verify value'
Page.nav(PersonalIntegrationPage).clickEditButton(integrationName, IntegrationTypeEnum.GITHUB.getValue())
Page.nav(PersonalAccessTokenSetupPage).verifyValueEmailInputField(updatedMail)
										.enterEmail(user.email)
										.clickSaveButton()
Page.nav(PersonalIntegrationPage).clickEditButton(integrationName, IntegrationTypeEnum.GITHUB.getValue())
Page.nav(PersonalAccessTokenSetupPage).verifyValueEmailInputField(user.email).clickCancelButton()

'Delete token'
Page.nav(PersonalIntegrationPage).clickDeleteButton(integrationName, IntegrationTypeEnum.GITHUB.getValue())
								.verifyTitleDeleteDialog()
								.verifyContentDeleteDialog()
								.clickConfirmButton()
								.verifyConfigureButtonClickable(integrationName, IntegrationTypeEnum.GITHUB.getValue()) 
