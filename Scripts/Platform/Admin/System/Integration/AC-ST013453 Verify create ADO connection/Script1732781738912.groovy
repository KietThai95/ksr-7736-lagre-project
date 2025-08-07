import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.constants.platform.admin.Message
import katalon.enums.platform.admin.IntegrationTypeEnum
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.system.AvailableIntegrationPopup
import katalon.pages.platform.admin.system.AzureDevOpsIntegrationSetupPage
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

'Click Create Integration button'
Page.nav(SystemIntegrationPage).clickCreateIntegration()

'Select Azure DevOps Card'
Page.nav(AvailableIntegrationPopup).clickAzureDevopsCard()

'Leave all field blank and click Test Connection'
Page.nav(AzureDevOpsIntegrationSetupPage).clickTestConnection()

'Verify empty field'
Page.nav(AzureDevOpsIntegrationSetupPage).verifyNameErrorText(Message.THIS_FIELD_REQUIRED)
										.verifyOrgUrlErrorText(Message.THIS_FIELD_REQUIRED)
										.verifyPATErrorText(Message.THIS_FIELD_REQUIRED)
										
'Input invalid data and click Create'
Page.nav(AzureDevOpsIntegrationSetupPage).inputIntegrationNameTextbox(exceed50chars)
										.inputOrgUrlTextbox("aa")
										.inputPATTextbox("!!", false)
										.clickCreate()
										
'Verify error of invalid fields'										
Page.nav(AzureDevOpsIntegrationSetupPage).verifyNameErrorText(Message.INTEGRATION_NAME_EXCEED_LENGTH)
										.verifyOrgUrlErrorText(Message.INVALID_ALM_ORG_URL, IntegrationTypeEnum.ADO.toString())
										
'Enter valid field'
Page.nav(AzureDevOpsIntegrationSetupPage).inputIntegrationNameTextbox("ADO Auto")
										.inputOrgUrlTextbox("https://dev.azure.com/Katalon")
										.inputPATTextbox(encryptedToken)
										.clickTestConnection()
										.verifyIntegrationMessage(Message.CONNECT_SUCCESSFULLY)

'Verify connect failed'
Page.nav(AzureDevOpsIntegrationSetupPage).clickCreate()
										.verifyIntegrationMessage(Message.EXISTED_CONNECTION_ERROR)
										.inputOrgUrlTextbox("https://dev1.azure.com/Katalon")
										.clickCreate()
										.verifyIntegrationMessage(Message.CONNECT_FAILED)