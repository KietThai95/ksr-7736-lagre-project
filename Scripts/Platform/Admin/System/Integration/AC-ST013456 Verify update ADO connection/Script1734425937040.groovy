import com.kms.katalon.core.annotation.TearDown

import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.system.AzureDevOpsIntegrationSetupPage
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
	
accountId = user.accountId
	
'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()
Page.nav(LoginService).loginWithEncryptedPwd(user.email, user.pwd).getToken()
	
'Navigate to System page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.SYSTEM_INTEGRATION_URL)

'Click Edit button'
connectionId = Page.nav(SystemIntegrationPage).getConnectionId(ADOName)
Page.nav(SystemIntegrationPage).clickEditConnection(ADOName)

'Verify default value of update form'
Page.nav(AzureDevOpsIntegrationSetupPage).verifyValueIntegrationNameTextbox(ADOName)
										.verifyOrgUrlTextboxDisabled()
										
'User update name and description'	
String newName = "New ADO Name"
Page.nav(AzureDevOpsIntegrationSetupPage).inputIntegrationNameTextbox(newName)
										.inputDescriptionTextbox(description)
										.clickCreate()
										
'Verify name update successfully'										
Page.nav(SystemIntegrationPage).verifyConnectionDescription(newName, description)								
										
@TearDown
def teardown() {
	Page.nav(IntegrationService).updateADOConnection(connectionId, accountId, ADOName, "none")
}
										

