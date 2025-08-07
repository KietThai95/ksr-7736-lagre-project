import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.enums.platform.admin.StatusEnum
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.system.AzureDevOpsIntegrationSetupPage
import katalon.pages.platform.admin.system.ConfirmUpdateAndReconnectionPopup
import katalon.pages.platform.admin.system.SystemIntegrationPage
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.services.common.LoginService
import katalon.services.platform.admin.IntegrationService

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inAccount("G3 Admin")
	.withRole("Owner")
	.getFirst()
	
'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()
Page.nav(LoginService).loginWithEncryptedPwd(user.email, user.pwd).getToken()

	
'Navigate to System page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.SYSTEM_INTEGRATION_URL)

'Click Edit button'
connectionId = Page.nav(SystemIntegrationPage).getConnectionId(ADOName)
Page.nav(IntegrationService).disconnectADO(connectionId, user.accountId)
Page.nav(SystemIntegrationPage).refreshPage()
								.verifyConnectionStatus(ADOName, StatusEnum.INACTIVE)
								.hoverADOName(ADOName)
								.clickEditConnection(ADOName)

'Click Save button'								
Page.nav(AzureDevOpsIntegrationSetupPage).clickCreate()

'Click Save Only button'
Page.nav(ConfirmUpdateAndReconnectionPopup).verifyTitle()
											.verifyContent(ADOName)
											.clickSaveOnly()
											
'Verify keep the current status'										
Page.nav(SystemIntegrationPage).verifyConnectionStatus(ADOName, StatusEnum.INACTIVE)
								.hoverADOName(ADOName)
								.clickEditConnection(ADOName)
								
'Click Save button'
Page.nav(AzureDevOpsIntegrationSetupPage).clickCreate()

'Click Save And Reconnect button'
Page.nav(ConfirmUpdateAndReconnectionPopup).clickSaveAndReconnect()

'Verify change status to ACTIVE'
Page.nav(SystemIntegrationPage).verifyConnectionStatus(ADOName, StatusEnum.ACTIVE)