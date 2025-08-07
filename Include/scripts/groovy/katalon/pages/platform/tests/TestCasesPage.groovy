package katalon.pages.platform.tests
import java.text.Collator
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.stream.Collectors

import org.openqa.selenium.Keys
import org.openqa.selenium.WebElement

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.keyword.internal.WebUIAbstractKeyword

import internal.GlobalVariable
import katalon.enums.platform.tests.TestCaseStatus
import katalon.fw.lib.BasePage

public class TestCasesPage extends BasePage<TestCasesPage>{
	def tableItem = { columnIndex, cellValue -> xpath("//table//td[$columnIndex]//*[contains(text(),'$cellValue')]") }
	def testCaseId = { id -> xpath("//*[@data-field='name']//a[contains(@href,'test-cases')]//span[text()='$id']") }
	def testCaseName = { name -> xpath("//*[@data-field='name']//a[contains(@href,'test-cases') and contains(@aria-label, '$name')]") }
	def firstTestCaseType = { name -> xpath("(//*[@data-field='testType'][.//*[@aria-label='$name']])[1]") }
	def testCaseFilterOption = { option -> xpath("//*[@role='row'][.//*[@data-icon='file-lines']]//*[@aria-label='$option']") }
	def testCaseNameByIndex = { index -> xpath("(//*[@data-field='name']//a[contains(@href,'test-cases')])[$index]") }
	def testCaseCheckBox = { name -> xpath("//*[@role='row'][.//a[contains(@href,'test-cases') and contains(@aria-label,'$name')]]//*[contains(@data-field,'check')]") }
	def testCaseCheckBoxByIndex = { index -> xpath("(//*[@role='row'][.//a[contains(@href,'test-cases')]]//*[contains(@data-field,'check')])[$index]") }
	def testCaseMenuIcon = { name -> xpath("//*[@role='row'][.//a[contains(@href,'test-cases') and text()='$name']]//button") }
	def testCaseMenuIconByIndex = { index -> xpath("(//*[@role='row'][.//a[contains(@href,'test-cases')]]//button)[$index]") }
	def testCaseLocation = { name -> xpath("//*[@data-field='name'][.//a[@aria-label='$name']]//ol") }
	def testFolderName = { name -> xpath("//*[@role='gridcell'][.//*[contains(@class,'fa-folder')]]//*[text()='$name']") }
	def testFolderNameByIndex = { index -> xpath("(//*[@role='gridcell'][.//*[contains(@class,'fa-folder')]])[$index]") }
	def testFolderMenuIcon = { name -> xpath("//*[@role='row'][.//*[text()='$name']]//*[@data-field='action-menu']//button") }
	def testFolderCheckBox = { name -> xpath("//*[@role='row'][.//div[text()='$name']]//*[contains(@data-field,'check')]") }
	def testFolderLocation = { name -> xpath("//*[@data-field='name'][.//div[@aria-label='$name']]//ol") }
	def repoInTreeView = { name -> xpath("//*[@role='tree']/*[@role='treeitem']/div[.='$name']") }
	def subFolderInTreeView = { folderName, repoName -> xpath("//*[@role='treeitem'][./*[contains(.,'$repoName')]]/ul//*[text()='$folderName']") }
	def breadCrumbName = { name -> xpath("//*[contains(@class,'Breadcrumbs-li')]//*[text()='$name']") }
	def bulkOperationOption = { name -> css("*[aria-label='$name'] button") }
	def filter = { name -> xpath("//*[@role='combobox']//*[text()='$name']") }
	def filterOptionValue = { value -> xpath("//*[@role='listbox']//*[text()='$value']") }
	def columnHeader = { name -> xpath("//*[@role='columnheader']//*[text()='$name']") }
	def testCaseStatus = { name -> xpath("//*[@role='row'][.//*[contains(@aria-label, '$name')]]//*[@data-field='testCaseStatus']//*[text()]") }
	def testCaseAuthor = { name, author -> xpath("//*[@role='row'][.//*[@aria-label='$name']]//*[@data-field='author']//*[@aria-label='$author']") }
	def testCaseType = { name, type -> xpath("//*[@role='row'][.//*[@aria-label='$name']]//*[@data-field='testType']//*[@aria-label='$type']") }
	TestObject searchIcon = xpath("//*[./*[@data-icon='magnifying-glass' and @data-prefix='far']]")
	TestObject searchInput = id("tm-search")
	TestObject selectedItemInTreeView = xpath("//*[@role='tree']//*[contains(@class,'Mui-selected')]")
	TestObject createButton = btn("CREATE")
	TestObject clearFilterButton = btn("Clear filters")
	TestObject progressBar = css("[role='progressbar']")
	TestObject filterByRecentlyUpdated = xpath("//*[./*[text()='Recently Updated']]//*[contains(@class,'MuiSwitch-root')]")
	TestObject inlineCreationInput = css("input[placeholder='Add Test Case']")
	TestObject inlineCreationAddBtn = css("#testCaseCreattionForm button")
	TestObject numberItemsSelected = xpath("//span[text()='items' or text()='item'][text()=' selected']")
	TestObject allRepositories = xpath("//li[@role='treeitem']//span[text()='All Repositories']")
	TestObject testcaseLst = xpath("//*[@data-field='name']//a[contains(@href,'test-cases') and @aria-label]")
	TestObject gitCommitTxt = xpath("//*[@id='git.commit.message']")

