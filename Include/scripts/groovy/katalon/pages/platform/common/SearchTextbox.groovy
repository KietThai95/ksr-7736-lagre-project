package katalon.pages.platform.common

import org.openqa.selenium.Keys

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage
import katalon.pages.platform.reports.ReportLibraryPage

public class SearchTextbox extends BasePage<ReportLibraryPage> {
	
	def searchField = xpath("//input[contains(@placeholder,'Search')] | //input[@type='search']")
	
	public SearchTextbox inputSearch(String searchString) {
		WebUI.setText(searchField, searchString)
		return this
	}
		
	public SearchTextbox inputSearchWithBebounce(String searchString) {
		for (String input : searchString.split("")) {
			WebUI.sendKeys(searchField, input)
			WebUI.delay(1)
		}
		return this
	}
	
	public SearchTextbox clearSearch() {
		WebUI.sendKeys(searchField, Keys.chord(Keys.COMMAND, Keys.CONTROL, "a"))
		WebUI.sendKeys(searchField, Keys.chord(Keys.DELETE))
		return this
	}
	
	public SearchTextbox pressEnter() {
		String osName = System.getProperty("os.name").toLowerCase()
		osName.contains("mac") ? WebUI.sendKeys(searchField, Keys.chord(Keys.RETURN)) : WebUI.sendKeys(searchField, Keys.chord(Keys.ENTER))
		return this
	}
}
