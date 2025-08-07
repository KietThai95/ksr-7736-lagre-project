package katalon.pages.platform.tests
import java.text.Collator
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.stream.Collectors

import org.openqa.selenium.WebElement

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.fw.lib.BasePage

public class TestSuitesPage extends BasePage<TestSuitesPage>{
	def testFolderName = { name -> xpath("//*[@role='gridcell'][.//*[contains(@class,'fa-folder')]]//*[text()='$name']") }
	def repoInTreeView = { name -> xpath("//*[@role='tree']/*[@role='treeitem']/div[.='$name']") }
	def tsNameCondition = { name -> return "contains(@href,'test-suites') and contains(@aria-label,'$name')" }
	def subFolderInTreeView = { folderName, repoName -> xpath("//*[@role='treeitem'][./*[contains(.,'$repoName')]]/ul//*[text()='$folderName']") }
	def testSuiteName = { name -> xpath("//*[@data-field='name']//a[${tsNameCondition(name)}]") }
	def testSuiteNameByIndex = { index -> xpath("(//*[@data-field='name']//a[contains(@href,'test-suites')])[$index]") }
	def testSuiteMenuIcon = { name -> xpath("//*[@role='row'][.//a[${tsNameCondition(name)}]]//button") }
	def testSuiteCheckBox = { name -> xpath("//*[@role='row'][.//a[${tsNameCondition(name)}]]//*[contains(@data-field,'check')]") }
	def menuOption = { name -> xpath("//*[@role='menuitem']//*[text()='$name']") }
	def bulkOperationOption = { name -> css("*[aria-label='$name'] button") }
	def breadCrumbName = { name -> xpath("//*[contains(@class,'Breadcrumbs-li')]//*[text()='$name']") }
	def tagType = { type -> xpath("//*[@role='tree']//*[text()='$type']") }
	def filter = { name -> xpath("//*[@role='combobox']//*[text()='$name']") }
	def filterOption = { name -> xpath("//*[@id='menu-']//*[@role='option' and text()='$name'] | //*[@id='menu-']//*[@role='option']//*[text()='$name']") }
	def testSuiteAuthor = { name -> xpath("//*[@data-field='author']//div[@aria-label='$name' and not(contains(@class,'Title'))]") }
	def columnHeader = { name -> xpath("//*[@role='columnheader']//*[text()='$name']") }
	TestObject createButton = btn("TEST SUITE")
	TestObject searchInput = id("tm-search")
	TestObject repositoriesTab = xpath("//*[@role='tab' and text()='Repositories']")
	TestObject selectedItemInTreeView = xpath("//*[@role='tree']//*[contains(@class,'Mui-selected')]")
	TestObject automatedTestSuite = xpath(".//*[@data-field='testType']//*[text()='AUTOMATED']")
	TestObject manualTestSuite = xpath(".//*[@data-field='testType']//*[text()='MANUAL']")
	TestObject clearFiltersButton = xpath("//*[@id='test-management']//button[text()='Clear filters']")
	TestObject progressBar = css("[role='progressbar']")
	TestObject allRepositories = xpath("//li[@role='treeitem']//span[text()='All Repositories']")
	TestObject numberItemsSelected = xpath("//span[text()='items' or text()='item'][text()=' selected']")
	TestObject editBtn = xpath("//*[@aria-label='Edit']")

	
	public TestSuitesPage clickEditBtn() {
		WebUI.click(editBtn)
		return this
	}
	
	public TestSuitesPage clickRepositoriesTab() {
		WebUI.click(repositoriesTab)
		return this
	}

	public TestSuitesPage clickType(String type) {
		WebUI.click(tagType(type))
		return this
	}

	public TestSuitesPage clickKatalonCloud() {
		WebUI.click(repoInTreeView("Katalon Cloud"))
		return this
	}

	public TestSuitesPage clickRepository(String name) {
		WebUI.click(repoInTreeView(name))
		return this
	}

