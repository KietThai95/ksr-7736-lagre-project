package katalon.pages.platform.admin.system

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.constants.platform.admin.AI_Model
import katalon.constants.platform.admin.AI_Services
import katalon.fw.lib.BasePage

public class AddAIKeyPage extends BasePage<AddAIKeyPage> {
	private def cancelButton = id("main_layout.button.cancel")
	private def updateButton = id("main_layout.button.action")
	private def requiredOrgCheckbox = xpath("//*[@id='systemConfiguration.aiServices.actions.requiredOrganization']/..")
	private def useKatalonDefaultSRMCheckbox = xpath("//*[@id='systemConfiguration.aiServices.actions.switchDefault-REASONING']/..")
	private def useKatalonDefaultLLMCheckbox = xpath("//*[@id='systemConfiguration.aiServices.actions.switchDefault-LLM']/..")
	private def confirmButton = id("systemConfiguration.aiServices.dialog.confirmSave.dialogConfirmAction")
	private def confirmOrgButton = id("systemConfiguration.aiServices.dialog.confirmOrganizationSave.dialogConfirmAction")
	private def cancelDiaglogButton = id("systemConfiguration.aiServices.dialog.confirmSave.dialogCancelAction")
	private def titleDialog = id("systemConfiguration.aiServices.dialog.confirmSave.dialogTitle")
	private def contentDialog = id("systemConfiguration.aiServices.dialog.confirmSave.dialogContent")
	private def titleOrgDialog = id("systemConfiguration.aiServices.dialog.confirmOrganizationSave.dialogTitle")
	private def contentOrgDialog = id("systemConfiguration.aiServices.dialog.confirmOrganizationSave.dialogContent")
	private def apiKeyInputField = xpath("//*[text()='API Key']/..//input")
	private def apiVersionInputField = xpath("//*[text()='API Version']/..//input")
	private def baseURLInputField = xpath("//*[text()='Base URL']/..//input")
	private def deploymentNameInputField = xpath("//*[text()='Deployment Name']/..//input")
	private def awsAccessKeyInputField = xpath("//*[text()='AWS Access Key ID']/..//input")
	private def awsSecretAccessKeyInputField = xpath("//*[text()='AWS Secret Access Key']/..//input")
	private def awsRegionNameInputField = xpath("//*[text()='AWS Region Name']/..//input")
	private def validateKeySystemReasoningButton = id("systemConfiguration.aiServices.actions.validate.REASONING.button")
	private def validateKeyLLMButton = id("systemConfiguration.aiServices.actions.validate.LLM.button")
	private def validateMessageSystemReasoning = xpath("//p[text()='System Reasoning Model']/../following-sibling::div//div[@role='alert']")
	private def validateMessageLLM = xpath("//p[text()='LLM Model']/../following-sibling::div//div[@role='alert']")
	private def azureSelectItem = id("systemConfiguration.aiServices.actions.modelProvider.item.AZURE")
	private def openAISelectItem = id("systemConfiguration.aiServices.actions.modelProvider.item.OPENAI")
	private def modelSystemReasoningCombobox = xpath("//p[text()='System Reasoning Model']/../following-sibling::div//div[@id='systemConfiguration.aiServices.actions.modelProvider.select']")
	private def organizationSelect = id("common.select.organization")
	private def searchOrgInputField = id("common.select.organization.search")
	private def orgItem = {String itemName -> xpath("//li[@role='treeitem']//p[text()='OG-$itemName']")}

	public AddAIKeyPage clickUpdateButton() {
		WebUI.click(updateButton)
		return this
	}

	public AddAIKeyPage clickCancelButton() {
		WebUI.click(cancelButton)
		return this
	}

	public AddAIKeyPage clickConfirmButton() {
		WebUI.click(confirmButton)
		return this
	}

	public AddAIKeyPage clickConfirmOrgButton() {
		WebUI.click(confirmOrgButton)
		return this
	}

	public AddAIKeyPage clickCancelDialogButton() {
		WebUI.click(cancelDiaglogButton)
		return this
	}

	public AddAIKeyPage clickValidateKeySystemReasoning() {
		WebUI.click(validateKeySystemReasoningButton)
		return this
	}

	public AddAIKeyPage clickValidateKeyLLM() {
		WebUI.click(validateKeyLLMButton)
		return this
	}

	public AddAIKeyPage turnOnRequireOrgAICheckbox() {
		if(isToggleOn(requiredOrgCheckbox)) return this
		WebUI.click(requiredOrgCheckbox)
		return this
	}

	public AddAIKeyPage turnOffRequireOrgAICheckbox() {
		if(!isToggleOn(requiredOrgCheckbox)) return this
		WebUI.click(requiredOrgCheckbox)
		return this
	}

	public AddAIKeyPage turnOnUseKatalonDefaultCheckbox(String type) {
		TestObject checkbox = getUseDefaultKatalonCheckbox(type);
		if(isToggleOn(checkbox)) return this
		WebUI.click(checkbox)
		return this
	}

