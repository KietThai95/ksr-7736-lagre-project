
import com.kms.katalon.core.annotation.TearDown

import internal.GlobalVariable
import katalon.constants.platform.admin.AI_Model
import katalon.constants.platform.admin.AI_Services
import katalon.constants.platform.admin.AdminUrl
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.system.AIServicesPage
import katalon.pages.platform.admin.system.AddAIKeyPage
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
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.SYSTEM_CONFIGURATION_URL)

'Turn on Enable AI Feature'
Page.nav(AIServicesPage).turnOnEnableAIFeature()

'Click Add New button'
Page.nav(AIServicesPage).clickAddNewButton()

'Select Organization'
Page.nav(AddAIKeyPage).verifyUseKatalonDefaultToggleDisabled(AI_Services.SYSTEM_REASONING)
						.verifyUseKatalonDefaultToggleDisabled(AI_Services.LLM)
						.selectOrganization(user.orgId)
						.verifyUseKatalonDefaultToggleEnable(AI_Services.SYSTEM_REASONING)
						.verifyUseKatalonDefaultToggleEnable(AI_Services.LLM)
						
'Turn on use Katalon Default'
Page.nav(AddAIKeyPage).turnOnUseKatalonDefaultCheckbox(AI_Services.SYSTEM_REASONING)
						.turnOnUseKatalonDefaultCheckbox(AI_Services.LLM)
						
'Click Update button'
Page.nav(AddAIKeyPage).clickUpdateButton()
						.verifyTitleOrgDialog()
						.verifyContentOrgDialog()
						.clickConfirmOrgButton()
						
'Verify create org AI key success using Katalon Default'
Page.nav(AIServicesPage).verifyOrgAIKey(user.orgId, AI_Model.KATALON_DEFAULT, '-', AI_Model.KATALON_DEFAULT)

'Click Edit Org AI Key'
Page.nav(AIServicesPage).clickEditOrgAIKey(user.orgId)

'Turn off Use Katalon Default SRM and input AI key Open AI'
Page.nav(AddAIKeyPage).turnOffUseKatalonDefaultCheckbox(AI_Services.SYSTEM_REASONING)
						.selectModelSystemReasoning(AI_Model.OPENAI_GPT)
						.enterAPIKey(openAIKey)
						.clickValidateKeySystemReasoning()
						.verifyValidateMessageSystemReasoning(AI_Services.VALIDATE_AI_SUCCESS_MESSAGE)


'Turn off Use Katalon Default LLM and input AI Key Bedrock'
Page.nav(AddAIKeyPage).turnOffUseKatalonDefaultCheckbox(AI_Services.LLM)
						.enterAWSAccessKey(awsAccessKey)
						.enterAWSSecretAccessKey(awsSecretAccessKey)
						.enterAWSRegionName("us-east-11")
						.clickValidateKeyLLM()
						.verifyValidateMessageLLM(AI_Services.VALIDATE_AI_FAILED_MESSAGE)
						.enterAWSRegionName("us-east-1")
						
'Click Update button'
Page.nav(AddAIKeyPage).clickUpdateButton()
					.clickConfirmOrgButton()
					
'Verify create org AI key success using OpenAI and Bedrock'
Page.nav(AIServicesPage).verifyOrgAIKey(user.orgId, AI_Model.OPENAI_GPT, "sk-", AI_Model.AWS_BEDROCK, "KAU")

'Click Edit Org AI Key'
Page.nav(AIServicesPage).clickEditOrgAIKey(user.orgId)

'Select Reasoning Model Azure'
Page.nav(AddAIKeyPage).selectModelSystemReasoning(AI_Model.AZURE_OPENAI)
						.enterAPIKey(azureAIKey)
						.enterAPIVersion("2024-08-01-preview")
						.enterBaseURL("https://huytieu-online.openai.azure.com")
						.enterDeploymentName("katalon-gpt-4o-mini")
						
'Click Update button'
Page.nav(AddAIKeyPage).clickUpdateButton()
					.clickConfirmOrgButton()
					
'Verify create org AI key success using Azure OpenAI and Bedrock'
Page.nav(AIServicesPage).verifyOrgAIKey(user.orgId, AI_Model.AZURE_OPENAI, "EOM", AI_Model.AWS_BEDROCK, "KAU")

'Click delete org AI key'
Page.nav(AIServicesPage).clickDeleteOrgAIKey(user.orgId)
						.verifyDialogContent("Confirm AI Key Deletion", "Removing this AI key will disable AI features for this organization unless another key is provided. Are you sure you want to delete it?")
						.clickConfirmDelete()

'Verify delete org AI key success'						
Page.nav(AIServicesPage).verifyOrgAIKeyNotExist(user.orgId)
						
@TearDown
def teardown() {
	Page.nav(AIServicesPage).turnOffEnableAIFeature()
}

