package katalon.pages.platform.manualtest

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.constants.platform.manualtest.Message
import katalon.fw.lib.BasePage

public class GenerateStepsDialog extends BasePage<GenerateStepsDialog>{
	private def title = {String title -> xpath("//div[text()='${title}']")}
	private def msg = {String msg -> xpath("//p[text()='${msg}']")}
	private def stepContentOnGenerateStepsDialog = {String rowID, String fieldName -> xpath("(//div[@data-rowindex='${rowID}']//div[@data-field='${fieldName}'])[2]")}

	public GenerateStepsDialog waitUntilSaveButtonEnabled() {
		WebUI.waitForElementClickable(btn("Save"), 60)
		return this
	}
	
	public GenerateStepsDialog clickRetryRegenerationButton() {
		WebUI.click(btn("Retry Generation"))
		return this
	}
	
	public GenerateStepsDialog clickSaveButton() {
		WebUI.click(btn("Save"))
		return this
	}
	
	public GenerateStepsDialog clickCancelButton() {
		WebUI.click(btn("Cancel"))
		return this
	}
	
	public GenerateStepsDialog clickOverwriteButtonOnConfirmMsg() {
		WebUI.click(btn("Overwrite"))
		return this
	}
	
	public String getStepContent(String rowID, String fieldName) {
		
		return WebUI.getText(stepContentOnGenerateStepsDialog(rowID, fieldName))
	}
	
	public GenerateStepsDialog verifyTitleOfConfirmMsg() {
		WebUI.verifyTextPresent(Message.OVERWRITE_GENERATE_STEP_TITLE, false)
		return this
	}
	
	public GenerateStepsDialog verifyContentOfConfirmMsg() {
		WebUI.verifyTextPresent(Message.OVERWRITE_GENERATE_STEP_MSG, false)
		return this
	}

}
