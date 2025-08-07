package katalon.pages.platform.tests

import java.text.Collator

import org.openqa.selenium.Keys
import org.openqa.selenium.WebElement

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.fw.lib.BasePage

public class TestSuiteDetailPage extends BasePage<TestSuiteDetailPage>{
	def testSuiteName = { name -> xpath("//*[@id='test-management']//*[text()='$name']") }
	def testCaseName = { name -> xpath("//*[@role='row'][.//*[contains(@class,'file')]]//*[text()='$name']") }
	def totalNumberOfTestCase = { number -> xpath("//*[text()='Test Cases']//following-sibling::*//*[text()='$number']") }
	def lastUpdated = { name -> xpath("//*[text()='Last updated']//following-sibling::*//*[text()='$name']") }
	def tcRowObjStr = { name, path -> return "//*[@role='row'][.//div[contains(@aria-label,'$name')]]$path" }
	def addTestCaseBtn = { name -> xpath(tcRowObjStr(name, "//*[@data-field='add']//button")) }
	def addTestCaseBtnIcon = { name -> xpath(tcRowObjStr(name, "//*[@data-field='add']")) }
	def removeTestCaseBtn = { name -> xpath(tcRowObjStr(name, "//button[.//*[contains(@class,'minus')]]")) }
	def folderName = { name -> xpath("//*[@role='row'][.//*[contains(@class,'folder')]]//*[text()='$name']") }
	def repoItem = { name -> xpath("//*[contains(@id,'menu')]//*[@role='listbox']//*[text()='$name']") }
	def warningMessage = { message -> xpath("//*[@role='alert']//*[text()='$message']") }
	def typeItem = { name -> xpath("//*[@role='menuitem']//*[text()='$name']") }
	def testSuiteType = { type -> css("[id='test-management'] [aria-label='$type']") }
	def durationTime = { time -> xpath("//*[text()='Duration']//following-sibling::*[text()='$time']") }
	def lastExecutionTime = { time -> xpath("//*[text()='Last execution']//following-sibling::*[text()='$time']") }
	def columnHeader = { name -> xpath("//*[@role='columnheader']//*[text()='Name']") }
	def filterSelect = { name -> xpath("//*[./*[@role='combobox']//*[text()='$name']]") }
	def filterOption = { name -> xpath("//*[@id='menu-']//*[@role='option' and text()='$name'] | //*[@id='menu-']//*[@role='option']//*[text()='$name']") }
	def runHistoryContent = { message -> xpath("//*[@role='tabpanel' and contains(@id,'RUN_HISTORY')]//*[contains(text(),'$message')]") }
	def changeHistoryContent = { message -> xpath("//*[@role='tabpanel' and contains(@id,'CHANGE_HISTORY')]//*[contains(text(),'$message')]") }
	def tooltipMessage = { message -> xpath("//*[@role='tooltip']//*[text()='$message']") }
	def errorMessage = { message -> xpath("//*[@role='alert' and contains(@class,'Error')]//*[text()='$message']") }
	def testCaseAuthor = { name -> xpath("//*[@data-field='author']//div[@aria-label='$name' and not(contains(@class,'Title'))]") }
	TestObject testCaseListTab = xpath("//*[@role='tablist']//*[text()='Test Case List']")
	TestObject runHistoryTab = btn("Run history")
	TestObject changeHistoryTab = btn("Change History")
	TestObject testCaseInListTab = css("a[href*='test-cases']")
	TestObject noDataMessage = text("There is no data to display")
	TestObject repoSelect = xpath(".//*[@role='combobox'][.//*[contains(@data-icon,'folder') or @data-icon='cloud']]")
	TestObject searchInput = css("[id='tm-search']")
	TestObject duplicateBtn = css("[aria-label='Duplicate'] button")
	TestObject deleteBtn = css("[aria-label='Delete'] button")
	TestObject manualTestCase = xpath("//*[@data-field='testType']//*[text()='MANUAL']")
	TestObject automatedTestCase = xpath("//*[@data-field='testType']//*[text()='AUTOMATED']")
	TestObject clearFiltersButton = btn("Clear filters")
	TestObject testCaseStatus = xpath("//*[@data-field='testCaseStatus' and @role!='columnheader']//*[@aria-label]")

	public TestSuiteDetailPage clickTestCaseListTab() {
		WebUI.click(testCaseListTab)
		return this
	}

	public TestSuiteDetailPage clickAddTestCaseTab() {
		WebUI.click(addTestCaseTab)
		return this
	}

	public TestSuiteDetailPage clickRunHistoryTab() {
		WebUI.click(runHistoryTab)
		return this
	}

	public TestSuiteDetailPage clickChangeHistoryTab() {
		WebUI.click(changeHistoryTab)
		return this
	}

