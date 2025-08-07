package katalon.pages.platform.common

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class HelperText extends BasePage<HelperText>{
	def helperText = { String text -> xpath("//*[contains(@id,'helper-text') and contains(.,'$text')]") }

	public HelperText verifyHelperTextContains(String text) {
		WebUI.verifyElementVisible(helperText(text))
		return this
	}
}
