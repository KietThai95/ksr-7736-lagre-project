package katalon.pages.platform.tests

import java.text.Collator

import org.openqa.selenium.Keys
import org.openqa.selenium.WebElement

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.fw.lib.BasePage

public class CreateTestSuitePopUp extends BasePage<CreateTestSuitePopUp>{
	def folderName = { name -> xpath("//*[@id='testSuiteForm']//*[@role='row'][.//*[contains(@class,'folder')]]//*[text()='$name']") }
	def testCaseName = { name -> xpath("//*[@id='testSuiteForm']//*[@role='row'][.//*[contains(@class,'file')]]//*[text()='$name']") }
	def tcRowObjStr = { name, path -> return "//*[@role='row'][.//div[contains(@aria-label,'$name')]]$path" }
	//*[@id="testSuiteForm"]//*[@aria-label="Verify Resources Page Rename"]/ancestor::div[@role='row']//button
	def addTestCaseBtn = { name -> xpath(tcRowObjStr(name, "//*[@data-field='add']//button")) }
	def addTestCaseBtnIcon = { name -> xpath(tcRowObjStr(name, "//*[@data-field='add']")) }
	def removeTestCaseBtn = { name -> xpath(tcRowObjStr(name, "//button[.//*[contains(@class,'minus')]]")) }
	def repoItem = { name -> xpath("//*[contains(@id,'menu')]//*[@role='listbox']//*[text()='$name']") }
	def totalNumberOfTestCase = { number -> xpath("//*[@id='testSuiteForm']//*[text()='Test Cases']//following-sibling::*//*[text()='$number']") }
	def tableColumn = { name -> xpath("//*[@id='testSuiteForm']//*[@role='row']//*[text()='$name']") }
	def typeItem = { name -> xpath("//*[@role='menu']//*[text()='$name']") }
	def tooltipMessage = { message -> xpath("//*[@role='tooltip']//*[text()='$message']") }
	def errorMessage = { message -> xpath("//*[@role='alert' and contains(@class,'Error')]//*[text()='$message']") }
	def warningMessage = { message -> xpath("//*[@role='alert' and contains(@class,'Warning')]//*[text()='$message']") }
	def filterSelect = { name -> xpath("//*[contains(@id,'ADD_TEST_CASE')]//*[@role='combobox']//*[text()='$name']") }
	def filterOption = { name -> xpath("//*[@id='menu-']//*[@role='option' and text()='$name'] | //*[@id='menu-']//*[@role='option']//*[text()='$name']") }
	def testCaseAuthor = { name -> xpath("//*[contains(@id,'ADD_TEST_CASE')]//*[@data-field='author']//div[@aria-label='$name' and not(contains(@class,'Title'))]") }
	TestObject nameInput = css("#testSuiteForm input[name='name']")
	TestObject searchInput = xpath("//*[@role='dialog']//*[@id='tm-search'] ")
	TestObject addTestCaseTab = xpath("//*[@role='tablist']//*[text()='Add Test Case']")
	TestObject testCaseListTab = xpath("//*[@role='tablist']//*[text()='Test Case List']")
	TestObject createBtn = xpath("//button[text()='Create' and @form='testSuiteForm']")
	TestObject cancelBtn = xpath("//*[@role='dialog']//button[text()='Cancel']")
	TestObject noDataMessage = xpath("//*[@role='dialog']//*[text()='There is no data to display']")
	TestObject title = text('Create Test Suite')
	TestObject authorAvatar = xpath("//*[@role='dialog']//*[./*[text()='Author']]//*[contains(@class,'Avatar')]")
	TestObject testSuiteAuthor = xpath("//*[@role='dialog']//*[contains(@class,'Avatar')]//following-sibling::*//*[text()]")
	TestObject testSuiteType = xpath("//*[@role='dialog']//*[./*[@data-icon='chevron-down']]")
	TestObject manualTestCase = xpath("//*[contains(@id,'ADD_TEST_CASE')]//*[@data-field='testType']//*[text()='MANUAL']")
	TestObject automatedTestCase = xpath("//*[contains(@id,'ADD_TEST_CASE')]//*[@data-field='testType']//*[text()='AUTOMATED']")
	TestObject clearFiltersButton = xpath("//*[contains(@id,'ADD_TEST_CASE')]//button[text()='Clear filters']")
	TestObject testCaseStatus = xpath("//*[contains(@id,'ADD_TEST_CASE')]//*[@data-field='testCaseStatus' and @role!='columnheader']//*[@aria-label]")
	TestObject xBtn = xpath("//*[text()='Create Test Suite']//*[@data-icon='xmark']")

	public CreateTestSuitePopUp inputName(String name) {
		WebUI.setText(nameInput, name)
		return this
	}

