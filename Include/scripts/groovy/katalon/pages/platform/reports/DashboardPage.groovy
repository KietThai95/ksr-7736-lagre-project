package katalon.pages.platform.reports

import org.openqa.selenium.WebElement

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.fw.lib.BasePage

public class DashboardPage extends BasePage<DashboardPage> {

	def metricsList = [
		'failure-rate',
		'test-run-duration',
		'test-run-trend',
		'test-run-report',
	]

	def filterList = [
		'failure-rate',
		'test-run-duration',
		'test-run-trend',
		'test-run-report',
	]

	List<String> widgetList = []

	def sourceObject = { String metricName -> return xpath("//*[text()='${metricName}']//ancestor::div[@draggable='true']")}
	def columnDestinationObject = { String indexColumn -> return xpath("(//*[contains(@class, 'empty-droptarget')])[${indexColumn}]")}
	def rowDestinationObject = { String indexRow -> return xpath("(//*[contains(@class, 'empty-droptarget--vertical')])[${indexRow}]")}
	def deleteMetrics = { String metricName -> return  xpath("//*[@data-test-chart-name= '${metricName}']//following-sibling::div//*[@aria-label='Delete widget']")}
	def metricsAtDashboard = {String metricName -> return xpath("//*[@data-test-chart-name= '${metricName}']")}
	def dashboardWidget = {String title -> return "//div[@class='header-title']//*[text()='${title}']"}
	def editorListWidget = {String title -> return "//div[div/span[text()='Report Library']]//div[text()='${title}']"}
	def widgetCardOnEditorList = xpath("//div[contains(@class,'dashboard-content')]/div[not(@class='grid-container')]//div[not(descendant::*)]");
	def widgetCardOnEditorListByOrder = {int index -> return xpath("(//div[contains(@class,'dashboard-content')]/div[not(@class='grid-container')]//div[contains(@class,'dragdroppable')])[${index}]/div")};
	def dashboardTab = {String title -> return xpath("//a[@role='tab' and text()='${title}']")}
	def releaseQualityContextSection = xpath("//div[@role='alert']")
	def releaseQualityContextSectionProperty = {String label -> return xpath("//div[@role='alert']//div[text()='${label}']/following-sibling::div")}
	def optionBtn = id("dashboard-menu-option-button")
	def dashboardMenu = xpath("//div[@id='dashboard-menu']//ul[@role='menu']")
	def subHeaderTxt = xpath("//div[@data-test='filter-bar']/p")
	def menuItem = { String item ->
		//I need to cheat here as text from dashboard menu has ' symbol
		def escapedItem = item.replace("'", "',\"'\",'")
		return xpath("//ul[@role='menu']/li[@role='menuitem' and descendant::div[text()=concat('${escapedItem}','')]]")
	}
	def expandBtn = { String name -> xpath("//*[contains(@class,'chart-slice')][.//*[contains(text(),'$name')]]//*[@aria-label='Expand']") }

	public DashboardPage removeMetrics() {
		for (String metricName : metricsList) {
			WebUI.click(deleteMetrics(metricName))
		}
		return this
	}

	public DashboardPage addMetricsToColumn(String indexColumn, String metricName) {
		WebUI.dragAndDropToObject(sourceObject(metricName), columnDestinationObject(indexColumn))
		return this
	}

	public DashboardPage addMetricsToRow(String indexRow, String metricName) {
		WebUI.dragAndDropToObject(sourceObject(metricName), rowDestinationObject(indexRow))
		return this
	}

	public DashboardPage clickSaveBtn() {
		WebUI.click(xpath("//button[@aria-label='Save']"))
		return this
	}

	/* The verification */
	public DashboardPage verifyMetricsListDefault() {
		return this
	}

	public DashboardPage verifyMetricInDashboard() {
		for (String metricName : metricsList) {
			WebUI.verifyElementPresent(metricsAtDashboard(metricName), 10)
		}
		return this
	}

