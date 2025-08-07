package katalon.pages.platform.common

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class ComingSoonPage extends BasePage<ComingSoonPage> {
	TestObject comingSoonIcon = css("[data-testid='ComingSoonIcon']")
	private static final String COMING_SOON_TEXT = "Coming Soon"
	private static final String READY_TO_TEST_TEXT = "Get Ready To Test!"
	private def comingSoonContent = {String text -> xpath("//p[contains(@class,'MuiTypography-root')][text()='$text']")}
	
	public ComingSoonPage verifyPageDisplayed() {
		WebUI.verifyElementVisible(comingSoonIcon)
		WebUI.verifyElementVisible(comingSoonContent(COMING_SOON_TEXT))
		WebUI.verifyElementVisible(comingSoonContent(READY_TO_TEST_TEXT))
		return this
	}
}
