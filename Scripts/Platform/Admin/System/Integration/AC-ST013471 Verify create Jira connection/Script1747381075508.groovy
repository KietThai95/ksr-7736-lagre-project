import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.constants.platform.admin.Message
import katalon.enums.platform.admin.IntegrationTypeEnum
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.system.AvailableIntegrationPopup
import katalon.pages.platform.admin.system.JiraIntegrationSetupPage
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
Page.nav(AvailableIntegrationPopup).clickCard(IntegrationTypeEnum.JIRA.toString())

'Leave all field blank and click Test Connection'
Page.nav(JiraIntegrationSetupPage).clickTestConnection()

'Verify empty field'
Page.nav(JiraIntegrationSetupPage).verifyEmailErrorText(Message.THIS_FIELD_REQUIRED)
									.verifyNameErrorText(Message.THIS_FIELD_REQUIRED)
									.verifyOrgUrlErrorText(Message.THIS_FIELD_REQUIRED)
									.verifyPATErrorText(Message.THIS_FIELD_REQUIRED)
									
'Input invalid data and click Create'
Page.nav(JiraIntegrationSetupPage).inputEmail("aa")
									.inputIntegrationNameTextbox(exceed50chars)
									.inputOrgUrlTextbox("aa")
									.inputPATTextbox("!!", false)
									.clickCreate()
										
'Verify error of invalid fields'
Page.nav(JiraIntegrationSetupPage).verifyEmailErrorText(Message.ENTER_VALID_EMAIL_FORMAT)
								.verifyNameErrorText(Message.INTEGRATION_NAME_EXCEED_LENGTH)
								.verifyOrgUrlErrorText(Message.INVALID_ALM_ORG_URL, IntegrationTypeEnum.JIRA.toString())
							
'Enter valid field'
Page.nav(JiraIntegrationSetupPage).inputEmail("linh.phan@katalon.com")
									.inputIntegrationNameTextbox("Jira Auto")
									.inputOrgUrlTextbox("https://katalon.atlassian.net")
									.inputPATTextbox(encryptedToken)
									.clickTestConnection()
									.verifyIntegrationMessage(Message.CONNECT_SUCCESSFULLY)
									
'Verify connect failed'
Page.nav(JiraIntegrationSetupPage).clickCreate()
									.verifyIntegrationMessage(Message.EXISTED_CONNECTION_ERROR)
									.inputOrgUrlTextbox("https://katalon1.atlassian.net")
									.clickCreate()
									.verifyIntegrationMessage(Message.CONNECT_JIRA_FAILED)
