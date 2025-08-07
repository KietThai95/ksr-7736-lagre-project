package katalon.pages.platform.admin.organization

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage



public class AddMemberProjectPopup extends BasePage<AddMemberProjectPopup> {
	
	private def title = css("div.MuiDialogTitle-root")
	private def projectRoleDropdown = id("projectMember.dialog.selectRoles.input.id")
	private def searchInputField = id("admin-user-management-search-project")
	private def addButton = id("projectMember.dialog.add.button")
	private def cancelButton = id("projectMember.dialog.add.cancel.button")
	private def roleOption = {String role -> xpath("//li[@role='option'][*[text()='$role']]")}
	
	public AddMemberProjectPopup clickAddButton() {
		click(addButton)
		return this
	}
	
	public AddMemberProjectPopup clickMemberDropdown() {
		click(text("Select members"))
		return this
	}
	
	public AddMemberProjectPopup selectMembers(String email) {
		clearTextAndSendKeysByActions(searchInputField, email)
		WebUI.click(css("li[id='$email'] input"))
		return this
	}
	
	public AddMemberProjectPopup clickProjectRoleDropdown() {
		click(projectRoleDropdown)
		return this
	}
	
	public AddMemberProjectPopup selectRole(String role) {
		if(!isRoleSelected(role)) {
			click(roleOption(role))
		}
		return this
	}
	
	public ChangeProjectRolePopup unSelectProjectRole(String role) {
		if(isRoleSelected(role)) {
			click(roleOption(role))
		}
		return this
	}
	
	public AddMemberProjectPopup verifyTitle() {
		WebUI.verifyElementText(title, "Add Members")
		return this
	}
	
	public AddMemberProjectPopup verifyAddButtonPresent() {
		WebUI.verifyElementVisible(addButton)
		return this
	}
	
	public AddMemberProjectPopup verifyCancelButtonClickable() {
		WebUI.verifyElementClickable(cancelButton)
		return this
	}
	
	private boolean isRoleSelected(String role) {
		WebUI.waitForElementVisible(roleOption(role), 10)
		return WebUI.getAttribute(roleOption(role), "aria-selected").equals("true") ? true : false
	}
}