	public AddAIKeyPage turnOffUseKatalonDefaultCheckbox(String type) {
		TestObject checkbox = getUseDefaultKatalonCheckbox(type);
		if(!isToggleOn(checkbox)) return this
		WebUI.click(checkbox)
		return this
	}

	public AddAIKeyPage enterAPIKey(String key) {
		WebUI.waitForElementVisible(apiKeyInputField, 5)
		clearTextByActions(apiKeyInputField)
		WebUI.setEncryptedText(apiKeyInputField, key)
		return this
	}

	public AddAIKeyPage enterAPIVersion(String key) {
		WebUI.waitForElementVisible(apiVersionInputField, 5)
		sendKeysByActions(apiVersionInputField, key)
		return this
	}

	public AddAIKeyPage enterBaseURL(String key) {
		WebUI.waitForElementVisible(baseURLInputField, 5)
		sendKeysByActions(baseURLInputField, key)
		return this
	}

	public AddAIKeyPage enterDeploymentName(String key) {
		sendKeysByActions(deploymentNameInputField, key)
		return this
	}

	public AddAIKeyPage enterAWSAccessKey(String key) {
		WebUI.waitForElementVisible(awsAccessKeyInputField, 5)
		clearTextByActions(awsAccessKeyInputField)
		WebUI.setEncryptedText(awsAccessKeyInputField, key)
		return this
	}

	public AddAIKeyPage enterAWSSecretAccessKey(String key) {
		WebUI.waitForElementVisible(awsSecretAccessKeyInputField, 5)
		clearTextByActions(awsSecretAccessKeyInputField)
		WebUI.setEncryptedText(awsSecretAccessKeyInputField, key)
		return this
	}
	
	public AddAIKeyPage enterAWSRegionName(String key) {
		WebUI.waitForElementVisible(awsRegionNameInputField, 5)
		sendKeysByActions(awsRegionNameInputField, key)
		return this
	}
	
	public AddAIKeyPage clearAllBedrock() {
		WebUI.waitForElementVisible(awsSecretAccessKeyInputField, 5)
		clearTextByActions(awsSecretAccessKeyInputField)
		WebUI.waitForElementVisible(awsAccessKeyInputField, 5)
		clearTextByActions(awsAccessKeyInputField)
		WebUI.waitForElementVisible(awsRegionNameInputField, 5)
		clearTextByActions(awsRegionNameInputField)
		return this
	}


	public AddAIKeyPage selectModelSystemReasoning(String model) {
		click(modelSystemReasoningCombobox)
		switch(model) {
			case AI_Model.AZURE_OPENAI:
				click(azureSelectItem)
				break
			default:
				click(openAISelectItem)
		}
		return this
	}

	public AddAIKeyPage selectOrganization(String orgId) {
		WebUI.click(organizationSelect)
		verifyElementVisible(searchOrgInputField, 5)
		sendKeysByActions(searchOrgInputField, orgId)
		WebUI.click(orgItem(orgId))
		pressEsc()
		return this
	}


	public AddAIKeyPage verifyUseKatalonDefaultToggleDisabled(String type) {
		verifyTrue(isToggleDisabled(getUseDefaultKatalonCheckbox(type)))
		return this
	}

	public AddAIKeyPage verifyUseKatalonDefaultToggleEnable(String type) {
		verifyFalse(isToggleDisabled(getUseDefaultKatalonCheckbox(type)))
		return this
	}

	public AddAIKeyPage verifyTitleDialog() {
		WebUI.verifyElementText(titleDialog, "Confirm AI Configuration Save")
		return this
	}

	public AddAIKeyPage verifyTitleOrgDialog() {
		WebUI.verifyElementText(titleOrgDialog, "Confirm AI Key Save")
		return this
	}

	public AddAIKeyPage verifyContentDialog() {
		WebUI.verifyElementText(contentDialog, "Saving these settings will update the default AI configuration for your account. Do you want to continue?")
		return this
	}

	public AddAIKeyPage verifyContentOrgDialog() {
		WebUI.verifyElementText(contentOrgDialog, "Saving this AI key will apply it to all projects under this organization. Do you want to proceed?")
		return this
	}

	public AddAIKeyPage verifyValidateMessageSystemReasoning(String message) {
		WebUI.verifyElementText(validateMessageSystemReasoning, message)
		return this
	}

	public AddAIKeyPage verifyValidateMessageLLM(String message) {
		WebUI.verifyElementText(validateMessageLLM, message)
		return this
	}

	private boolean isToggleOn(TestObject to) {
		WebUI.waitForElementVisible(to, 5)
		String classValue = WebUI.getAttribute(to, "class")
		return classValue.contains("Mui-checked")
	}

	
	private boolean isToggleDisabled(TestObject to) {
		WebUI.waitForElementVisible(to, 5)
		String classValue = WebUI.getAttribute(to, "class")
		return classValue.contains("Mui-disabled")
	}

	private TestObject getUseDefaultKatalonCheckbox(String type) {
		switch (type) {
			case AI_Services.SYSTEM_REASONING:
				return useKatalonDefaultSRMCheckbox
			case AI_Services.LLM:
				return useKatalonDefaultLLMCheckbox
			default:
				return null
		}
	}
}
