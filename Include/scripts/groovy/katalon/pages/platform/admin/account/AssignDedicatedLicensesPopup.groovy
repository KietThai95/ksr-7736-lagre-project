package katalon.pages.platform.admin.account

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage



public class AssignDedicatedLicensesPopup extends BasePage<AssignDedicatedLicensesPopup>{
	private def title = css("div.MuiDialogTitle-root")
	private def cancelButton = id("licenseManagement.dialog.licenseSource.assign.cancel.button")
	private def assignButton = id("licenseManagement.dialog.licenseSource.assign.assign.button")
	private def orgDropdown = id("licenseManagement.dialog.licenseSource.assign.select")
	private def assignLicenseSourceField = id("licenseManagement.dialog.licenseSource.assign.input")
	
	public AssignDedicatedLicensesPopup verifyTitle() {
		WebUI.verifyElementText(title, "Assign Dedicated Licenses")
		return this
	}
	
	public AssignDedicatedLicensesPopup verifyCancelButtonClickable() {
		WebUI.verifyElementClickable(cancelButton)
		return this
	}
	
	public AssignDedicatedLicensesPopup verifyAssignlButtonClickable() {
		WebUI.verifyElementClickable(assignButton)
		return this
	}
	
	public AssignDedicatedLicensesPopup verifyAssignlButtonPresent() {
		verifyElementVisible(assignButton, 5)
		return this
	}
	
	public AssignDedicatedLicensesPopup verifyOrgDropdwonPresent() {
		verifyElementVisible(orgDropdown, 5)
		return this
	}
	
	public AssignDedicatedLicensesPopup verifyAssignLicenseSourceFieldPresent() {
		verifyElementVisible(assignLicenseSourceField, 5)
		return this
	}
}
