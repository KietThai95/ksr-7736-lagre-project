package katalon.pages.platform.common

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class NotFoundPage extends BasePage<NotFoundPage> {
	TestObject notFoundIcon = css("[data-testid='NotFoundIcon']")
	
	public NotFoundPage verifyPageDisplayed() {
		WebUI.verifyElementVisible(notFoundIcon)
		WebUI.verifyElementVisible(text("Page not found"))
		WebUI.verifyElementVisible(text("Something went wrong. Please try again."))
		return this
	}
}
