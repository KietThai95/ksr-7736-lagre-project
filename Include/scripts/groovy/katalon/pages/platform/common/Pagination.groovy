package katalon.pages.platform.common

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

import internal.GlobalVariable

public class Pagination extends BasePage<Pagination>{

	List<String> numberOfItems = [
		'10',
		'20',
		'50',
		'100'
	]

	// --- The action ---
	public Pagination clickSelectItemNumber(String numberOfItems) {
		WebUI.selectOptionByValue(xpath("//div[contains(@class, 'MuiTablePagination-input')]"), numberOfItems, false)
		return this
	}

	//div[contains(@class, "MuiTablePagination-input")]//*[text()="10"]
	// --- Verification ---

	public Pagination verifyPaginationIsDisplayed(String elementName = "Rows") {
		WebUI.verifyElementVisible(text("$elementName per page:"))
		return this
	}

	public Pagination clickNextBtn() {
		WebUI.click(xpath("//button[@aria-label='Go to next page']"))
		return this
	}
}