	public TestSuitesPage clickTestSuitesFolderInTreeView(String repoName = "") {
		WebUI.click(subFolderInTreeView("Test Suites", repoName))
		return this
	}

	public TestSuitesPage clickSubFolderInTreeView(String folderName, String repoName = "") {
		WebUI.click(subFolderInTreeView(folderName, repoName))
		return this
	}

	public TestSuitesPage clickTestSuiteName(String name) {
		WebUI.click(testSuiteName(name))
		return this
	}

	public TestSuitesPage clickTestSuiteKebabMenuIcon(String name) {
		WebUI.click(testSuiteMenuIcon(name))
		return this
	}

	public TestSuitesPage clickTestSuiteCheckBox(String name) {
		WebUI.click(testSuiteCheckBox(name))
		return this
	}

	public TestSuitesPage clickCreateTestSuite() {
		WebUI.click(createButton)
		return this
	}

	public TestSuitesPage clickTestFolderNameInTable(String name) {
		WebUI.click(testFolderName(name))
		return this
	}

	public TestSuitesPage clickBreadCrumbName(String name) {
		WebUI.click(breadCrumbName(name))
		return this
	}

	public TestSuitesPage clickClearFilterButton() {
		WebUI.click(clearFiltersButton)
		return this
	}

	public TestSuitesPage clickFilter(String name) {
		WebUI.click(filter(name))
		return this
	}

	public TestSuitesPage clickColumnHeader(String name) {
		WebUI.click(columnHeader(name))
		verifyProgressBarNotVisible()
		return this
	}

	public TestSuitesPage selectFilterOption(String name) {
		WebUI.click(filterOption(name))
		return this
	}

	public TestSuitesPage selectOption(String name) {
		WebUI.click(menuOption(name))
		return this
	}

	public TestSuitesPage selectBulkOperationOption(String name) {
		WebUI.click(bulkOperationOption(name))
		return this
	}

	public TestSuitesPage hoverTestSuite(String name) {
		WebUI.mouseOver(testSuiteName(name))
		return this
	}

	public String getTestSuiteName(int index = 1) {
		return WebUI.getAttribute(testSuiteNameByIndex(index), "aria-label")
	}

	public List<String> getListOfTestSuiteName() {
		List<WebElement> elements = WebUI.findWebElements(xpath("//*[@data-field='name']//a[contains(@href,'test-suites') and @aria-label]"), GlobalVariable.sleepSomeTime)
		List<String> result = elements.collect{ it -> it.getAttribute("aria-label").replaceAll("[(),.\\-_]", "").toLowerCase() }
		return result
	}

	public List<String> getListOfTestSuiteLastUpdated() {
		List<WebElement> elements = WebUI.findWebElements(xpath("//*[@data-field='updatedAt']//div[@title]"), GlobalVariable.sleepSomeTime)
		List<String> result = elements.collect{ it -> it.getAttribute("title").split(" \\+")[0].toLowerCase() }
		return result
	}

	public List<String> getListOfTestSuiteLastExecuted() {
		List<WebElement> elements = WebUI.findWebElements(xpath("//*[@data-field='lastExecutionTestSuite.startTime']//div[@title] | //*[@data-field='lastExecutionTestSuite.startTime' and text()='-']"), GlobalVariable.sleepSomeTime)
		List<String> result = elements.collect{ it ->
			if(it.getText().compareTo("-") == 0)
				return "01/01/1999 00:00:00"
			return it.getAttribute("title").split(" \\+")[0].toLowerCase()
		}
		return result
	}

	public List<String> getListOfTestSuiteAuthor() {
		List<WebElement> elements = WebUI.findWebElements(xpath("//*[@data-field='lastExecutionTestSuite.startTime']//div[@title] | //*[@data-field='lastExecutionTestSuite.startTime' and text()='-']"), GlobalVariable.sleepSomeTime)
		List<String> result = elements.collect{ it ->
			if(it.getText().compareTo("-") == 0)
				return ""
			return it.getAttribute("title").toLowerCase()
		}
		return result
	}

