package katalon.pages.platform.admin.project

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.enums.platform.admin.IntegrationTypeEnum
import katalon.fw.lib.BasePage



public class ArchiveProjectConfigurationPopup extends BasePage<ArchiveProjectConfigurationPopup> {

	private def archiveButton = id("projectIntegration.archiveDialog.action.archive")
	private def cancelButton = id("projectIntegration.archiveDialog.action.cancel")
	private def title = id("projectIntegration.archiveDialog.title")
	private def content = css("div.MuiDialogContent-root")


	public ArchiveProjectConfigurationPopup clickCancel() {
		WebUI.click(cancelButton)
		return this
	}

	public ArchiveProjectConfigurationPopup clickArchive() {
		WebUI.click(archiveButton)
		sleep(2)
		return this
	}

	public ArchiveProjectConfigurationPopup verifyTitle() {
		WebUI.verifyElementText(title, "Archive Project Configuration", FailureHandling.CONTINUE_ON_FAILURE)
		return this
	}

	public ArchiveProjectConfigurationPopup verifyContent(IntegrationTypeEnum integrationType) {
		String expectedContent = ''
		switch(integrationType) {
			case integrationType.GITHUB:
				expectedContent = "Are you sure you want to archive this ${integrationType.value} repository configuration? You can unarchive it later."
				break;
			default:
				expectedContent = "Are you sure you want to archive this ${integrationType.value} project configuration? You can unarchive it later."
				break;
		}
		WebUI.verifyElementText(content, expectedContent, FailureHandling.CONTINUE_ON_FAILURE)
		return this
	}
}