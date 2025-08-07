package katalon.pages.platform.admin.system

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage



public class AddRolePopup extends BasePage<AddRolePopup>{
	private TestObject title = id("systemPermission.dialog.add_role.title")
	private TestObject roleNameTextBox = xpath("//div[text()='Role name']//following-sibling::div//input")
	private TestObject saveButton = id("admin.system.permission.add_role.save.button")
	private TestObject cancelButton = id("admin.system.permission.add_role.cancel.button")
	private TestObject accountRoleRadioLabel = xpath("//input[@type='radio' and @value='account']/parent::span/following-sibling::span")
	private TestObject projectRoleRadioLabel = xpath("//input[@type='radio' and @value='project']/parent::span/following-sibling::span")


	/* ACTION FUNCTIONS*/
	
	public AddRolePopup inputRoleNameTextBox(String name) {
		clearTextAndSendKeysByActions(roleNameTextBox, name)
		return this
	}
	
	public AddRolePopup selectType(String type) {
		if (type.equalsIgnoreCase("project")) {
			selectProjectRole()
		}else if (type.equalsIgnoreCase("account")) {
			selectAccountRole()
		}
		return this
	}
	
	public AddRolePopup selectAccountRole() {
		click(accountRoleRadioLabel)
		return this
	}
	
	public AddRolePopup selectProjectRole() {
		click(projectRoleRadioLabel)
		return this
	}
	
	public AddRolePopup clickSave() {
		click(saveButton)
		return this
	}
	
	public AddRolePopup clickCancel() {
		click(cancelButton)
		return this
	}
	
	/* VERIFY FUNCTIONS*/
	
	public AddRolePopup verifyTitle() {
		WebUI.verifyElementText(title, "Add role")
		return this
	}

	public AddRolePopup verifyRoleNameTextBoxPresent() {
		WebUI.verifyElementVisible(roleNameTextBox)
		return this
	}

	public AddRolePopup verifyTypeRadioPresent() {
		WebUI.verifyElementText(id("systemPermission.dialog.add_role.radioLabel"), "Type")
		WebUI.verifyElementVisible(accountRoleRadioLabel)
		WebUI.verifyElementVisible(projectRoleRadioLabel)
		return this
	}

	public AddRolePopup verifySaveBtnClickable() {
		WebUI.verifyElementClickable(saveButton)
		return this
	}

	public AddRolePopup verifyCancelBtnClickable() {
		WebUI.verifyElementClickable(cancelButton)
		return this
	}
}
