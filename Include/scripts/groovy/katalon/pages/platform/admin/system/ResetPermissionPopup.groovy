package katalon.pages.platform.admin.system

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class ResetPermissionPopup extends BasePage<ResetPermissionPopup> {
	
	private def resetButton = id("admin.system.permission.reset_to_default.delete.button")
	private def cancelButton = id("admin.system.permission.reset_to_default.cancel.button")
	
	public ResetPermissionPopup clickReset() {
		click(resetButton)
		return this
	}
	
	public ResetPermissionPopup clickCancel() {
		click(cancelButton)
		return this
	}
	
	public ResetPermissionPopup verifyTitle() {
		WebUI.verifyElementText(css("h2.MuiDialogTitle-root"), "Reset permission")
		return this
	}
	
	public ResetPermissionPopup verifyContent() {
		WebUI.verifyElementText(css("p.MuiDialogContentText-root"), "This action will restore all roles, except for the custom roles, to the Katalon default permission sets. Please note that this action cannot be undone.")
		return this
	}
}
