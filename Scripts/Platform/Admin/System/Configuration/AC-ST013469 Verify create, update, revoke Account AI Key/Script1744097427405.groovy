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

'Click Configure button'
Page.nav(AIServicesPage).clickConfigureButton()

'Turn on Required Org AI API Key checkbox'
Page.nav(AddAIKeyPage).turnOnRequireOrgAICheckbox()
						.verifyUseKatalonDefaultToggleDisabled(AI_Services.SYSTEM_REASONING)
						.verifyUseKatalonDefaultToggleDisabled(AI_Services.LLM)
						.clickUpdateButton()
						.verifyTitleDialog()
						.verifyContentDialog()
						.clickConfirmButton()
						
'Verify Account AI Key require Org AI Key'						
Page.nav(AIServicesPage).verifyAccountAIKeyRequireOrgKey()

'Click Configure button'
Page.nav(AIServicesPage).clickConfigureButton()

'Turn off Required Org AI API Key checkbox'
Page.nav(AddAIKeyPage).turnOffRequireOrgAICheckbox()
					.verifyUseKatalonDefaultToggleEnable(AI_Services.SYSTEM_REASONING)
					.verifyUseKatalonDefaultToggleEnable(AI_Services.LLM)
					.turnOnUseKatalonDefaultCheckbox(AI_Services.SYSTEM_REASONING)
					.turnOnUseKatalonDefaultCheckbox(AI_Services.LLM)
					.clickUpdateButton()
					.clickConfirmButton()

'Verify Account AI Key use Katalon Default'
Page.nav(AIServicesPage).verifyAccountAIKey(AI_Services.SYSTEM_REASONING, AI_Model.KATALON_DEFAULT)
						.verifyAccountAIKey(AI_Services.LLM, AI_Model.KATALON_DEFAULT)

'Click Configure button'
Page.nav(AIServicesPage).clickConfigureButton()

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


'Update AI Key'
Page.nav(AddAIKeyPage).clickUpdateButton()
					.clickConfirmButton()

'Verify Account AI Key use Open AI and Bedrock'
Page.nav(AIServicesPage).verifyAccountAIKey(AI_Services.SYSTEM_REASONING, AI_Model.OPENAI_GPT, "sk-")
						.verifyAccountAIKey(AI_Services.LLM, AI_Model.AWS_BEDROCK, "KAU")
						
'Click Configure button'
Page.nav(AIServicesPage).clickConfigureButton()
			
'Select Reasoning Model Azure'			
Page.nav(AddAIKeyPage).selectModelSystemReasoning(AI_Model.AZURE_OPENAI)
						.enterAPIKey(azureAIKey)
						.enterAPIVersion("2024-08-01-preview")
						.enterBaseURL("https://huytieu-online.openai.azure.com")
						.enterDeploymentName("katalon-gpt-4o-mini")

'Update AI Key'
Page.nav(AddAIKeyPage).clickUpdateButton()
					.clickConfirmButton()
					
'Verify Account AI Key use Azure AI'
Page.nav(AIServicesPage).verifyAccountAIKey("System Reasoning", AI_Model.AZURE_OPENAI, "EOM")

'Delete all Account AI Key'
Page.nav(AIServicesPage).clickConfigureButton()
Page.nav(AddAIKeyPage).selectModelSystemReasoning(AI_Model.OPENAI_GPT).sleep(2)
					.clearAllBedrock()

'Update AI Key'
Page.nav(AddAIKeyPage).clickUpdateButton()
					.clickConfirmButton()

'Verify there is no account AI Key'
Page.nav(AIServicesPage).verifyThereIsNoAccountAIKey()

@TearDown
def teardown() {
	Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.SYSTEM_CONFIGURATION_URL)
	Page.nav(AIServicesPage).clickConfigureButton()
	Page.nav(AddAIKeyPage).clickUpdateButton().clickConfirmButton()
	Page.nav(AIServicesPage).turnOffEnableAIFeature()
}