	public TestCasesPage clickCreateButton() {
		WebUI.click(createButton)
		return this
	}

	public TestCasesPage resetFilter() {
		WebUI.click(clearFilterButton)
		return this
	}

	public TestCasesPage clickRepository(String name) {
		WebUI.click(repoInTreeView(name))
		return this
	}

	public TestCasesPage clickKatalonCloud() {
		WebUI.click(repoInTreeView("Katalon Cloud"))
		return this
	}

	public TestCasesPage clickSubFolderInTreeView(String folderPath, String repoName = "") {
		def path = folderPath.split("/")
		for (folder in path) {
			if(folder.compareTo("") == 0)
				continue
			WebUI.click(subFolderInTreeView(folder, repoName))
		}
		return this
	}

	public TestCasesPage clickTestCasesFolderInTreeView(String repoName = "") {
		WebUI.click(subFolderInTreeView("Test Cases", repoName))
		return this
	}

	public TestCasesPage clickTestCaseName(String name) {
		WebUI.click(testCaseName(name))
		return this
	}

	public TestCasesPage clickTestCaseName(int index = 1) {
		WebUI.click(testCaseNameByIndex(index))
		return this
	}

	public TestCasesPage clickTestFolderNameInTable(String name) {
		WebUI.click(testFolderName(name))
		return this
	}

	public TestCasesPage clickTestFolderNameInTable(int index = 1) {
		WebUI.click(testFolderNameByIndex(index))
		return this
	}

	public TestCasesPage clickBreadCrumbName(String name) {
		WebUI.click(breadCrumbName(name))
		return this
	}

	public TestCasesPage clickSearchIcon() {
		WebUI.click(cls('css-f2drfi'))
		return this
	}

	public TestCasesPage clickXButton() {
		WebUI.click(xpath("//*[@data-icon='xmark']"))
		return this
	}

	public TestCasesPage clickTestCaseCheckBox(String name) {
		WebUI.click(testCaseCheckBox(name))
		return this
	}

	public TestCasesPage clickTestFolderCheckBox(String name = "") {
		WebUI.click(testFolderCheckBox(name))
		return this
	}

	public TestCasesPage clickTestCaseCheckBox(int index = 1) {
		WebUI.click(testCaseCheckBoxByIndex(index))
		return this
	}

	public TestCasesPage clickTestCaseKebabMenuIcon(String name) {
		WebUI.click(testCaseMenuIcon(name))
		return this
	}

	public TestCasesPage clickTestFolderKebabMenuIcon(String name) {
		WebUI.click(testFolderMenuIcon(name))
		return this
	}

	public TestCasesPage clickTestCaseKebabMenuIcon(int index = 1) {
		WebUI.click(testCaseMenuIconByIndex(index))
		return this
	}

	public TestCasesPage clickColumnHeader(String name) {
		WebUI.click(columnHeader(name))
		verifyProgressBarNotVisible()
		return this
	}

	public TestCasesPage inputCommitMessage(String message) {
		clearTextAndSendKeysByActions(id("git.commit.message"), message)
		return this
	}

	public String getCommitMsg() {
		WebUI.click(gitCommitTxt)
		String msg = WebUI.getText(gitCommitTxt)
		return msg
	}


	public TestCasesPage selectAllItems() {
		WebUI.mouseOver(css("*[class*='top']"))
		WebUI.click(css("*[class*='top'] [data-field*='check'] input"))
		return this
	}

	public TestCasesPage searchTestCase(String name) {
		WebUI.clearText(searchInput)
		WebUI.sendKeys(searchInput, Keys.chord(name, Keys.ENTER))
		return this
	}

