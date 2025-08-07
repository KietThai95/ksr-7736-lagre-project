package katalon.pages.platform.admin.system

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class AIServicesPage extends BasePage<AIServicesPage> {
	private def enableAIFeatureToggleText = xpath("//span[text()='Enable AI Features']")
	private def enableAIFeatureCheckbox = css("input[type='checkbox']")
	private def useDefaultKatalonAIText = xpath("//span[contains(text(),'Use default Katalon AI Key')]")
	private def useDefaultKatalonAIRadio = id("systemConfiguration.aiServices.useDefaultKatalonAIKeyOption")
	private def useOrgAIKeyText = xpath("//span[contains(text(),\"Use your organization's AI Key\")]")
	private def configureButton = btn("Configure")
	private def addNewButton = btn("Add new")
	private def confirmButton = id("systemConfiguration.aiServices.dialog.button.confirm")
	private def cancelButton = id("systemConfiguration.aiServices.dialog.button.cancel")
	private def titleDialogText = xpath("//div[@role='dialog']/div[1]")
	private def contentDialogText = xpath("//div[@role='dialog']/div/p")
	private def accountAIKeyText = {String type -> xpath("//p[text()='$type']/following-sibling::div")}
	private def noAccountAIKeyText = xpath("//p[text()='Account AI Key']/../../following-sibling::div/p[text()='There is no data to display']")
	private def orgAIKeyRow = {String orgId, reasoningModel, reasoningKey, llmModel, llmKey -> xpath("//div[contains(@data-id,'OG-$orgId')]/div[@data-field='reasoningModel']//p[text()='$reasoningModel']/../../following-sibling::div[@data-field='reasoningKey'][contains(text(),'$reasoningKey')]/following-sibling::div[@data-field='llmModel']//p[text()='$llmModel']/../../following-sibling::div[@data-field='llmKey'][contains(text(),'$llmKey')]")}
	private def editOrgAIKeyButton = {String orgId -> xpath("//div[contains(@data-id,'OG-$orgId')]/div[@data-field='action']//button[@aria-label='Edit']")}
	private def deleteOrgAIKeyButton = {String orgId -> xpath("//div[contains(@data-id,'OG-$orgId')]/div[@data-field='action']//button[@aria-label='Delete']")}
	private def deleteButton = id("systemConfiguration.aiServices.dialog.button.delete")
	
	private String titleDialog = "Confirm AI Key Source Change"


	public AIServicesPage turnOnEnableAIFeature() {
		if(!checkElement(enableAIFeatureCheckbox)) return this
		WebUI.verifyElementVisible(text(titleDialog))
		WebUI.verifyElementVisible(text("Turning ON AI features will enable AI-powered tools across your account."))
		WebUI.click(confirmButton)
		return this
	}

	public AIServicesPage clickUseOrgAIKeyText() {
		WebUI.click(useOrgAIKeyText)
		return this
	}

	public AIServicesPage clickUseDefaultKatalonAIKey() {
		WebUI.click(useDefaultKatalonAIText)
		return this
	}

	public AIServicesPage turnOffEnableAIFeature() {
		if(!uncheckElement(enableAIFeatureCheckbox)) return this
		WebUI.verifyElementVisible(text(titleDialog))
		WebUI.verifyElementVisible(text("Turning OFF AI features will disable all AI functionalities for your account. Are you sure you want to proceed?"))
		WebUI.click(confirmButton)
		return this
	}

	public AIServicesPage clickConfigureButton() {
		WebUI.click(configureButton)
		return this
	}

	public AIServicesPage clickAddNewButton() {
		WebUI.click(addNewButton)
		return this
	}
	
	public AIServicesPage clickEditOrgAIKey(String orgId) {
		WebUI.click(editOrgAIKeyButton(orgId))
		return this
	}
	
	public AIServicesPage clickDeleteOrgAIKey(String orgId) {
		WebUI.click(deleteOrgAIKeyButton(orgId))
		return this
	}

	public boolean isUseDefaultKatalonAIKeySelected() {
		return WebUI.verifyElementChecked(useDefaultKatalonAIRadio, 5, FailureHandling.OPTIONAL)
	}

	public AIServicesPage selectUseDefaultKatalonAIKey() {
		WebUI.click(useDefaultKatalonAIText)
		WebUI.verifyElementVisible(text(titleDialog))
		WebUI.verifyElementVisible(text("Your account will use Katalon’s provided AI services."))
		WebUI.click(confirmButton)
		return this
	}

	public AIServicesPage selectUseOrgAIKey() {
		WebUI.click(useOrgAIKeyText)
		WebUI.verifyElementVisible(text(titleDialog))
		WebUI.verifyElementVisible(text("Your account will rely on your organization’s AI key. Ensure it is correctly configured. Do you want to proceed with this change?"))
		WebUI.click(confirmButton)
		return this
	}

	public AIServicesPage clickConfirm() {
		WebUI.click(confirmButton)
		return this
	}
	
	public AIServicesPage clickConfirmDelete() {
		WebUI.click(deleteButton)
		return this
	}

	public clickCancel() {
		WebUI.click(cancelButton)
		return this
	}

	public AIServicesPage verifyDialogContent(String title, String cotent) {
		WebUI.verifyElementText(titleDialogText, title)
		WebUI.verifyElementText(contentDialogText, cotent)
		return this
	}

	public AIServicesPage verifyTextHelper() {
		WebUI.verifyElementVisible(text("AI features are disabled by default for compliance. Enable them in Katalon to grant all users in your account access to AI-powered tools."))
		return this
	}

	public AIServicesPage verifyEnableAIFeaturesToggleVisible() {
		WebUI.verifyElementVisible(enableAIFeatureToggleText)
		return this
	}

	public AIServicesPage verifyUseAIKeyRadioVisible() {
		WebUI.verifyElementText(useDefaultKatalonAIText, "Use default Katalon AI Key (Default key provided by Katalon for AI-powered features)")
		WebUI.verifyElementText(useOrgAIKeyText, "Use your organization's AI Key (To meet your organization AI usage policy)")
		return this
	}

	public AIServicesPage verifyConfigureButtonClickable() {
		WebUI.verifyElementClickable(configureButton)
		return this
	}

	public AIServicesPage verifyAddNewButtonClickable() {
		WebUI.verifyElementClickable(addNewButton)
		return this
	}

	public AIServicesPage verifyAITable() {
		WebUI.verifyElementVisible(text("Account AI Key"))
		WebUI.verifyElementVisible(text("Organization-Specific AI Key"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='id']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='reasoningModel']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='reasoningKey']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='llmModel']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='llmKey']"))
		return this
	}

	public AIServicesPage verifyAccountAIKeyRequireOrgKey() {
		WebUI.verifyElementVisible(text("Require Organization AI API Key"))
		return this
	}

	public AIServicesPage verifyThereIsNoAccountAIKey() {
		WebUI.verifyElementVisible(noAccountAIKeyText)
		return this
	}

	public AIServicesPage verifyAccountAIKey(String aiType, String aiModel, String aiKey = '-') {
		String content = WebUI.getText(accountAIKeyText(aiType))
		verifyTrue(content.contains(aiModel))
		verifyTrue(content.contains("AI Key\n$aiKey"))
		return this
	}
	
	public AIServicesPage verifyOrgAIKey(String orgId, String reasoningAIModel, String reasoningKey = '-', String llmAIModel, String llmKey = '-') {
		WebUI.verifyElementVisible(orgAIKeyRow(orgId, reasoningAIModel, reasoningKey, llmAIModel, llmKey))
		return this
	}
	
	public AIServicesPage verifyOrgAIKeyNotExist(String orgId) {
		WebUI.verifyElementNotPresent(xpath("//div[contains(@data-id,'OG-$orgId')]"), 5)
		return this
	}
}