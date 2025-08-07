package katalon.pages.platform.admin.organization

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class ChangeOrganizationPopup extends BasePage<ChangeOrganizationPopup> {

	private def title = id("userManagement.dialog.changeOrganization.title")
	private def cancelButton = id("userManagement.dialog.changeOrganization.cancelButton")
	private def saveButton = id("userManagement.dialog.changeOrganization.saveButton")
	private def orgDropdown = css("div.MuiDialogContent-root div[role='combobox']")
	private def orgItem = {String name -> xpath("//li[@role='treeitem']//div[contains(text(),'$name')]")}

	public ChangeOrganizationPopup clickSave() {
		click(saveButton)
		return this
	}
	
	public ChangeOrganizationPopup clickCancel() {
		click(cancelButton)
		return this
	}
	
	public ChangeOrganizationPopup selectOrg(String orgName) {
		click(orgDropdown)
		click(orgItem(orgName))
		return this
	}
	
	
	public ChangeOrganizationPopup verifyTitle() {
		verifyElementVisible(title, 10)
		return this
	}
	
	public ChangeOrganizationPopup verifyCancelButtonPresent() {
		WebUI.verifyElementVisible(cancelButton)
		return this
	}
	
	public ChangeOrganizationPopup verifySaveButtonPresent() {
		WebUI.verifyElementVisible(saveButton)
		return this
	}
	
	public ChangeOrganizationPopup verifySaveButtonDisabled() {
		WebUI.verifyElementNotClickable(saveButton)
		return this
	}
	
	public ChangeOrganizationPopup verifyOrganizationDropdownPresent() {
		WebUI.verifyElementVisible(orgDropdown)
		return this
	}
	
	public ChangeOrganizationPopup verifyOrganizationDropdownValue(String orgName) {
		WebUI.verifyElementText(orgDropdown, orgName)
		return this
	}
}
