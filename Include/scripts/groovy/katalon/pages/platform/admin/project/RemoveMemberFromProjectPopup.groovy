package katalon.pages.platform.admin.project

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage



public class RemoveMemberFromProjectPopup extends BasePage<RemoveMemberFromProjectPopup>{
	private def title = id("projectMember.dialog.removeUser.title")
	private def content = css("div.MuiDialogContent-root p")
	private def confirmButton = id("projectMember.dialog.removeUser.button")
	private def cancelButton = id("projectMember.dialog.removeUser.cancel")

	public RemoveMemberFromProjectPopup clickConfirm() {
		click(confirmButton)
		return this
	}

	public RemoveMemberFromProjectPopup clickCancel() {
		click(cancelButton)
		return this
	}

	public RemoveMemberFromProjectPopup verifyTitle() {
		WebUI.verifyElementText(title, "Remove Member From Project")
		return this
	}

	public RemoveMemberFromProjectPopup verifyContent() {
		WebUI.verifyElementText(content, "Are you sure you want to remove this member from the project? This action will revoke their access, and they will no longer be able to view or contribute to the project.")
		return this
	}
}
