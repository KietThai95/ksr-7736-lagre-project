package katalon.pages.platform.common

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class AccessDeniedPage extends BasePage<AccessDeniedPage>{
	TestObject accessDeniedIcon = css("[data-testid='AccessDeniedIcon']")

	public AccessDeniedPage verifyPageDisplayed() {
		WebUI.verifyElementVisible(accessDeniedIcon)
		WebUI.verifyElementVisible(text("Access Denied"))
		return this
	}

	public AccessDeniedPage verifyMessageDisplayed(String message = "Permission is required to view this content.") {
		WebUI.verifyElementVisible(text(message))
		return this
	}
}