	public TestCasesPage hoverTestCase(String name) {
		WebUI.mouseOver(testCaseName(name))
		return this
	}

	public TestCasesPage hoverTestCase(int index = 1) {
		WebUI.mouseOver(testCaseNameByIndex(index))
		return this
	}

	public TestCasesPage hoverTestFolder(String name) {
		WebUI.mouseOver(testFolderName(name))
		return this
	}

	public TestCasesPage hoverTestFolder(int index = 1) {
		WebUI.mouseOver(testFolderNameByIndex(index))
		return this
	}

	public TestCasesPage selectBulkOperationOption(String name) {
		WebUI.click(bulkOperationOption(name))
		return this
	}

	public String getTestCaseName(int index = 1) {
		String ariaLabel = WebUI.getAttribute(testCaseNameByIndex(index), "aria-label");
		if (ariaLabel != null) {
			return ariaLabel.replaceFirst("(?i)^Navigate to\\s*", "").trim();
		} else {
			return "";
		}
	}

	public String getTestFolderName(int index = 1) {
		return WebUI.getText(testFolderNameByIndex(index))
	}

	public String getTestCaseStatus(String name) {
		return WebUI.getText(testCaseStatus(name))
	}

	public List<String> getListOfTestCaseName() {
		List<WebElement> elements = WebUI.findWebElements(testcaseLst, GlobalVariable.sleepSomeTime)
		List<String> result = elements.collect{ it -> it.getAttribute("aria-label")}
		return result
	}

	public List<String> getListOfTestCaseLastUpdated() {
		List<WebElement> elements = WebUI.findWebElements(xpath("//*[@data-field='updatedAt']//div[@title]"), GlobalVariable.sleepSomeTime)
		List<String> result = elements.collect{ it -> it.getAttribute("title").split(" \\+")[0].toLowerCase() }
		return result
	}

	public TestCasesPage verifyTestCasesHeaderVisible() {
		WebUI.verifyElementVisible(text('Test Cases'))
		return this
	}

	// Verification Part
	public TestCasesPage verifyTestCaseList(List<String> testCases) {
		for(testcase in testCases) {
			verifyTestCaseVisible(testcase)
		}
		return this
	}

	public TestCasesPage verifySearchTestCaseFieldVisible() {
		WebUI.verifyElementVisible(searchInput)
		return this
	}

	public TestCasesPage verifyCreateButtonClickable() {
		WebUI.verifyElementClickable(createButton)
		return this
	}

	public TestCasesPage verifyTestCaseDataTableVisible() {
		WebUI.verifyElementVisible(text('Name'))
		WebUI.verifyElementVisible(text('Type'))
		WebUI.verifyElementVisible(text('Status'))
		WebUI.verifyElementVisible(text('Last Updated'))
		WebUI.verifyElementVisible(text('Author'))
		return this
	}

	public TestCasesPage verifyFilterVisible() {
		WebUI.verifyElementVisible(filter('Type'))
		WebUI.verifyElementVisible(filter('Status'))
		WebUI.verifyElementVisible(filter('Author'))
		WebUI.verifyElementVisible(filterByRecentlyUpdated)
		return this
	}

	public TestCasesPage filterByType(String type) {
		clickElement(filter('Type'))
		clickElement(filterOptionValue(type))
		return this
	}

	public TestCasesPage filterByStatus(String status) {
		clickElement(filter('Status'))
		clickElement(filterOptionValue(status))
		return this
	}

	public TestCasesPage filterByAuthor(String author) {
		clickElement(filter('Author'))
		clickElement(filterOptionValue(author))
		return this
	}

	public TestCasesPage verifySearchIconVisible() {
		WebUI.verifyElementVisible(searchIcon)
		return this
	}
	
	public TestCasesPage verifyTestCaseIdVisible(String id) {
		WebUI.verifyElementVisible(testCaseId(id))
		return this
	}
	
	public TestCasesPage verifyTestCaseVisible(String name) {
		WebUI.verifyElementVisible(testCaseName(name))
		return this
	}

	public TestCasesPage verifyTestCaseStatusVisible(String name, String status) {
		WebUI.verifyMatch(getTestCaseStatus(name), status, false)
		return this
	}

	public TestCasesPage verifyTestCaseAuthorVisible(String name, String author) {
		WebUI.verifyElementVisible(testCaseAuthor(name, author))
		return this
	}

	public TestCasesPage verifyTestCaseTypeVisible(String name, String type) {
		WebUI.verifyElementVisible(testCaseType(name, type))
		return this
	}