	public CreateTestSuitePopUp selectRepository(String name) {
		WebUI.click(repoSelect)
		WebUI.click(repoItem(name))
		return this
	}

	public CreateTestSuitePopUp selectType(String name) {
		WebUI.click(testSuiteType)
		WebUI.click(typeItem(name))
		return this
	}

	public CreateTestSuitePopUp clickFolder(String name) {
		def path = name.split("/")
		for (folder in path) {
			if(folder.compareTo("") == 0)
				continue
			search(folder)
			WebUI.click(folderName(folder))
		}
		return this
	}

	public CreateTestSuitePopUp clickAddTestCaseButton(String name) {
		WebUI.waitForElementVisible(addTestCaseBtn(name), GlobalVariable.sleepSomeTime)
		WebUI.click(addTestCaseBtn(name))
		return this
	}

	public CreateTestSuitePopUp hoverAddTestCaseButton(String name) {
		WebUI.mouseOver(addTestCaseBtnIcon(name))
		return this
	}

	public CreateTestSuitePopUp clickRemoveTestCaseButton(String name) {
		WebUI.click(removeTestCaseBtn(name))
		return this
	}

	public CreateTestSuitePopUp clickTestCaseListTab() {
		WebUI.click(testCaseListTab)
		return this
	}

	public CreateTestSuitePopUp clickAddTestCaseTab() {
		WebUI.click(addTestCaseTab)
		return this
	}

	public CreateTestSuitePopUp clickCreateButton() {
		WebUI.click(createBtn)
		return this
	}

	public CreateTestSuitePopUp clickCancelButton() {
		WebUI.click(cancelBtn)
		return this
	}

	public CreateTestSuitePopUp clickColumnHeader(String columnName) {
		WebUI.click(tableColumn(columnName))
		return this
	}

	public CreateTestSuitePopUp clickFilter(String name) {
		WebUI.click(filterSelect(name))
		return this
	}

	public CreateTestSuitePopUp selectFilterOption(String name) {
		WebUI.click(filterOption(name))
		return this
	}

	public CreateTestSuitePopUp clickClearFilterButton() {
		WebUI.click(clearFiltersButton)
		return this
	}

	public CreateTestSuitePopUp search(String name) {
		WebUI.clearText(searchInput)
		WebUI.sendKeys(searchInput, Keys.chord(name, Keys.ENTER))
		return this
	}

	public CreateTestSuitePopUp verifyTestCaseDisplayed(String name) {
		WebUI.verifyElementVisible(testCaseName(name))
		return this
	}

	public CreateTestSuitePopUp verifyTestCaseNotDisplayed(String name) {
		WebUI.verifyElementNotPresent(testCaseName(name), GlobalVariable.sleepSomeTime)
		return this
	}

	public CreateTestSuitePopUp verifyTotalNumberOfTestCase(int number) {
		WebUI.verifyElementVisible(totalNumberOfTestCase(number))
		return this
	}

	public CreateTestSuitePopUp verifyMessageNoDataToDisplay() {
		WebUI.verifyElementVisible(noDataMessage)
		return this
	}

	public CreateTestSuitePopUp verifyAddTestCaseTabFocus() {
		WebUI.verifyMatch(WebUI.getAttribute(addTestCaseTab, "aria-selected"), "true", false)
		return this
	}

	public CreateTestSuitePopUp verifyTestCaseListTabFocus() {
		WebUI.verifyMatch(WebUI.getAttribute(testCaseListTab, "aria-selected"), "true", false)
		return this
	}

	public CreateTestSuitePopUp verifyPopUpDisplayed() {
		WebUI.verifyElementVisible(title)
		WebUI.verifyElementVisible(authorAvatar)
		WebUI.verifyElementVisible(testSuiteAuthor)
		WebUI.verifyElementVisible(testSuiteType)
		WebUI.verifyElementVisible(totalNumberOfTestCase(0))
		return this
	}

	public CreateTestSuitePopUp verifyAddTestCaseTabDisplayed() {
		WebUI.verifyElementVisible(searchInput)
		WebUI.verifyElementVisible(tableColumn("Name"))
		WebUI.verifyElementVisible(tableColumn("Type"))
		WebUI.verifyElementVisible(tableColumn("Status"))
		WebUI.verifyElementVisible(tableColumn("Avg. Duration"))
		WebUI.verifyElementVisible(tableColumn("Author"))
		return this
	}

	public CreateTestSuitePopUp verifyTestCaseListTabDisplayed() {
		WebUI.verifyElementVisible(tableColumn("Name"))
		WebUI.verifyElementVisible(tableColumn("Avg. Duration"))
		WebUI.verifyElementVisible(tableColumn("Flakiness (%)"))
		return this
	}

