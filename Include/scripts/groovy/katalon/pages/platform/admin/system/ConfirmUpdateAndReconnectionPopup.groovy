package katalon.pages.platform.admin.system

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class ConfirmUpdateAndReconnectionPopup extends BasePage<ConfirmUpdateAndReconnectionPopup>{
	private def title = id("systemIntegration.update.dialog.title")
	private def content = css("p.MuiDialogContentText-root")
	private def saveOnlyButton = id("systemIntegration.update.dialog.button.save.id")
	private def saveReconnectButton = id("systemIntegration.update.dialog.button.reconnect.id")
	private def cancelButton = id("systemIntegration.update.dialog.button.cancel.id")
	
	public ConfirmUpdateAndReconnectionPopup verifyTitle() {
		WebUI.verifyElementText(title, "Confirm Update and Reconnection")
		return this
	}
	
	public ConfirmUpdateAndReconnectionPopup verifyContent(String connectionName) {
		WebUI.verifyElementText(content, "$connectionName is disconnected. Do you want to update and reconnect the integration?")
		return this
	}
	
	public ConfirmUpdateAndReconnectionPopup clickSaveOnly() {
		WebUI.click(saveOnlyButton)
		return this
	}
	
	public ConfirmUpdateAndReconnectionPopup clickSaveAndReconnect() {
		WebUI.click(saveReconnectButton)
		return this
	}
	
	public ConfirmUpdateAndReconnectionPopup clickCancel() {
		WebUI.click(cancelButton)
		return this
	}
}
