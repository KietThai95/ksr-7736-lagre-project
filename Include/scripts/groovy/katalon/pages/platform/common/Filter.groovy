package katalon.pages.platform.common

import java.time.LocalDate
import java.time.temporal.ChronoUnit

import org.apache.commons.lang3.RandomStringUtils

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class Filter extends BasePage<Filter>{
	
	def today = LocalDate.now()
	def sevenDaysAgo = today.minus(6, ChronoUnit.DAYS).format("yyyy-MM-dd")
	String defaultTimeFilter = "Daily - ${sevenDaysAgo} to ${today}"
	
	def singleFilter =  {String filterName -> return xpath("//div[@role='combobox' and descendant-or-self::*[text()='${filterName}']]")}
	def multiselectFilter =  {String filterName -> return xpath("//button[contains(@class,'KuiButton-neutral') and descendant-or-self::*[text()='${filterName}']]")}
	def filterOption = {String option -> return xpath("//ul[@role='listbox']//li[p[text()='${option}']]")}

	// --- The action ---
	public Filter clickFilter(String filterName) {
		WebUI.click(singleFilter(filterName))
		return this
	}
	
	public Filter clickMultipleChooseFilter(String filterName) {
		WebUI.click(multiselectFilter(filterName))
		return this
	}

	public Filter selectOptionFilter(String filterName, String label, String filterValue) {
		WebUI.click(xpath("//*[@id='${filterName}']//*[@label = '${label}']"))
		WebUI.click(text(filterValue))
		return this
	}

	public Filter verifyListAdvancedFilter(String filterName) {
		WebUI.verifyElementVisible(text(filterName))
		return this
	}
	
	public Filter verifyFilterIsVisible(String filterName) {
		WebUI.verifyElementVisible(singleFilter(filterName))
		return this
	}
	
	public Filter verifyFilterValue(String filterName, String expectedValue) {
		String filterValue = WebUI.getText(singleFilter(filterName));
		assert filterValue.contains(expectedValue)
		return this
	}
	
	public Filter verifyMultipleChooseFilterValue(String filterName, String expectedValue = null) {
		String filterValue = WebUI.getText(multiselectFilter(filterName));
		if(expectedValue) {
			assert filterValue.contains(expectedValue)
		} else {
			assert filterValue.equals(filterName)
		}
		
		return this
	}
	
	public Filter selectFilterOptions(String... options) {
		for(String option : options) {
			click(filterOption(option))
		}
		return this
	}
}