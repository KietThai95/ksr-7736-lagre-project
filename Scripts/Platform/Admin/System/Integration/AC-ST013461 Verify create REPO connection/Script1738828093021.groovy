import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.constants.platform.admin.Message
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.system.AvailableIntegrationPopup
import katalon.pages.platform.admin.system.GitRepoIntegrationSetupPage
import katalon.pages.platform.admin.system.SystemIntegrationPage
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.utilities.DateTimeUtility

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inAccount("G3 Admin")
	.withRole("Owner")
	.getFirst()
	
'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()
	
'Navigate to System page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.SYSTEM_INTEGRATION_URL)

'Click Create Integration button'
Page.nav(SystemIntegrationPage).clickCreateIntegration()

'Select Azure DevOps Card'
Page.nav(AvailableIntegrationPopup).clickCard(integrationType)

'Leave all field blank and click Test Connection'
Page.nav(GitRepoIntegrationSetupPage).clickTestConnection()

'Verify empty field'
Page.nav(GitRepoIntegrationSetupPage).verifyNameErrorText(Message.THIS_FIELD_REQUIRED)
										.verifyOrgUrlErrorText(Message.THIS_FIELD_REQUIRED)
										.verifyPATErrorText(Message.THIS_FIELD_REQUIRED)
										
'Input invalid data and click Create'
Page.nav(GitRepoIntegrationSetupPage).inputIntegrationNameTextbox(exceed50chars)
										.inputOrgUrlTextbox("aa")
										.clickCreate()
										
'Verify error of invalid fields'
Page.nav(GitRepoIntegrationSetupPage).verifyNameErrorText(Message.GIT_INTEGRATION_NAME_EXCEED_LENGTH)
										.verifyOrgUrlErrorText(Message.INVALID_REPO_ORG_URL, integrationType)

'Enter valid fields and verify test connection successfully'							
Page.nav(GitRepoIntegrationSetupPage).inputIntegrationNameTextbox(integrationType+" Automation")
									.inputOrgUrlTextbox(orgUrl)
									.inputPATTextbox(encryptedToken)
									.clickTestConnection()
									.verifyIntegrationMessage(Message.CONNECT_SUCCESSFULLY)
										
									
'Click Create and verify failed to create dupplicate connection'
Page.nav(GitRepoIntegrationSetupPage).clickCreate()
									.verifyIntegrationMessage(Message.EXISTED_CONNECTION_ERROR)
									
'Enter invalid fields and verify connect failed'
Page.nav(GitRepoIntegrationSetupPage).inputOrgUrlTextbox(orgUrl+"invalid")
									.clickTestConnection()
									.verifyIntegrationMessage(Message.REPO_CONNECT_FAILED, integrationType)
									