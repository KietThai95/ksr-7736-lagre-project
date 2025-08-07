package katalon.pages.platform.admin.system

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class ConfirmConnectionPopup extends BasePage<ConfirmConnectionPopup> {
	private def disconnectTitle = id("systemIntegration.disconnect.dialog.title")
	private def reconnectTitle = id("systemIntegration.reconnect.dialog.title")
	private def content = css("div.MuiDialogContent-root p")
	private def disconnectButton = id("systemIntegration.disconnect.dialog.button.disconnect.id")
	private def reconnectButton = id("systemIntegration.reconnect.dialog.button.reconnect.id")
	private def cancelButton = id("systemIntegration.disconnect.dialog.button.cancel.id")

	public ConfirmConnectionPopup clickDisconnect() {
		WebUI.click(disconnectButton)
		sleep(2)
		return this
	}
	
	public ConfirmConnectionPopup clickReconnect() {
		WebUI.click(reconnectButton)
		sleep(2)
		return this
	}
	
	public ConfirmConnectionPopup verifyDisconnectTitle(String type) {
		WebUI.verifyElementText(disconnectTitle, "Confirm Disconnection of $type Integration")
		return this
	}
	
	public ConfirmConnectionPopup verifyReconnectTitle(String type) {
		WebUI.verifyElementText(reconnectTitle, "Confirm Reconnection of $type Integration")
		return this
	}
	
	public ConfirmConnectionPopup verifyReconnectContent(String name) {
		WebUI.verifyElementText(content,"Are you sure you want to reconnect $name?")
		return this
	}
	
	public ConfirmConnectionPopup verifyDisconnectContent(String name) {
		WebUI.verifyElementText(content,"Are you sure you want to disconnect $name?")
		return this
	}
}
