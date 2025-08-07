package katalon.pages.platform.admin.system

import java.util.stream.Collectors
import org.openqa.selenium.WebElement
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import katalon.fw.lib.BasePage

public class ConfirmPermissionChangesPopup extends BasePage<ConfirmPermissionChangesPopup> {
	private def title = id("systemPermission.dialog.confirm_changes.title")
	private def confirmButton = id("admin.system.permission.confirm_changes.save.button")
	private def cancelButton = id("admin.system.permission.confirm_changes.cancel.button")

	public ConfirmPermissionChangesPopup clickConfirm() {
		click(confirmButton)
		return this
	}

	public ConfirmPermissionChangesPopup clickCancel() {
		click(cancelButton)
		return this
	}

	public ConfirmPermissionChangesPopup verifyTitle() {
		WebUI.verifyElementText(title, "Confirm permission changes")
		return this
	}
	
	public ConfirmPermissionChangesPopup verifyContent(String role) {
		WebUI.verifyElementVisible(xpath("//h6[.='They will affect the access rights and functionalities available to $role.']"))
		List<WebElement> newChange = WebUI.findWebElements(css("div[data-id='new']>div[data-field]"), 10)
		List<WebElement> previousData = WebUI.findWebElements(css("div[data-id='old']>div[data-field]"), 10)
		newChange.remove(0)
		previousData.remove(0)
		
		String newText = newChange.stream().map{e -> e.getText().toString();}.collect(Collectors.toList()).join(';')
		String oldText = previousData.stream().map{e -> e.getText().toString();}.collect(Collectors.toList()).join(';')
		WebUI.verifyNotEqual(newText, oldText)
		return this
	}
}