	public TestSuiteDetailPage clickFolder(String name) {
		String[] path = name.split("/")

		for (folder in path) {
			if(folder == "")
				continue
			search(folder)
			WebUI.click(folderName(folder))
		}
		return this
	}

	public TestSuiteDetailPage clickColumnHeader(String columnName) {
		WebUI.click(columnHeader(columnName))
		return this
	}

	public TestSuiteDetailPage selectRepository(String name) {
		WebUI.click(repoItem(name))
		return this
	}

	public TestSuiteDetailPage selectType(String name) {
		WebUI.click(testSuiteType(name))
		WebUI.click(typeItem(name))
		return this
	}

	public TestSuiteDetailPage search(String name) {
		WebUI.setText(searchInput, name)
		WebUI.sendKeys(searchInput, Keys.chord(Keys.ENTER))
		return this
	}

	public TestSuiteDetailPage clickAddTestCaseButton(String name) {
		WebUI.click(addTestCaseBtn(name))
		return this
	}

	public TestSuiteDetailPage hoverAddTestCaseButton(String name) {
		WebUI.mouseOver(addTestCaseBtnIcon(name))
		return this
	}

	public TestSuiteDetailPage clickRemoveTestCaseButton(String name) {
		WebUI.click(removeTestCaseBtn(name))
		return this
	}

	public TestSuiteDetailPage clickFilter(String name) {
		WebUI.click(filterSelect(name))
		return this
	}

	public TestSuiteDetailPage selectFilterOption(String name) {
		WebUI.click(filterOption(name))
		return this
	}

	public TestSuiteDetailPage clickClearFilterButton() {
		WebUI.click(clearFiltersButton)
		return this
	}

	public TestSuiteDetailPage verifyAddOtherTypeTestCaseMsg(String name, String errorMsg) {
		WebUI.mouseOver(addTestCaseBtnIcon(name))
		WebUI.verifyTextPresent(errorMsg, false)
		return this
	}
	
	public TestSuiteDetailPage verifyTestSuiteName(String name) {
		WebUI.verifyElementVisible(testSuiteName(name))
		return this
	}

	public TestSuiteDetailPage verifyTotalNumberOfTestCase(int number) {
		WebUI.verifyElementVisible(totalNumberOfTestCase(number == 0 ? "-" : number))
		return this
	}

	public TestSuiteDetailPage verifyTestCaseDisplayed(String name) {
		WebUI.verifyElementVisible(testCaseName(name))
		return this
	}

	public TestSuiteDetailPage verifyTestCaseNotDisplayed(String name) {
		WebUI.verifyElementNotPresent(testCaseName(name), GlobalVariable.sleepSomeTime)
		return this
	}

	public TestSuiteDetailPage verifyTestCaseListTabFocus() {
		WebUI.verifyMatch(WebUI.getAttribute(testCaseListTab, "aria-selected"), "true", false)
		return this
	}

	public TestSuiteDetailPage verifyMessageNoDataToDisplay() {
		WebUI.verifyElementVisible(noDataMessage)
		return this
	}

	public TestSuiteDetailPage verifyWarningMessage(String message) {
		if(WebUI.waitForElementVisible(warningMessage(message), GlobalVariable.sleepSomeTime))
			WebUI.verifyElementVisible(warningMessage(message))
		return this
	}

	public TestSuiteDetailPage verifyTestSuiteDetailVisible(String tsName, String tsType, String userName, int numberOfTestCase, String duration, String lastExecution) {
		WebUI.verifyElementVisible(testSuiteName(tsName))
		WebUI.verifyElementVisible(testSuiteType(tsType))
		WebUI.verifyElementVisible(lastUpdated(userName))
		WebUI.verifyElementVisible(totalNumberOfTestCase(numberOfTestCase == 0 ? "-" : numberOfTestCase))
		WebUI.verifyElementVisible(durationTime(duration))
		WebUI.verifyElementVisible(lastExecutionTime(lastExecution))
		return this
	}

	public TestSuiteDetailPage verifyDuplicateButtonClickable() {
		WebUI.verifyElementClickable(duplicateBtn)
		return this
	}

	public TestSuiteDetailPage verifyDeleteButtonClickable() {
		WebUI.verifyElementClickable(deleteBtn)
		return this
	}

	public TestSuiteDetailPage verifyTabClickable() {
		WebUI.verifyElementClickable(testCaseListTab)
		WebUI.verifyElementClickable(runHistoryTab)
		WebUI.verifyElementClickable(changeHistoryTab)
		return this
	}

