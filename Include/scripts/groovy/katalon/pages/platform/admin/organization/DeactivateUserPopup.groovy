package katalon.pages.platform.admin.organization

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage



public class DeactivateUserPopup extends BasePage<DeactivateUserPopup>{
	private def title = id("userManagement.dialog.deactivate.title")
	private def deactivateButton = id("userManagement.dialog.deactivate.deactivateButton")
	private def cancelButton = id("userManagement.dialog.actions.cancel")
	private def content = css("div.MuiDialogContent-root p")
	
	
	public DeactivateUserPopup clickDeactivate() {
		click(deactivateButton)
		waitUntilElementInvisibleWithWebDriverWait(title, 10)
		return this
	}
	
	public DeactivateUserPopup clickCancel() {
		click(cancelButton)
		return this
	}
	
	public DeactivateUserPopup verifyDeactivateButtonClickable() {
		WebUI.verifyElementClickable(deactivateButton)
		return this
	}
	
	public DeactivateUserPopup verifyCancelButtonClickable() {
		WebUI.verifyElementClickable(cancelButton)
		return this
	}
	
	public DeactivateUserPopup verifyTitle() {
		WebUI.verifyElementText(title, "Deactivate User From Account")
		return this
	}
	
	public DeactivateUserPopup verifyContent(String username) {
		WebUI.verifyElementText(content, "Are you sure to deactivate $username? \n This will automatically revoke their assigned licenses and restrict access to all Projects under this Account. You can still add them to the Account again later, but they will have to go through the activation process again.")
		return this
	}
}
