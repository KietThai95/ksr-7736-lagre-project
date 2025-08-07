package katalon.pages.platform.admin.system

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class DeleteRolePopup extends BasePage<DeleteRolePopup> {
	private TestObject deleteButton = id("admin.system.permission.remove_role.delete.button")
	private TestObject cancelButton = id("admin.system.permission.remove_role.cancel.button")

	public DeleteRolePopup verifyTitle() {
		WebUI.verifyElementVisible(xpath("//h2[text()='Delete role']"))
		return this
	}

	public DeleteRolePopup verifyContent(String role) {
		WebUI.verifyElementText(css("p.MuiDialogContentText-root"), "You're going to delete \"$role\". Deleting this role will not revoke existing permissions assigned to its members.")
		return this
	}

	public DeleteRolePopup clickDelete() {
		click(deleteButton)
		return this
	}

	public DeleteRolePopup clickCancel() {
		click(cancelButton)
		return this
	}
}
