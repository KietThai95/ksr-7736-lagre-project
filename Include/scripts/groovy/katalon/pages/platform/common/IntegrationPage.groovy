package katalon.pages.platform.common

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class IntegrationPage extends BasePage<IntegrationPage>{
	
	public IntegrationPage verifyValueOfBoard(String expectedText) {
		WebUI.verifyElementVisible(xpath("//div[@class = 'col-4' and text() = '${expectedText}']"))
		return this
	}
	
	public IntegrationPage verifyTitleJiraEntityIsDisplayed(String expectedText) {
		WebUI.verifyElementVisible(xpath("//*[text() = '${expectedText}']"))
		return this
	}
	
	public IntegrationPage verifyJiraValueMapping(String expectedVaue) {
		WebUI.verifyElementVisible(xpath("//input[@value= '${expectedVaue}']"))
		return this
	}	 
	
	
}
