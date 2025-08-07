package katalon.pages.platform.common

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.Page
import katalon.utilities.DateTimeUtility

public class AdvancedFilter extends Filter{

	// Date range
	TestObject lastMonthDateBtn = xpath("//div[@role='row'][last()]/div[descendant::button[@data-timestamp]][last()]//button")
	TestObject firstMonthDateBtn = xpath("//div[@role='row'][1]/div[descendant::button[@data-timestamp]][1]//button")
	def dateBtn = {String dataTimestamp -> return xpath("//button[@data-timestamp="+dataTimestamp+"]")}
	TestObject previousMonthButton = xpath("//button[@title='Previous month']")
	TestObject nextMonthButton = xpath("//button[@title='Next month']")

	// Iteration
	String popover = "//*[contains(@class,'MuiPopover-root')]"
	String tooltip = "//*[@role='tooltip']"
	def searchInFilter = xpath("$popover//input")
	def tabInFilter = {String tabName -> return xpath("$popover//button[not(@role) and text()='$tabName'] | $tooltip//li[.='$tabName']")}
	def advanceFilterOption = {String option -> return xpath("//div[contains(@class,'not-select') and contains(.,'$option')]")}
	def subFilter = {String name -> return xpath("$popover//*[contains(@class,'MuiTabs')]//button[text()='$name']")}
	def subFilterTxt = xpath("$popover//*[contains(@class,'MuiTabPanel')]//*[text()]")

	// -- Override --
	@Override
	public AdvancedFilter clickFilter(String filterName) {
		super.clickFilter(filterName)
		return this
	}

	// --- The action ---
	public AdvancedFilter clickSubFilter(String subFilterName) {
		WebUI.click(subFilter(subFilterName))
		return this
	}

	public AdvancedFilter clickTab(String tabName) {
		WebUI.click(tabInFilter(tabName))
		return this
	}

	public AdvancedFilter selectFilterOption(String tabName, String filterValue) {
		WebUI.click(tabInFilter(tabName))
		WebUI.click(advanceFilterOption(filterValue))
		return this
	}

	public AdvancedFilter selectDate(String date) {
		def dataTimestamp = Page.nav(DateTimeUtility).convertDateToMillis(date)
		def lastMonthDateMillis = WebUI.getAttribute(lastMonthDateBtn, "data-timestamp").toLong()
		def firstMonthDateMillis = WebUI.getAttribute(firstMonthDateBtn, "data-timestamp").toLong()
		int count = 0;

		while(firstMonthDateMillis > dataTimestamp && count < 24) {
			WebUI.click(previousMonthButton)
			lastMonthDateMillis = WebUI.getAttribute(lastMonthDateBtn, "data-timestamp").toLong()
			firstMonthDateMillis = WebUI.getAttribute(firstMonthDateBtn, "data-timestamp").toLong()
			count++
		}

		while(lastMonthDateMillis < dataTimestamp && count < 24) {
			WebUI.click(nextMonthButton)
			lastMonthDateMillis = WebUI.getAttribute(lastMonthDateBtn, "data-timestamp").toLong()
			firstMonthDateMillis = WebUI.getAttribute(firstMonthDateBtn, "data-timestamp").toLong()
			count++
		}


		click(xpath("//button[@data-timestamp="+dataTimestamp+"]"))
		return this
	}

	public AdvancedFilter clickApplyButton() {
		WebUI.click(btn("Apply"))
		return this
	}

	public AdvancedFilter clickCancelButton() {
		WebUI.click(btn("Cancel"))
		return this
	}
	
	// --- Verification ---
	public AdvancedFilter verifyContentTextMatch(String expectedTxt) {
		String actualTxt = WebUI.getText(subFilterTxt)
		WebUI.verifyMatch(actualTxt, expectedTxt, false)
		return this
	}
	
	public AdvancedFilter verifySubFilterVisible(String name) {
		WebUI.verifyElementVisible(subFilter(name))
		return this
	}
}