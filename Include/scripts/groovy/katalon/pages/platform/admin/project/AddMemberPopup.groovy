package katalon.pages.platform.admin.project

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage
import katalon.pages.platform.admin.organization.ChangeProjectRolePopup



public class AddMemberPopup extends BasePage<AddMemberPopup> {
	private def title = css("div.MuiDialogTitle-root")
	private def memberCombobox = id("admin.projectMember.dialog.add.memberLabel")
	private def roleCombobox = id("projectMember.dialog.selectRoles.input.id")
	private def cancelButton = id("projectMember.dialog.add.cancel.button")
	private def addButton = id("projectMember.dialog.add.button")
	private def roleOptions = {String role -> xpath("//li[contains(@id,'projectMember.dialog.selectRoles.input.projectRoles.item')][string()='$role']")}
	

	public AddMemberPopup clickMemberDropdown() {
		WebUI.click(memberCombobox)
		return this
	}
	
	public AddMemberPopup searchMember(String email) {
		clearTextAndSendKeysByActions(id("admin-user-management-search-project"), email)
		return this
	}
	
	public AddMemberPopup selectMember(String email) {
		WebUI.click(css("li[id='$email'] input[type='checkbox']"))
		return this
	}
	
	public AddMemberPopup clickRoleDropdown() {
		WebUI.click(roleCombobox)
		return this
	}
	
	public AddMemberPopup selectProjectRole(String role) {
		if(!isRoleSelected(role)) {
			click(roleOptions(role))
		}
		return this
	}

	public AddMemberPopup unSelectProjectRole(String role) {
		if(isRoleSelected(role)) {
			click(roleOptions(role))
		}
		return this
	}
	
	public AddMemberPopup clickAdd() {
		verifyAddButtonClickable()
		WebUI.click(addButton)
		return this
	}
	
	
	public AddMemberPopup verifyTitle() {
		WebUI.verifyElementText(title, "Add Members")
		return this
	}

	public AddMemberPopup verifySelectMemberDropdownPresent() {
		WebUI.verifyElementVisible(memberCombobox)
		return this
	}
	
	public AddMemberPopup verifySelectRoleDropdownPresent() {
		WebUI.verifyElementVisible(roleCombobox)
		return this
	}

	public AddMemberPopup verifyCancelButtonClickable() {
		WebUI.verifyElementClickable(cancelButton)
		return this
	}

	public AddMemberPopup verifyAddButtonClickable() {
		WebUI.verifyElementClickable(addButton)
		return this
	}

	public AddMemberPopup verifyAddButtonPresent() {
		WebUI.verifyElementVisible(addButton)
		return this
	}
	
	private boolean isRoleSelected(String role) {
		WebUI.waitForElementVisible(roleOptions(role), 10)
		return WebUI.getAttribute(roleOptions(role), "aria-selected").equals("true") ? true : false
	}
}
