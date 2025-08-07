package katalon.pages.platform.executions

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.keyword.internal.WebUIAbstractKeyword

import internal.GlobalVariable
import katalon.fw.lib.BasePage

public class AdvancedSettingsDialog extends BasePage<AdvancedSettingsDialog>{
	TestObject switchTgl = xpath("//*[@role='dialog']//*[@type='checkbox']")
	TestObject enableVisualTgl = xpath("//span[@class='Katalon-checkedIcon']")
	TestObject kreVer = xpath("//*[./*[text()='Katalon Runtime Engine Version']]//input")
	TestObject ddVisualTesting = xpath("//input[@role ='combobox' and @value = 'Generate a new Baseline Collection']")
	TestObject saveBtn = xpath("//*[text() = 'Save']")
	
	def selectOptionDd = {String name -> xpath("//li[@role='option']/div[text() ='$name']")}
	
//Action
	public AdvancedSettingsDialog enableVisualTestingToggle() {
		boolean isToggleOn = WebUI.verifyElementVisible(enableVisualTgl, FailureHandling.OPTIONAL)
		if (!isToggleOn) {
			WebUI.click(switchTgl)
		}
		return this
	}
	
	public AdvancedSettingsDialog selectBaselineCollection(String baselineName) {
		WebUI.click(ddVisualTesting)
		WebUI.click(selectOptionDd(baselineName))
		return this
	}
	
	public AdvancedSettingsDialog selectKRE(String version) {
		WebUI.click(kreVer)
		WebUI.click(selectOptionDd(version))
		return this
	}
	
	public AdvancedSettingsDialog clickSaveBtn() {
		WebUI.click(saveBtn)
		return this
	} 
	
	
// Verification
	public AdvancedSettingsDialog verifyVisualToggleClickable() {
		WebUI.verifyElementClickable(visualToggle)
		return this
	}

	public AdvancedSettingsDialog verifyKREClickable() {
		WebUI.verifyElementClickable(kreVer)
		return this
	}
}
