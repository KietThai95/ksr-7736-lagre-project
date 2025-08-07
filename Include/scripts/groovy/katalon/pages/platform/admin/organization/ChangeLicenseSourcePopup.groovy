package katalon.pages.platform.admin.organization

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class ChangeLicenseSourcePopup  extends BasePage<ChangeLicenseSourcePopup> {
	private def title = id("userManagement.dialog.changeLicenseSource.title")
	private def changeLicenseSourceDropdown = id("userManagement.dialog.changeLicenseSource.licenseSource.select")
	private def saveButton = id("userManagement.dialog.changeLicenseSource.button.save")
	private def cancelButton = id("userManagement.dialog.changeLicenseSource.button.cancel")
	
	public ChangeLicenseSourcePopup selectLicenseSourceItem(String accountId = "0") {
		WebUI.click(css("li[id='userManagement.dialog.addToProject.projectTreeView-$accountId']"))
		return this
	}
	
	public ChangeLicenseSourcePopup clickLicenseSourceDropdown() {
		WebUI.click(changeLicenseSourceDropdown)
		return this
	}
	
	public ChangeLicenseSourcePopup clickSave() {
		click(saveButton)
		return this
	}

	public ChangeLicenseSourcePopup clickCancel() {
		click(cancelButton)
		return this
	}


	public ChangeLicenseSourcePopup verifyTitle() {
		WebUI.verifyElementText(title, "Change License Source")
		return this
	}

	public ChangeLicenseSourcePopup verifyCancelButtonPresent() {
		WebUI.verifyElementVisible(cancelButton)
		return this
	}

	public ChangeLicenseSourcePopup verifySaveButtonPresent() {
		WebUI.verifyElementVisible(saveButton)
		return this
	}

	public ChangeLicenseSourcePopup verifySaveButtonDisabled() {
		WebUI.verifyElementNotClickable(saveButton)
		return this
	}

	public ChangeLicenseSourcePopup verifyLicenseSourceDropdownValue(String orgName) {
		WebUI.verifyElementText(changeLicenseSourceDropdown, orgName, FailureHandling.CONTINUE_ON_FAILURE)
		return this
	}
	
	public ChangeLicenseSourcePopup verifyError(String message) {
		WebUI.verifyElementText(css(".MuiDialogContent-root p"), message)
		return this
	}
	
}
