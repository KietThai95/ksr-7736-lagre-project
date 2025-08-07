package katalon.pages.platform.admin.organization

import java.util.stream.Collectors

import org.openqa.selenium.WebElement

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.pages.platform.admin.PermissionTable

public class ChangeProjectRolePopup extends PermissionTable {
	private def title = id("userManagement.dialog.viewProjectRole.title")
	private def cancelButton = id("userManagement.dialog.changeProjectRole.button.cancel")
	private def updateButton = id("userManagement.dialog.changeProjectRole.button.update")
	private def descriptionText = id("userManagement.dialog.changeProjectRole.description")
	private def roleSelection = xpath("//*[@id='userManagement.dialog.viewRole.input.projectRoles.select']//div[@role='button']")
	private def roleOptions = {String role -> xpath("//li[contains(@id,'userManagement.dialog.changeRole.input.projectRoles.item')][string()='$role']")}

	public ChangeProjectRolePopup clickCancel() {
		click(cancelButton)
		return this
	}

	public ChangeProjectRolePopup clickUpdate() {
		click(updateButton)
		return this
	}

	public ChangeProjectRolePopup clickProjectRole() {
		List<WebElement> btn = WebUI.findWebElements(roleSelection, 10)
		if(btn.size() > 0) {
			WebUI.click(roleSelection)
		}else {
			WebUI.click(id("userManagement.dialog.viewRole.input.projectRoles.select"))
		}
		return this
	}

	public ChangeProjectRolePopup selectProjectRole(String role) {
		if(!isRoleSelected(role)) {
			click(roleOptions(role))
		}
		return this
	}

	public ChangeProjectRolePopup unSelectProjectRole(String role) {
		if(isRoleSelected(role)) {
			click(roleOptions(role))
		}
		return this
	}

	public String getProjectRoleValue() {
		List<WebElement> selectedRole = WebUI.findWebElements(xpath("//div[contains(@id,'userManagement.dialog.changeRole.selectAccountRoles')]/span"), 5, FailureHandling.STOP_ON_FAILURE)
		return selectedRole.stream().map{e -> e.getText().toString();}.collect(Collectors.toList()).join(',')
	}

	public ChangeProjectRolePopup verifyErrorMessage(String errorMsg) {
		WebUI.verifyElementText(css("p.Mui-error"), errorMsg)
		return this
	}

	public ChangeProjectRolePopup verifyProjectRoleValue(String roleValue) {
		WebUI.verifyEqual(getProjectRoleValue(), roleValue)
		return this
	}

	public ChangeProjectRolePopup verifyTitle() {
		WebUI.waitForElementVisible(title, 10, FailureHandling.STOP_ON_FAILURE)
		WebUI.verifyElementText(title, "Change Role And Permission")
		return this
	}

	public ChangeProjectRolePopup verifyCancelButtonPresent() {
		WebUI.verifyElementVisible(cancelButton)
		return this
	}

	public ChangeProjectRolePopup verifyProjectRoleSelectionPresent() {
		WebUI.verifyElementVisible(roleSelection)
		return this
	}

	public ChangeProjectRolePopup verifyUpdateButtonPresent() {
		WebUI.verifyElementVisible(updateButton)
		return this
	}

	public ChangeProjectRolePopup verifyDescription(String description) {
		WebUI.verifyElementText(descriptionText, description)
		return this
	}

	public ChangeProjectRolePopup verifyPermissionTablePresent() {
		WebUI.verifyElementVisible(css("div.MuiDialog-container div.MuiDataGrid-root"))
		return this
	}

	private boolean isRoleSelected(String role) {
		WebUI.waitForElementVisible(roleOptions(role), 10)
		return WebUI.getAttribute(roleOptions(role), "aria-selected").equals("true") ? true : false
	}
}
