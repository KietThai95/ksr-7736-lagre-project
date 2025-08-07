import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.enums.platform.admin.StatusEnum
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.system.ConfirmConnectionPopup
import katalon.pages.platform.admin.system.SystemIntegrationPage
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
	
'Navigate to System page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.SYSTEM_INTEGRATION_URL)

'Click disconnect button'
Page.nav(SystemIntegrationPage).verifyConnectionStatus(name, StatusEnum.ACTIVE)
								.clickDisconnectConnection(name)

'Confirm disconnect connection'
Page.nav(ConfirmConnectionPopup).verifyDisconnectTitle(integrationType)
								.verifyDisconnectContent(name)
								.clickDisconnect()
								
'Verify status change to INACTIVE'
Page.nav(SystemIntegrationPage).verifyConnectionStatus(name, StatusEnum.INACTIVE)

'Click reconnect button'
Page.nav(SystemIntegrationPage).clickReconnectConnection(name)
								
'Confirm reconnect connection'
Page.nav(ConfirmConnectionPopup).verifyReconnectTitle(integrationType)
								.verifyReconnectContent(name)
								.clickReconnect()
								
'Verify status change to INACTIVE'
Page.nav(SystemIntegrationPage).sleep(2).verifyConnectionStatus(name, StatusEnum.ACTIVE)