	public TestCasesPage verifyTestCaseMenuIconVisible(String name) {
		WebUI.verifyElementVisible(testCaseMenuIcon(name))
		return this
	}

	public TestCasesPage verifyTestCaseNotVisible(String name) {
		WebUI.verifyElementNotPresent(testCaseName(name), GlobalVariable.sleepSomeTime)
		return this
	}

	public TestCasesPage verifyTestCaseNotVisible(int index = 1) {
		WebUI.verifyElementNotPresent(testCaseNameByIndex(index), GlobalVariable.sleepSomeTime)
		return this
	}

	public TestCasesPage verifyNoDataMessageVisible() {
		WebUI.verifyElementVisible(text("There is no data to display"))
		return this
	}

	public TestCasesPage verifyFilterClickable() {
		WebUI.verifyElementClickable(filter('Type'))
		WebUI.verifyElementClickable(filter('Status'))
		return this
	}

	public TestCasesPage verifySearchClickable() {
		WebUI.verifyElementClickable(searchInput)
		return this
	}

	public TestCasesPage verifyTestCaseCheckboxClickable(String name) {
		WebUI.verifyElementClickable(testCaseCheckBox(name))
		return this
	}

	public TestCasesPage verifyAllRepositoriesVisible() {
		WebUI.verifyElementVisible(allRepositories)
		return this
	}

	public TestCasesPage verifyItemInTreeViewSelected(String name) {
		WebUI.verifyMatch(WebUI.getText(selectedItemInTreeView), name, false)
		List<WebElement> ele = WebUI.findWebElements(selectedItemInTreeView, GlobalVariable.sleepSomeTime)
		WebUI.verifyEqual(ele.size() == 1, true)
		return this
	}

	public TestCasesPage verifyItemInTreeViewNotSelected() {
		List<WebElement> ele = WebUI.findWebElements(selectedItemInTreeView, GlobalVariable.smallSleepTime)
		WebUI.verifyEqual(ele.size() == 0, true)
		return this
	}

	public TestCasesPage verifyTestFolderVisible(String name) {
		WebUI.verifyElementClickable(testFolderName(name))
		return this
	}

	public TestCasesPage verifyTestFolderCheckboxClickable(String name = "") {
		WebUI.verifyElementClickable(testFolderCheckBox(name))
		return this
	}

	public TestCasesPage verifyTestFolderNotVisible(String name) {
		WebUI.verifyElementNotPresent(testFolderName(name), GlobalVariable.sleepSomeTime)
		return this
	}

	public TestCasesPage verifyTestFolderInTreeViewVisible(String folderName, String repoName) {
		WebUI.verifyElementVisible(subFolderInTreeView(folderName, repoName))
		return this
	}

	public TestCasesPage verifyTestCaseDataTableMatchSearchKeywordDisplayCorrectly(String expectedName) {
		List<WebElement> lstTestCaseName = WebUI.findWebElements(xpath("//a[contains(@class, 'MuiLink-root') and @aria-label='']"), 10)
		for (WebElement ele : lstTestCaseName) {
			String name = ele.getText().trim()
			WebUI.verifyEqual(name.contains(expectedName), true)
			verifyTestCaseLocationVisible(name)
		}
		return this
	}

	public TestCasesPage verifyListTestCaseAfterAppliedFilter(String expected) {
		List<WebElement> lstTestCase = WebUI.findWebElements(testCaseFilterOption(expected), 10)
		if (lstTestCase.size() == 0) {
			verifyNoRecordsTextDisplayed()
		} else {
			for (WebElement ele : lstTestCase) {
				String actual = ele.getAttribute("aria-label")
				WebUI.verifyEqual(actual.contains(expected), true)
			}
		}
		return this
	}

	public TestCasesPage verifyListTestCaseMatchStatusDisplay(String expectedStatus) {
		List<WebElement> lstTestCaseStatus = WebUI.findWebElements(testCaseFilterOption(expectedStatus), 10)
		if (lstTestCaseStatus.size() == 0) {
			verifyNoRecordsTextDisplayed()
		} else {
			for (WebElement ele : lstTestCaseStatus) {
				String actualStatus = ele.getAttribute("aria-label")
				WebUI.verifyEqual(actualStatus.contains(getAriaLabelFromTestCaseStatus(expectedStatus)), true)
			}
		}
		return this
	}

	public TestCasesPage verifyTypeOfNewlyCreatedTCDisplayed() {
		WebUI.verifyElementVisible(firstTestCaseType('MANUAL'))
		return this
	}