	public DashboardPage verifyBtnClickable(String FilterName) {
		WebUI.verifyElementClickable(text(FilterName))
		return this
	}

	public DashboardPage verifyBtnNotClickable(String FilterName) {
		WebUI.verifyElementNotClickable(text(FilterName))
		return this
	}

	public DashboardPage clickOptionBtn() {
		WebUI.click(optionBtn)
		WebUI.waitForElementVisible(dashboardMenu, GlobalVariable.smallSleepTime)
		return this
	}

	public DashboardPage verifyOptionBtnClickable() {
		WebUI.verifyElementClickable(optionBtn)
		return this
	}

	public DashboardPage verifyOptionBtnNotPresent() {
		WebUI.verifyElementNotPresent(optionBtn, GlobalVariable.smallSleepTime)
		return this
	}

	public DashboardPage verifyMenuItemVisable(String itemName) {
		WebUI.verifyElementVisible(menuItem(itemName))
		return this
	}

	public DashboardPage clickDashboardOptionMenuItem(String itemName) {
		WebUI.click(menuItem(itemName))
		return this
	}

	public DashboardPage verifyDashboardWidgetVisible(String title) {
		WebUI.verifyElementVisible(xpath(dashboardWidget(title)))
		return this
	}

	public DashboardPage verifyWidgetIsVisibleOnEditorList(String title) {
		assert widgetList.contains(title)
		return this
	}

	public DashboardPage verifyWidgetIsNotVisibleOnEditorList(String title) {
		assert !widgetList.contains(title)
		return this
	}

	public DashboardPage getEditorWitgetList() {
		List<String> currentList = []
		List<String> previousList = []
		int count = 0;
		int listSize = 0;

		WebUI.waitForElementVisible(widgetCardOnEditorListByOrder(1), GlobalVariable.smallSleepTime)
		List<WebElement> list = WebUI.findWebElements(widgetCardOnEditorList, GlobalVariable.smallSleepTime)
		listSize = list.size() - 1

		//Katalon Studio is using Groovy < 2.6 so don't have Do-While
		list.each { WebElement el ->
			String text = el.getText()
			currentList.add(el.getText())
		}
		widgetList.addAll(currentList)

		while(!currentList.equals(previousList) && (count < 5)) {
			previousList.clear()
			previousList.addAll(currentList)
			currentList.clear()

			scrollFromElement(widgetCardOnEditorListByOrder(1), widgetCardOnEditorListByOrder(listSize))
			/**
			 * As this item apply Infinite Scroll so adding 200ms waiting if there is anything load make change on web
			 * This method still works well if removing this delay but sometime this loop will re-scroll when there is 1 new item lately load and make change of list
			 */
			WebUI.delay(0.2)

			list = WebUI.findWebElements(widgetCardOnEditorList, GlobalVariable.smallSleepTime)
			list.each { WebElement el ->
				currentList.add(el.getText())
			}
			widgetList.addAll(currentList)
			count++
		}
		widgetList.unique()
		return this
	}


	public DashboardPage verifyTabIsSelected(String title) {
		WebUI.verifyElementAttributeValue(dashboardTab(title), "aria-selected", "true", GlobalVariable.smallSleepTime)
		return this
	}

	public DashboardPage verifyTabIsNotSelected(String title) {
		WebUI.verifyElementAttributeValue(dashboardTab(title), "aria-selected", "false", GlobalVariable.smallSleepTime)
		return this
	}

	public DashboardPage clickOnTab(String title) {
		WebUI.click(dashboardTab(title))
		return this
	}

	public DashboardPage verifyReleaseQualityContextSectionProperty(String label, String value) {
		WebUI.verifyElementText(releaseQualityContextSectionProperty(label), value)
		return this
	}

	public DashboardPage clickExpandBtn(String chartName) {
		WebUI.click(expandBtn(chartName))
		return this
	}

	public DashboardPage verifySubHeaderText(String text) {
		WebUI.verifyElementText(subHeaderTxt, text)
		return this
	}
}
