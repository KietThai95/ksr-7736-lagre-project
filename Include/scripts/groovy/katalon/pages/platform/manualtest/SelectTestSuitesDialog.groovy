package katalon.pages.platform.manualtest
import katalon.fw.lib.BasePage
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable
import org.openqa.selenium.Keys
import com.kms.katalon.core.testobject.ConditionType

public class SelectTestSuitesDialog extends BasePage<SelectTestSuitesDialog>{
	private TestObject selectTestSuitesDialog = xpath("//div[@data-testid='select-test-suites-dialog']")
	private TestObject defaultDirectoryOnTestSuiteTreeView = xpath("//ul[contains(@class,'MuiRichTreeViewPro-root')]//div[@aria-label='Katalon Cloud']")
	private TestObject searchTestSuiteByIdOrName = xpath("//input[@data-testid='create-manual-test-run-search-ts-field']")
	private TestObject firstAvailableTestSuite = xpath("//div[contains(@class,'MuiDataGrid-row MuiDataGrid-row--firstVisible')]")
	private TestObject goToTestSuiteBtn = xpath("//button[@data-testid='go-to-test-suite-button']")
	private TestObject availableTestSuiteItemName = xpath("//div[contains(@class,'MuiDataGrid-row MuiDataGrid-row--lastVisible') and @data-testid='test-suite-row']")

	private TestObject iconSelectFirstAvailableTestSuite = xpath("//button[@data-testid='select-test-suite-button']//span[contains(@class,'MuiButton-icon')]//*[name()='svg' and @data-icon='circle-plus']")
	private TestObject iconNextToNewTestSuite = xpath("//button[@data-testid='select-test-suite-button']//*[name()='svg' and @data-icon='circle-minus']")

	private def emptyDataMessage = {String text -> xpath("//div[contains(@class, 'MuiDataGrid-overlay')]//*[text()='$text']")}

	private TestObject cancelBtnOnSelectTestSuitesDialog = xpath("//button[@data-testid='select-test-suites-dialog-cancel-button']")
	private TestObject saveBtnOnSelectTestSuitesDialog = xpath("//button[@data-testid='select-test-suites-dialog-save-button']")

	private TestObject drpViewModeSelector = xpath("//div[@data-testid='select-test-suites-dialog-view-mode-selector']")
	private def drpViewByOption = {int option -> xpath("//li[contains(@class, 'MuiMenuItem')][$option]")}
	private def availableTestCaseName = {String testCaseName -> xpath("//div[contains(@class,'MuiDataGrid-main')]//*[text()='$testCaseName']")}
	private TestObject plusIconToSelectTC = xpath("//button[@data-testid='select-test-case-button']//span[contains(@class,'MuiButton-icon')]//*[name()='svg' and @data-icon='circle-plus']")
	private TestObject minusIconToSelectTC = xpath("//button[@data-testid='select-test-case-button']//span[contains(@class,'MuiButton-icon')]//*[name()='svg' and @data-icon='circle-minus']")
	
	private def selectedTestsName = {String testsName -> xpath("//div[@data-testid='selected-test-suite-row']//*[text()='$testsName']")}
	
	private TestObject iconDeselectFirstAvailableTestSuite = xpath("//div[@data-testid='selected-test-suite-row']//*[name()='svg' and @data-icon='circle-info']")
	private TestObject iconTooltipNewTestSuite = xpath("//div[@data-testid='selected-test-suite-row']//*[name()='svg' and @aria-label]")
	private TestObject iconExpandNewTestSuite = xpath("//div[@data-testid='selected-test-suite-row']//*[name()='svg' and @data-icon='angle-right']")
	
	public SelectTestSuitesDialog verifySelectTestSuitesDialogIsDisplayed() {
		WebUI.verifyElementVisible(selectTestSuitesDialog)
		return this
	}

	public SelectTestSuitesDialog verifyKatalonCloudIsDisplayedOnTestSuiteTreeViewByDefault() {
		WebUI.verifyElementVisible(defaultDirectoryOnTestSuiteTreeView)
		return this
	}

	public SelectTestSuitesDialog verifyFirstAvailableTestSuiteIsDisplayed() {
		WebUI.verifyElementVisible(firstAvailableTestSuite)
		return this
	}