	public TestSuiteDetailPage verifyTestCaseListTableVisible() {
		WebUI.verifyElementVisible(columnHeader("Name"))
		WebUI.verifyElementVisible(columnHeader("Avg. Duration"))
		WebUI.verifyElementVisible(columnHeader("Flakiness (%)"))
		return this
	}

	public TestSuiteDetailPage verifySearchAndFilterVisible() {
		WebUI.verifyElementVisible(filterSelect("Type"))
		WebUI.verifyElementVisible(filterSelect("Status"))
		WebUI.verifyElementVisible(filterSelect("Author"))
		WebUI.verifyElementVisible(searchInput)
		return this
	}

	public TestSuiteDetailPage verifyRunHistoryContentVisible() {
		WebUI.verifyElementVisible(runHistoryContent("Coming soon"))
		WebUI.verifyElementVisible(runHistoryContent("This section offers a comprehensive overview of the timeline for your past test runs."))
		return this
	}

	public TestSuiteDetailPage verifyChangeHistoryContentVisible() {
		WebUI.verifyElementVisible(changeHistoryContent("Coming soon"))
		WebUI.verifyElementVisible(changeHistoryContent("This section let you see the changes made to your test suite for visibility over time."))
		return this
	}

	public TestSuiteDetailPage verifyTooltipMessage(String message) {
		WebUI.verifyElementVisible(tooltipMessage(message))
		return this
	}

	public TestSuiteDetailPage verifyErrorMessage(String message) {
		WebUI.verifyElementVisible(errorMessage(message))
		return this
	}

	public TestSuiteDetailPage verifyAutomatedTestCaseNotVisible() {
		WebUI.verifyElementNotPresent(automatedTestCase, GlobalVariable.sleepSomeTime)
		return this
	}

	public TestSuiteDetailPage verifyAutomatedTestCaseVisible() {
		WebUI.verifyElementVisible(automatedTestCase)
		return this
	}

	public TestSuiteDetailPage verifyManualTestCaseNotVisible() {
		WebUI.verifyElementNotPresent(manualTestCase, GlobalVariable.sleepSomeTime)
		return this
	}

	public TestSuiteDetailPage verifyManualTestCaseVisible() {
		WebUI.verifyElementVisible(manualTestCase)
		return this
	}

	public TestSuiteDetailPage verifyClearFilterBtnClickable() {
		WebUI.verifyElementClickable(clearFiltersButton)
		return this
	}

	public TestSuiteDetailPage verifyTestCaseAuthorVisible(String authorName) {
		WebUI.verifyElementVisible(testCaseAuthor(authorName))
		return this
	}

	public TestSuiteDetailPage verifyTestCaseAuthorNotVisible(String authorName) {
		WebUI.verifyElementNotPresent(testCaseAuthor(authorName), GlobalVariable.sleepSomeTime)
		return this
	}

	public TestSuiteDetailPage verifyAllTestCaseStatuses(String statusName) {
		List<String> eleTexts = getTextElements(testCaseStatus)
		for (text in eleTexts) {
			if(text.compareTo(statusName) != 0)
				WebUI.verifyMatch(text, statusName, false)
		}
		KeywordUtil.markPassed("All test case statuses are $statusName")
		return this
	}

	public TestSuiteDetailPage verifyListOfStringAscending(List<String> lstOfString) {
		List<String> ascLst = lstOfString.collect{ it -> it.replaceAll("[(),.\\-_]", "") }
		ascLst.sort(Collator.getInstance(Locale.US))
		WebUI.verifyEqual(lstOfString, ascLst)
		return this
	}

	public TestSuiteDetailPage verifyListOfStringDescending(List<String> lstOfString) {
		List<String> descLst = lstOfString.collect{ it -> it.replaceAll("[(),.\\-_]", "") }
		descLst.reverse()
		WebUI.verifyEqual(lstOfString, descLst)
		return this
	}

	private List<String> getListOfTestCaseName() {
		List<WebElement> elements = WebUI.findWebElements(xpath("//*[@role='row'][.//*[contains(@class,'file')]]//*[text()=' ']"), GlobalVariable.sleepSomeTime)
		List<String> result = elements.collect{ it -> it.getAttribute("aria-label").replaceAll("[(),.\\-_]", "").toLowerCase() }
		return result
	}

	private List<String> getListOfAvgDuration() {
		List<WebElement> elements = WebUI.findWebElements(xpath("//*[@data-field='averageDuration' and @role!='columnheader']"), GlobalVariable.sleepSomeTime)
		List<String> result = elements.collect{ it -> it.getText().replaceAll("[(),.\\-_]", "").toLowerCase() }
		return result
	}

	public TestSuiteDetailPage verifyFolderVisible(String name) {
		WebUI.verifyElementVisible(folderName(name))
		return this
	}
}