	public TestCasesPage verifyNoRecordsTextDisplayed() {
		WebUI.verifyElementText(xpath("//div[contains(@class, 'MuiDataGrid-overlayWrapperInner')]"), "There is no data to display")
		return this
	}

	public String getAriaLabelFromTestCaseStatus(String status) {
		String strAttAria = ""
		switch (status) {
			case TestCaseStatus.DRAFT.value:
				strAttAria = "DRAFT"
				break
			case TestCaseStatus.READY_TO_REVIEW.value:
				strAttAria = "READY TO REVIEW"
				break
			case TestCaseStatus.IN_REVIEW.value:
				strAttAria = "IN REVIEW"
				break
			case TestCaseStatus.PUBLISHED.value:
				strAttAria = "PUBLISHED"
				break
			case TestCaseStatus.INACTIVE.value:
				strAttAria = "INACTIVE"
				break
		}
		return strAttAria
	}

	public TestCasesPage verifyListOfStringAscending(List<String> lstOfString) {
		List<String> ascLst = lstOfString.collect{ it -> it.replaceAll("[(),.\\-_]", "") }
		ascLst.sort(Collator.getInstance(Locale.US))
		if(lstOfString.toString().compareTo(ascLst.toString()) != 0)
			KeywordUtil.markFailedAndStop("List is not ascending")
		return this
	}

	public TestCasesPage verifyListOfStringDescending(List<String> lstOfString) {
		List<String> descLst = lstOfString.collect{ it -> it.replaceAll("[(),.\\-_]", "") }
		descLst.reverse()
		if(lstOfString.toString().compareTo(descLst.toString()) != 0)
			KeywordUtil.markFailedAndStop("List is not descending")
		return this
	}

	public TestCasesPage verifyListOfDateAscending(List<String> lstOfDate) {
		DateTimeFormatter dateTimeFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss")
		List<String> ascLst = lstOfDate.stream()
				.map({s -> LocalDateTime.parse(s, dateTimeFormat)})
				.sorted()
				.map({s -> s.format(dateTimeFormat)})
				.collect(Collectors.toList())

		if(lstOfDate.toString().compareTo(ascLst.toString()) != 0)
			KeywordUtil.markFailedAndStop("List is not ascending")
		return this
	}

	public TestCasesPage verifyListOfDateDescending(List<String> lstOfDate) {
		DateTimeFormatter dateTimeFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss")
		List<String> descLst = lstOfDate.stream()
				.map({s -> LocalDateTime.parse(s, dateTimeFormat)})
				.sorted(new Comparator<LocalDateTime>() {
					public int compare(LocalDateTime firstDate, LocalDateTime secondDate) {
						return secondDate.compareTo(firstDate)
					}
				})
				.map({s -> s.format(dateTimeFormat)})
				.collect(Collectors.toList())

		if(lstOfDate.toString().compareTo(descLst.toString()) != 0)
			KeywordUtil.markFailedAndStop("List is not descending")
		return this
	}

	public TestCasesPage verifyListExactEqual(List<String> currentLstOfName, List<String> expectLstOfName) {
		if(!currentLstOfName.equals(expectLstOfName))
			KeywordUtil.markFailedAndStop("2 lists are not equal")
		return this
	}

	public TestCasesPage verifyProgressBarNotVisible() {
		WebUI.verifyElementNotPresent(progressBar, GlobalVariable.sleepSomeTime)
		return this
	}

	public TestCasesPage verifyKatalonCloudRepoVisible() {
		WebUI.verifyElementVisible(repoInTreeView("Katalon Cloud"))
		return this
	}

	public TestCasesPage verifyClearFilterClickable() {
		WebUI.verifyElementClickable(clearFilterButton)
		return this
	}

	public TestCasesPage verifyInlineTestCaseCreationVisible() {
		WebUI.verifyElementVisible(inlineCreationInput)
		WebUI.verifyElementVisible(inlineCreationAddBtn)
		return this
	}

	public TestCasesPage verifyBulkOperationVisible() {
		WebUI.verifyElementVisible(bulkOperationOption("Move to"))
		WebUI.verifyElementVisible(bulkOperationOption("Duplicate"))
		WebUI.verifyElementVisible(bulkOperationOption("Delete"))
		WebUI.verifyElementVisible(numberItemsSelected)
		return this
	}

	public TestCasesPage verifyTestCaseLocationVisible(String testCaseName) {
		WebUI.verifyElementVisible(testCaseLocation(testCaseName))
		return this
	}
}
