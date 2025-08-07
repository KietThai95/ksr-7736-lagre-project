package katalon.pages.platform.manualtest
import katalon.fw.lib.BasePage
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable
import org.openqa.selenium.Keys

public class SelectConfigurationsDialog extends BasePage<SelectConfigurationsDialog>{
	private TestObject selectConfigurationsDialog = xpath("//div[contains(@class,'MuiPaper-root')]//div[contains(@class,'MuiDialogTitle-root')][text()='Select Configurations']")
	private TestObject cancelBtnOnSelectConfigurationsDialog = xpath("//button[@data-testid='select-configurations-dialog-cancel-button']")
	private TestObject saveBtnOnSelectConfigurationsDialog = xpath("//button[@data-testid='select-configurations-dialog-save-button']")
	private TestObject addNewEnvBtnOnSelectConfigurationsDialog = xpath("//button[@data-testid='environment-add-new-button']")

	private def inputEnvCellSelectConfigurationsDialog = {String rowId, String fieldName -> xpath("//div[@data-testid='environment-row' and .//span][${rowId}]//div[@data-testid='${fieldName}']//input")}

	public SelectConfigurationsDialog verifySelectConfigurationsDialogIsDisplayed() {
		WebUI.verifyElementVisible(selectConfigurationsDialog)
		return this
	}
	
	private void selectOption(String rowId, String fieldName, String value) {
		TestObject cell = inputEnvCellSelectConfigurationsDialog(rowId, fieldName)
		WebUI.setText(cell, value)
		WebUI.sendKeys(cell, Keys.chord(Keys.ARROW_DOWN, Keys.ENTER))
	}

	public SelectConfigurationsDialog inputEnv(String rowId, String os, String osVersion, String browser, String brVersion) {
		selectOption(rowId, "osName", os)
		selectOption(rowId, "osVersion", osVersion)
		selectOption(rowId, "browserName", browser)
		selectOption(rowId, "browserVersion", brVersion)
		return this
	}
	
	public SelectConfigurationsDialog clickAddNewEnvButton() {
		WebUI.click(addNewEnvBtnOnSelectConfigurationsDialog)
		return this
	}

	public SelectConfigurationsDialog clickSaveBtnOnSelectConfigurationsDialog() {
		WebUI.click(saveBtnOnSelectConfigurationsDialog)
		return this
	}
	
	public SelectConfigurationsDialog clickCancelBtnOnSelectConfigurationsDialog() {
		WebUI.click(cancelBtnOnSelectConfigurationsDialog)
		return this
	}

	public SelectConfigurationsDialog verifySelectConfigurationsDialogIsDisappeared() {
		WebUI.verifyElementNotPresent(selectConfigurationsDialog, GlobalVariable.sleepSomeTime)
		return this
	}	
}
