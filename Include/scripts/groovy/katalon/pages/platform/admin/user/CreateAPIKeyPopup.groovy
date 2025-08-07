package katalon.pages.platform.admin.user

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage


public class CreateAPIKeyPopup extends BasePage<CreateAPIKeyPopup> {
	private def apiKeyNameTextbox = id("user_setting.dialog.api_key.name")
	private def createButton = id("user.setting.dialog.create.api.key.create")
	private def cancelButton = id("user.setting.dialog.create.api.key.cancel")
	private def expirationDateCombobox = id("user_setting.dialog.api_key.expired_date")
	private def dateTextbox = css("input[placeholder='MM/DD/YYYY']")
	private def descriptionTextarea = id("user_setting.dialog.description.id")
	private def keyNameErrorMessage = id("user_setting.dialog.api_key.name-helper-text")
	
	private option7Days = id("user_setting.expired_date.item.seven_days")
	private option30Days = id("user_setting.expired_date.item.thirty_days")
	private option60Days = id("user_setting.expired_date.item.sixty_days")
	private option90Days = id("user_setting.expired_date.item.ninety_days")
	private optionCustom = id("user_setting.expired_date.item.custom")
	private optionNoExpiration = id("user_setting.expired_date.item.no_expiration")
	
	
	private enum Expiration{
		DAYS_7, DAYS_30, DAYS_60, DAYS_90, NO_EXPIRATION, CUSTOM
	}
	
	public CreateAPIKeyPopup clickExpiration() {
		WebUI.click(expirationDateCombobox)
		return this
	}
	
	public CreateAPIKeyPopup selectExpiration(Expiration expirationOption, String customDate = "") {
		WebUI.click(expirationDateCombobox)
		
		switch(expirationOption) {
			case Expiration.DAYS_7:
				WebUI.click(option7Days)
				break
			case Expiration.DAYS_30:
				WebUI.click(option30Days)
				break
			case Expiration.DAYS_60:
				WebUI.click(option60Days)
				break
			case Expiration.DAYS_90:
				WebUI.click(option90Days)
				break
			case Expiration.CUSTOM:
				WebUI.click(optionCustom)
				clearTextAndSendKeysByActions(dateTextbox, customDate)
				break
			default:
				WebUI.click(optionNoExpiration)
		}
		
		return this
	}
	
	
	
	public CreateAPIKeyPopup inputDescription(String description) {
		clearTextAndSendKeysByActions(descriptionTextarea, description)
		return this
	}
	
	public CreateAPIKeyPopup inputKeyName(String keyName) {
		clearTextAndSendKeysByActions(apiKeyNameTextbox, keyName)
		return this
	}
	
	public CreateAPIKeyPopup clickCreate() {
		WebUI.verifyElementText(createButton, "Create")
		WebUI.click(createButton)
		return this
	}
	
	public CreateAPIKeyPopup clickUpdate() {
		WebUI.verifyElementText(createButton, "Update")
		WebUI.click(createButton)
		return this
	}
	
	public CreateAPIKeyPopup clickCancel() {
		WebUI.click(cancelButton)
		return this
	}
	
	public CreateAPIKeyPopup verifyTitle() {
		WebUI.verifyElementText(css("div.MuiDialogTitle-root"), "Create API Key")
		return this
	}
	
	public CreateAPIKeyPopup verifyUpdateTitle() {
		WebUI.verifyElementText(css("div.MuiDialogTitle-root"), "Update API Key")
		return this
	}
	
	public CreateAPIKeyPopup verifyKeyNamePresent() {
		WebUI.verifyElementVisible(apiKeyNameTextbox)
		return this
	}
	
	public CreateAPIKeyPopup verifyExpirationPresent() {
		WebUI.verifyElementVisible(expirationDateCombobox)
		WebUI.verifyElementVisible(dateTextbox)
		return this
	}
	
	public CreateAPIKeyPopup verifyDescriptionPresent() {
		WebUI.verifyElementVisible(descriptionTextarea)
		return this
	}
	
	public CreateAPIKeyPopup verifyCancelButtonClickable() {
		WebUI.verifyElementClickable(cancelButton)
		return this
	}
	
	public CreateAPIKeyPopup verifyCreateButtonClickable() {
		WebUI.verifyElementClickable(createButton)
		return this
	}
	
	public CreateAPIKeyPopup verifyKeyNameErrorMessage(String message) {
		WebUI.verifyElementText(keyNameErrorMessage, message)
		return this
	}
	
	public CreateAPIKeyPopup verifyItemListExpirationCombobox() {
		WebUI.verifyElementText(option7Days, "7 days")
		WebUI.verifyElementText(option30Days, "30 days")
		WebUI.verifyElementText(option60Days, "60 days")
		WebUI.verifyElementText(option90Days, "90 days")
		WebUI.verifyElementText(optionCustom, "Custom")
		WebUI.verifyElementText(optionNoExpiration, "No Expiration")
		return this
	}
	
	
}