	public TestSuitesPage verifyCreateButtonClickable() {
		WebUI.verifyElementClickable(createButton)
		return this
	}

	public TestSuitesPage verifyTestSuitesHeaderVisible() {
		WebUI.verifyElementVisible(text('Test Suites'))
		return this
	}

	public TestSuitesPage verifySearchTestSuiteFieldVisible() {
		WebUI.verifyElementVisible(searchInput)
		return this
	}

	public TestSuitesPage verifyAllRepositoriesVisible() {
		WebUI.verifyElementVisible(allRepositories)
		return this
	}

	public TestSuitesPage verifyTestSuiteDataTableVisible() {
		WebUI.verifyElementVisible(text('Name'))
		WebUI.verifyElementVisible(text('Type'))
		WebUI.verifyElementVisible(text('Last Updated'))
		WebUI.verifyElementVisible(text('Last Executed'))
		WebUI.verifyElementVisible(text('Author'))
		return this
	}

	public TestSuitesPage verifyFilterVisible() {
		WebUI.verifyElementVisible(filter('Type'))
		WebUI.verifyElementVisible(filter('Author'))
		return this
	}

	public TestSuitesPage verifyTestSuiteVisible(String name) {
		WebUI.verifyElementVisible(testSuiteName(name))
		return this
	}

	public TestSuitesPage verifyTestSuiteNotVisible(String name) {
		WebUI.verifyElementNotPresent(testSuiteName(name), GlobalVariable.sleepSomeTime)
		return this
	}

	public TestSuitesPage verifyAutomatedTestSuiteNotVisible() {
		WebUI.verifyElementNotPresent(automatedTestSuite, GlobalVariable.sleepSomeTime)
		return this
	}

	public TestSuitesPage verifyAutomatedTestSuiteVisible() {
		WebUI.verifyElementVisible(automatedTestSuite)
		return this
	}

	public TestSuitesPage verifyManualTestSuiteNotVisible() {
		WebUI.verifyElementNotPresent(manualTestSuite, GlobalVariable.sleepSomeTime)
		return this
	}

	public TestSuitesPage verifyManualTestSuiteVisible() {
		WebUI.verifyElementVisible(manualTestSuite)
		return this
	}

	public TestSuitesPage verifyTestSuiteAuthorVisible(String authorName) {
		WebUI.verifyElementVisible(testSuiteAuthor(authorName))
		return this
	}

	public TestSuitesPage verifyTestSuiteAuthorNotVisible(String authorName) {
		WebUI.verifyElementNotPresent(testSuiteAuthor(authorName), GlobalVariable.sleepSomeTime)
		return this
	}

	public TestSuitesPage verifyItemInTreeViewSelected(String foldername) {
		WebUI.verifyMatch(WebUI.getText(selectedItemInTreeView), foldername, false)
		List<WebElement> ele = WebUI.findWebElements(selectedItemInTreeView, GlobalVariable.sleepSomeTime)
		WebUI.verifyEqual(ele.size() == 1, true)
		return this
	}

	public TestSuitesPage verifyTestFolderInTreeViewVisible(String folderName, String repoName) {
		WebUI.verifyElementVisible(subFolderInTreeView(folderName, repoName))
		return this
	}

	public TestSuitesPage verifyTypeFilterNotVisible() {
		WebUI.verifyElementNotPresent(filter('Type'), GlobalVariable.sleepSomeTime)
		return this
	}

	public TestSuitesPage verifyClearFilterBtnClickable() {
		WebUI.verifyElementClickable(clearFiltersButton)
		return this
	}

	public TestSuitesPage verifyClearFilterBtnNotVisible() {
		WebUI.verifyElementNotPresent(clearFiltersButton, GlobalVariable.sleepSomeTime)
		return this
	}

