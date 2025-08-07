package katalon.pages.platform.admin.user

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage



public class DeleteAPIKeyPopup extends BasePage<CreateAPIKeyPopup>  {
	private def title = id("userSetting.apiKey.dialog.delete.title")
	private def content = id("userSetting.apiKey.dialog.delete.content")
	private def deleteButton = id("userSetting.apiKey.dialog.delete.action.confirm")
	private def cancelButton = id("userSetting.apiKey.dialog.delete.action.cancel")
	
	public DeleteAPIKeyPopup clickDelete() {
		click(deleteButton)
		return this
	}
	
	public DeleteAPIKeyPopup clickCancel() {
		click(cancelButton)
		return this
	}
	
	public DeleteAPIKeyPopup verifyTitle() {
		WebUI.verifyElementText(title, "Delete API Key")
		return this
	}
	
	public DeleteAPIKeyPopup verifyContent(String keyName) {
		WebUI.verifyElementText(content, "Are you sure you want to delete API key: $keyName? This action cannot be undone. Any systems using this key will lose access immediately.")
		return this
	}
}
