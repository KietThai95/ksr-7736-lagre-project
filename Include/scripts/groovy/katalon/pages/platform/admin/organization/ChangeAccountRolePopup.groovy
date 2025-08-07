package katalon.pages.platform.admin.organization

import java.util.stream.Collectors

import org.openqa.selenium.WebElement

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.pages.platform.admin.PermissionTable




public class ChangeAccountRolePopup extends PermissionTable {
	private def title = id("userManagement.dialog.changeRole.title")
	private def cancelButton = id("userManagement.dialog.changeRole.button.cancel")
	private def updateButton = id("userManagement.dialog.changeRole.button.update")
	private def descriptionText = id("userManagement.dialog.changeRole.description")
	private def accountRoleSelection = xpath("//*[@id='userManagement.dialog.changeRole.input.accountRoles.select']//div[@role='button']")
	private def accountRoleOptions = {String role -> xpath("//li[contains(@id,'userManagement.dialog.changeRole.input.accountRoles.item')][string()='$role']")}

	public ChangeAccountRolePopup clickCancel() {
		click(cancelButton)
		return this
	}

	public ChangeAccountRolePopup clickUpdate() {
		click(updateButton)
		return this
	}

	public ChangeAccountRolePopup clickAccountRole() {
		List<WebElement> btn = WebUI.findWebElements(accountRoleSelection, 10)
		if(btn.size() > 0) {
			WebUI.click(accountRoleSelection)
		}else {
			WebUI.click(id("userManagement.dialog.changeRole.input.accountRoles.select"))
		}
		return this
	}

	public ChangeAccountRolePopup selectAccountRole(String role) {
		if(!isRoleSelected(role)) {
			click(accountRoleOptions(role))
		}
		return this
	}

	public ChangeAccountRolePopup unSelectAccountRole(String role) {
		if(isRoleSelected(role)) {
			click(accountRoleOptions(role))
		}
		return this
	}

	public String getAccountRoleValue() {
		List<WebElement> selectedRole = WebUI.findWebElements(xpath("//div[contains(@id,'userManagement.dialog.changeRole.selectAccountRoles')]/span"), 5, FailureHandling.STOP_ON_FAILURE)
		return selectedRole.stream().map{e -> e.getText().toString();}.collect(Collectors.toList()).join(',')
	}

	public ChangeAccountRolePopup verifyErrorMessage(String errorMsg) {
		WebUI.verifyElementText(css("p.Mui-error"), errorMsg)
		return this
	}

	public ChangeAccountRolePopup verifyAccountRoleValue(String roleValue) {
		WebUI.verifyEqual(getAccountRoleValue(), roleValue)
		return this
	}

	public ChangeAccountRolePopup verifyTitle() {
		WebUI.waitForElementVisible(title, 10, FailureHandling.STOP_ON_FAILURE)
		WebUI.verifyElementText(title, "Change Role And Permission")
		return this
	}

	public ChangeAccountRolePopup verifyCancelButtonPresent() {
		WebUI.verifyElementVisible(cancelButton)
		return this
	}

	public ChangeAccountRolePopup verifyAccountRoleSelectionPresent() {
		WebUI.verifyElementVisible(accountRoleSelection)
		return this
	}

	public ChangeAccountRolePopup verifyUpdateButtonPresent() {
		WebUI.verifyElementVisible(updateButton)
		return this
	}

	public ChangeAccountRolePopup verifyDescription(String description) {
		WebUI.verifyElementText(descriptionText, description)
		return this
	}

	public ChangeAccountRolePopup verifyPermissionTablePresent() {
		WebUI.verifyElementVisible(css("div.MuiDialog-container div.MuiDataGrid-root"))
		return this
	}

	private boolean isRoleSelected(String role) {
		WebUI.waitForElementVisible(accountRoleOptions(role), 10)
		return WebUI.getAttribute(accountRoleOptions(role), "aria-selected").equals("true") ? true : false
	}
}