	public SelectTestSuitesDialog verifyGotoTestSuiteBtnIsDisplayed() {
		WebUI.verifyElementVisible(goToTestSuiteBtn)
		return this
	}

	public SelectTestSuitesDialog searchTestSuiteOrTestCaseToAddIntoTestRun(String testSuiteName) {
		WebUI.verifyElementVisible(searchTestSuiteByIdOrName)
		clearTextAndSendKeysByActions(searchTestSuiteByIdOrName, testSuiteName)
		return this
	}

	public SelectTestSuitesDialog verifySearchedTestSuiteIsAvailable() {
		WebUI.verifyElementVisible(availableTestSuiteItemName)
		return this
	}

	public SelectTestSuitesDialog clickPlusIconToSelectTestSuite() {
		WebUI.click(iconSelectFirstAvailableTestSuite)
		return this
	}

	public SelectTestSuitesDialog verifySelectedTestSuiteIsDisplayedOnRightPanel() {
		WebUI.verifyElementVisible(availableTestSuiteItemName)
		return this
	}

	public SelectTestSuitesDialog clickMinusIconToDeselectTestSuite() {
		WebUI.click(iconDeselectFirstAvailableTestSuite)
		return this
	}

	public SelectTestSuitesDialog verifyMessageEmptyDataIsDisplayed(String emptyDataMessageContent) {
		WebUI.verifyElementVisible(emptyDataMessage(emptyDataMessageContent))
		return this
	}

	public SelectTestSuitesDialog clickCancelBtnOnSelectTestSuitesDialog() {
		WebUI.click(cancelBtnOnSelectTestSuitesDialog)
		return this
	}

	public SelectTestSuitesDialog verifySelectTestSuitesDialogIsDisappeared() {
		WebUI.verifyElementNotPresent(selectTestSuitesDialog, GlobalVariable.sleepSomeTime)
		return this
	}

	public SelectTestSuitesDialog clickSaveBtnOnSelectTestSuitesDialog() {
		WebUI.click(saveBtnOnSelectTestSuitesDialog)
		return this
	}
	
	public SelectTestSuitesDialog clickViewModeSelector() {
		WebUI.click(drpViewModeSelector)
		return this
	}
	
	public SelectTestSuitesDialog selectTheOptionViewBy(String viewByOption) {
		WebUI.waitForElementVisible(drpViewByOption(1), 10)
		if (viewByOption == 'Test Case Folders') {
			WebUI.click(drpViewByOption(2))
		}
		else
			WebUI.click(drpViewByOption(1))
		return this
	}
	
	public SelectTestSuitesDialog verifySearchedTestCaseIsAvailable(String testCaseName) {
		WebUI.waitForElementVisible(availableTestCaseName(testCaseName), currentWindowIndex)
		WebUI.verifyElementVisible(availableTestCaseName(testCaseName))
		return this
	}
	
	public SelectTestSuitesDialog clickPlusIconToSelectTestCase() {
		WebUI.waitForElementVisible(plusIconToSelectTC, 10)
		WebUI.click(plusIconToSelectTC)
		return this
	}
	
	public SelectTestSuitesDialog verifyRightPanelDisplaySelectedTestsWithName(String testsName) {
		WebUI.verifyElementVisible(selectedTestsName(testsName))
		return this
	}
	
	public SelectTestSuitesDialog hoverOnIconNextToNewTestSuite() {
		WebUI.mouseOver(iconDeselectFirstAvailableTestSuite)
		return this		
	}
	
	public SelectTestSuitesDialog verifyTooltipIsDisplayedWithContent(String tooltipContent) {
		String actualTooltipContent = WebUI.getAttribute(iconTooltipNewTestSuite, "aria-label")
		WebUI.verifyMatch(actualTooltipContent, tooltipContent, false)
		return this
	}
	
	public SelectTestSuitesDialog expandNewTestSuite() {
		WebUI.click(iconExpandNewTestSuite)
		return this
	}
	
	public SelectTestSuitesDialog clickMinusIconToDeselectNewTestSuite() {
		WebUI.click(minusIconToSelectTC)
		return this
	}
}
