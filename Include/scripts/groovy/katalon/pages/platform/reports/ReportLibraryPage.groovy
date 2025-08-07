package katalon.pages.platform.reports

import org.openqa.selenium.Keys

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class ReportLibraryPage extends BasePage<ReportLibraryPage> {
	
	def searchTxt = xpath("//div[*[@data-testid='SearchIcon']]")
	def gridViewBtn = xpath("//button[*[@data-icon='grid']]")
	def listViewBtn = xpath("//button[*[@data-icon='list']]")
	
	private String card = "//*[contains(@class,'MuiCard-root')]"
	private int focusCardIndex = 1
	 
	def cardRoot               = { index -> xpath("(${card})[${index}]") }
	def imageInCard            = { index -> xpath("(${card})[${index}]//*[name()='svg']") }
	def cardCategoryChip       = { index -> xpath("(${card})[${index}]//div[contains(@class,'MuiChip-root')]") }
	def cardTitleTxt           = { index -> xpath("(${card})[${index}]//div[3]") }
	def cardDescriptionTxt     = { index -> xpath("(${card})[${index}]//div[4]") }

	def widgetCard = { String title -> xpath("//*[text()='${title}'][not(ancestor::div[@hidden])]")}
	
	int getCardCount() {
		WebUI.findWebElements(xpath(card), 30).size()
	}
	 
	ReportLibraryPage verifyCardCount(int expected) {
		WebUI.verifyEqual(getCardCount(), expected)
		return this
	}

	ReportLibraryPage targetCard(int index) {
		this.focusCardIndex = index
		return this
	}
	 
	ReportLibraryPage verifyCardImageDisplayed(int index = focusCardIndex) {
		WebUI.verifyElementVisible(imageInCard(index))
		return this 
	}
	 
	ReportLibraryPage verifyCardCategory(String expected, int index = focusCardIndex) {
		TestObject cardCategory = cardCategoryChip(index)
		WebUI.verifyElementText(cardCategory, expected)
		return this
	}
	
	ReportLibraryPage verifyCardTitle(String expected, int index = focusCardIndex) {	
		TestObject cardTitle = cardTitleTxt(index)
		WebUI.verifyElementText(cardTitle, expected)
		return this
	}
	 
	ReportLibraryPage verifyCardDescription(String expected, int index = focusCardIndex) {
		TestObject cardDescription = cardDescriptionTxt(index)
		WebUI.verifyElementText(cardDescription, expected)
		return this
	}

	ReportLibraryPage clickCard(int index) {
		WebUI.click(cardRoot(index))
		return this
	}
	 
	ReportLibraryPage clickFocusedCard() {
		WebUI.click(cardRoot(focusCardIndex))
		return this
	}
	 
	public ReportLibraryPage clickDashboardTab() {
		WebUI.click(xpath("//*[@role = 'tab' and text() = 'Dashboard']"))
		return this
	}
	
	public ReportLibraryPage verifyGridViewEnabled() {
		String classValue = WebUI.getAttribute(gridViewBtn, "class")
		assert classValue.contains("MuiButton-containedBlue500")
		return this
	}
	
	public ReportLibraryPage clickListViewButton() {
		WebUI.click(listViewBtn)
		return this
	}
	
	public ReportLibraryPage verifyListViewEnabled() {
		String classValue = WebUI.getAttribute(listViewBtn, "class")
		assert classValue.contains("MuiButton-containedBlue500")
		return this
	}

	public ReportLibraryPage clickMetricTab() {
		WebUI.click(xpath("//*[@role = 'tab' and text() = 'Metric']"))
		return this
	}

	public ReportLibraryPage clickMetric(String metricName) {
		WebUI.click(widgetCard(metricName))
		return this
	}

	public ReportLibraryPage verifySearchIsDisplayed() {
		WebUI.verifyElementVisible(searchTxt)
		return this
	}

	public ReportLibraryPage verifyFilterIsDisplayed() {
		// The XPath may be updated when the fine-tuning of the UI is completed
		WebUI.verifyElementVisible(xpath("//*[@aria-haspopup='listbox']"))
		return this
	}

	public ReportLibraryPage verifyMetricTableIsDisplayed() {
		for (String col : tableHeaderList) {
			WebUI.verifyElementVisible(columnHeaderList(col))
			return this
		}
	}

	public ReportLibraryPage verifyDashboardTableIsDisplayed() {
		WebUI.verifyElementVisible(xpath("//*[@role='tabpanel' and contains(@id, 'Dashboard')]"))
		return this
	}
	
	protected ReportLibraryPage switchEmbeddedSupersetIFrame() {
		WebUI.switchToFrame(xpath("//iframe[@title='Embedded Dashboard']"), 30)
		return this
	}
	
	public ReportLibraryPage inputSearch(String searchString) {
		for (String input : searchString.split("")) {
			WebUI.sendKeys(searchMetricField, input)
		}
		return this
	}
	
	public ReportLibraryPage clearSearch() {
		WebUI.sendKeys(searchMetricField, Keys.chord(Keys.COMMAND, Keys.CONTROL, "a"))
		WebUI.sendKeys(searchMetricField, Keys.chord(Keys.DELETE))
		return this
	}
}
