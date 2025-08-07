package katalon.pages.platform.common

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class Dialog extends BasePage<Dialog>{
	String prefixCss = "[role='dialog']"
	String prefixXpath = "//*[@role='dialog']"

	TestObject title = css("$prefixCss [class*='Title']")
	TestObject content = css("$prefixCss [class*='Content']")

	def btn = { String name -> return xpath("$prefixXpath//button[text()='$name']") }

	public Dialog clickButton(String name) {
		WebUI.click(btn(name))
		return this
	}

	public Dialog verifyDialogContainsTitle(String text) {
		WebUI.verifyElementText(title, text)
		return this
	}

	public Dialog verifyDialogContainsContent(String text) {
		WebUI.verifyElementText(content, text)
		return this
	}
}