	public CreateTestSuitePopUp verifyCreateButtonClickable() {
		WebUI.verifyElementClickable(createBtn)
		return this
	}

	public CreateTestSuitePopUp verifyCreateButtonNotClickable() {
		WebUI.verifyElementNotClickable(createBtn)
		return this
	}

	public CreateTestSuitePopUp verifyCancelButtonClickable() {
		WebUI.verifyElementClickable(cancelBtn)
		return this
	}

	public CreateTestSuitePopUp verifyXBtnClickable() {
		WebUI.verifyElementClickable(xBtn)
		return this
	}

	public CreateTestSuitePopUp verifyTooltipMessage(String message) {
		WebUI.verifyElementVisible(tooltipMessage(message))
		return this
	}

	public CreateTestSuitePopUp verifyErrorMessage(String message) {
		WebUI.verifyElementVisible(errorMessage(message))
		return this
	}

	public CreateTestSuitePopUp verifyWarningMessage(String message) {
		WebUI.verifyElementVisible(warningMessage(message))
		return this
	}

	public CreateTestSuitePopUp verifyAutomatedTestCaseNotVisible() {
		WebUI.verifyElementNotPresent(automatedTestCase, GlobalVariable.sleepSomeTime)
		return this
	}

	public CreateTestSuitePopUp verifyAutomatedTestCaseVisible() {
		WebUI.verifyElementVisible(automatedTestCase)
		return this
	}

	public CreateTestSuitePopUp verifyManualTestCaseNotVisible() {
		WebUI.verifyElementNotPresent(manualTestCase, GlobalVariable.sleepSomeTime)
		return this
	}

	public CreateTestSuitePopUp verifyManualTestCaseVisible() {
		WebUI.verifyElementVisible(manualTestCase)
		return this
	}

	public CreateTestSuitePopUp verifyClearFilterBtnClickable() {
		WebUI.verifyElementClickable(clearFiltersButton)
		return this
	}

	public CreateTestSuitePopUp verifyClearFilterBtnNotVisible() {
		WebUI.verifyElementNotPresent(clearFiltersButton, GlobalVariable.sleepSomeTime)
		return this
	}

	public CreateTestSuitePopUp verifyAllTestCaseStatuses(String statusName) {
		List<String> eleTexts = getTextElements(testCaseStatus)
		for (text in eleTexts) {
			if(text.compareTo(statusName) != 0)
				WebUI.verifyMatch(text, statusName, false)
		}
		KeywordUtil.markPassed("All test case statuses are $statusName")
		return this
	}

	public CreateTestSuitePopUp verifyTestCaseAuthorVisible(String authorName) {
		WebUI.verifyElementVisible(testCaseAuthor(authorName))
		return this
	}

	public CreateTestSuitePopUp verifyTestCaseAuthorNotVisible(String authorName) {
		WebUI.verifyElementNotPresent(testCaseAuthor(authorName), GlobalVariable.sleepSomeTime)
		return this
	}

	public CreateTestSuitePopUp verifyFolderVisible(String name) {
		WebUI.verifyElementVisible(folderName(name))
		return this
	}

	public CreateTestSuitePopUp verifyListOfStringAscending(List<String> lstOfString) {
		List<String> ascLst = lstOfString.collect{ it -> it.replaceAll("[(),.\\-_]", "") }
		ascLst.sort(Collator.getInstance(Locale.US))
		WebUI.verifyEqual(ascLst, lstOfString)
		return this
	}

	public CreateTestSuitePopUp verifyListOfStringDescending(List<String> lstOfString) {
		List<String> descLst = lstOfString.collect{ it -> it.replaceAll("[(),.\\-_]", "") }
		descLst.reverse()
		WebUI.verifyEqual(descLst, lstOfString)
		return this
	}

	private List<String> getListOfTestCaseName() {
		List<WebElement> elements = WebUI.findWebElements(xpath("//*[@id='testSuiteForm']//*[@role!='columnheader'][.//*[contains(@class,'file')]]//*[text()=' ']"), GlobalVariable.sleepSomeTime)
		List<String> result = elements.collect{ it -> it.getAttribute("aria-label").replaceAll("[(),.\\-_]", "").toLowerCase() }
		return result
	}

	private List<String> getListOfAvgDuration() {
		List<WebElement> elements = WebUI.findWebElements(xpath("//*[@data-field='averageDuration' and @role!='columnheader']"), GlobalVariable.sleepSomeTime)
		List<String> result = elements.collect{ it -> it.getText().replaceAll("[(),.\\-_]", "").toLowerCase() }
		return result
	}
}