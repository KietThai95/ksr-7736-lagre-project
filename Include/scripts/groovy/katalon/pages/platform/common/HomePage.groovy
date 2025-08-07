package katalon.pages.platform.common

import org.openqa.selenium.JavascriptExecutor

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.fw.lib.BasePage

public class HomePage extends BasePage<HomePage>{
	public HomePage navigateTo(String projectId) {
		WebUI.waitForElementVisible(id("toolbar"), GlobalVariable.sleepSomeTime)
		WebUI.navigateToUrl(String.format(GlobalVariable.platformUrl + "project/%s/", projectId))
		WebUI.waitForElementVisible(text("Home"), GlobalVariable.sleepSomeTime)
		return this
	}

	public HomePage closeFeedback() {
		if(WebUI.waitForElementPresent(xpath("//us-bubble"), GlobalVariable.sleepSomeTime)) {
			resetDriver()
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("document.querySelector('us-bubble').shadowRoot.querySelector('#appRoot button').click()")
		}
		return this
	}
}
