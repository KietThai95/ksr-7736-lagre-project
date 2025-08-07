package katalon.pages.platform.admin.project

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.enums.platform.admin.IntegrationTypeEnum
import katalon.fw.lib.BasePage



public class UnarchiveProjectConfigurationPopup extends BasePage<UnarchiveProjectConfigurationPopup> {

	private def unarchiveButton = id("projectIntegration.unarchiveDialog.action.archive")
	private def cancelButton = id("projectIntegration.unarchiveDialog.action.cancel")
	private def title = id("projectIntegration.unarchiveDialog.title")
	private def content = css("div.MuiDialogContent-root")


	public UnarchiveProjectConfigurationPopup clickCancel() {
		WebUI.click(cancelButton)
		return this
	}

	public UnarchiveProjectConfigurationPopup clickUnarchive() {
		WebUI.click(unarchiveButton)
		sleep(2)
		return this
	}

	public UnarchiveProjectConfigurationPopup verifyTitle() {
		WebUI.verifyElementText(title, "Unarchive Project Configuration")
		return this
	}

	public UnarchiveProjectConfigurationPopup verifyContent(IntegrationTypeEnum integrationType) {
		String expectedContent = ''
		switch(integrationType) {
			case integrationType.GITHUB:
				expectedContent = "Are you sure you want to unarchive this ${integrationType.value} repository configuration? This will make it ACTIVE and available for use again."
				break;
			default:
				expectedContent = "Are you sure you want to unarchive this ${integrationType.value} project configuration? This will make it ACTIVE and available for use again."
				break;
		}
		WebUI.verifyElementText(content, expectedContent, FailureHandling.CONTINUE_ON_FAILURE)
		return this
	}
}
