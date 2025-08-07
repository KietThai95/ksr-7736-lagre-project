package katalon.pages.platform.common

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class ToastMessage extends BasePage<ToastMessage>{
	def message = { text -> xpath("//*[contains(@class,'notistack-Snackbar')]//*[contains(text(),\"$text\")]") }
	TestObject viewButton = xpath("//button[@type = 'button' and (text() = 'View' or . = 'View')]")
	TestObject viewDefectButton = xpath("//button[@type = 'button' and (text() = 'View Defect' or . = 'View Defect')]")

	public ToastMessage verifyMessage(String text) {
		WebUI.verifyElementVisible(message(text))
		return this
	}

	public ToastMessage clickViewButton() {
		WebUI.click(viewButton)
		return this
	}

	public ToastMessage clickViewDefectButton() {
		WebUI.click(viewDefectButton)
		return this
	}
}