	public TestSuitesPage verifyListOfStringAscending(List<String> lstOfString) {
		List<String> ascLst = lstOfString.collect{ it -> it.replaceAll("[(),.\\-_]", "") }
		ascLst.sort(Collator.getInstance(Locale.US))
		if(!lstOfString.equals(ascLst))
			KeywordUtil.markFailedAndStop("List is not ascending")
		return this
	}

	public TestSuitesPage verifyListOfStringDescending(List<String> lstOfString) {
		List<String> descLst = lstOfString.collect{ it -> it.replaceAll("[(),.\\-_]", "") }
		descLst.reverse()
		if(!lstOfString.equals(descLst))
			KeywordUtil.markFailedAndStop("List is not descending")
		return this
	}

	public TestSuitesPage verifyListOfDateAscending(List<String> lstOfDate) {
		DateTimeFormatter dateTimeFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss")
		List<String> result = lstOfDate.findAll{ it -> !it.contains("01/01/1999") }
		List<String> nonExistentDate = lstOfDate.findAll{ it -> it.contains("01/01/1999") }

		result.stream()
				.map({s -> LocalDateTime.parse(s, dateTimeFormat)})
				.sorted(new Comparator<LocalDateTime>() {
					public int compare(LocalDateTime firstDate, LocalDateTime secondDate) {
						return firstDate.compareTo(secondDate)
					}
				})
				.map({s -> s.format(dateTimeFormat)})
				.collect(Collectors.toList())

		if(!nonExistentDate.isEmpty()) {
			nonExistentDate = nonExistentDate.stream().map({s -> LocalDateTime.parse(s, dateTimeFormat).format(dateTimeFormat)}).collect(Collectors.toList())
			result.addAll(nonExistentDate)
		}

		if(lstOfDate.toString().compareTo(result.toString()) != 0)
			KeywordUtil.markFailedAndStop("List is not ascending\nExpected Result: ${result} but get ${lstOfDate}")
		return this
	}

	public TestSuitesPage verifyListOfDateDescending(List<String> lstOfDate) {
		DateTimeFormatter dateTimeFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss")
		List<String> existingDate = lstOfDate.findAll{ it -> !it.contains("01/01/1999") }
		List<String> result = lstOfDate.findAll{ it -> it.contains("01/01/1999") }
		List<String> descLst = existingDate.stream()
				.map({s -> LocalDateTime.parse(s, dateTimeFormat)})
				.sorted(new Comparator<LocalDateTime>() {
					public int compare(LocalDateTime firstDate, LocalDateTime secondDate) {
						return secondDate.compareTo(firstDate)
					}
				})
				.map({s -> s.format(dateTimeFormat)})
				.collect(Collectors.toList())
		result.addAll(descLst)

		if(lstOfDate.toString().compareTo(result.toString()) != 0)
			KeywordUtil.markFailedAndStop("List is not descending\nExpected Result: ${result} but get ${lstOfDate}")
		return this
	}

	public TestSuitesPage verifyListExactEqual(List<String> currentLstOfName, List<String> expectLstOfName) {
		if(!currentLstOfName.equals(expectLstOfName))
			KeywordUtil.markFailedAndStop("2 lists are not equal")
		return this
	}

	public TestSuitesPage verifyProgressBarNotVisible() {
		WebUI.verifyElementNotPresent(progressBar, GlobalVariable.sleepSomeTime)
		return this
	}

	public TestSuitesPage verifyKatalonCloudRepoVisible() {
		WebUI.verifyElementVisible(repoInTreeView("Katalon Cloud"))
		return this
	}

	public TestSuitesPage verifyBulkOperationVisible() {
		WebUI.verifyElementVisible(bulkOperationOption("Duplicate"))
		WebUI.verifyElementVisible(bulkOperationOption("Delete"))
		WebUI.verifyElementVisible(numberItemsSelected)
		return this
	}
}