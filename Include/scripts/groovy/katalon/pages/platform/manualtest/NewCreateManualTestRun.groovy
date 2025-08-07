package katalon.pages.platform.manualtest
import katalon.fw.lib.BasePage
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable
import org.openqa.selenium.Keys
import com.kms.katalon.core.testobject.ConditionType

public class NewCreateManualTestRun extends BasePage<NewCreateManualTestRun>{
	private TestObject testRunNameLabel = xpath("//div[@data-testid='create-manual-test-run-setup-form']//label[text()='Test Run Name']")
	private TestObject testRunNameTextField = xpath("//div[@data-testid='create-manual-test-run-setup-form']//div[@class='KuiTextField-container']//input[@data-testid='create-manual-test-run-header-name']")
	private TestObject testRunNameErrorMsg = xpath("//p[contains(@class,'Mui-error')]")

	private TestObject executorLabel = xpath("//label[contains(@class,'KuiLabel-root')][text()='Executor']")

	// TestObject for the drop-down item (index 2, since index is 1-based in XPath)
	private TestObject drpFirstOption = new TestObject().addProperty("xpath", ConditionType.EQUALS, "//li[contains(@class, 'MuiAutocomplete-option')][1]")
	private TestObject drpSecondOption = new TestObject().addProperty("xpath", ConditionType.EQUALS, "(//ul//li[contains(@class,'MuiAutocomplete-option')])[2]")

	private TestObject testRunExecutorSelector = new TestObject().addProperty("xpath", ConditionType.EQUALS, "//input[@placeholder='Select Executor']")
	
	private def selectAnotherExecutorErrorMsg = {
		String errorMsg -> xpath("//div[@data-testid='create-test-run-header-executor-selector']//p[text()='$errorMsg']")
	}

	private TestObject testRunReleaseSelector = new TestObject().addProperty("xpath", ConditionType.EQUALS, "//input[@placeholder='Select Release Version']")
	private TestObject deselectReleaseVersionButton = xpath("//div[@data-testid='create-test-run-header-release-selector']//button[@title='Clear']")

	private def selectedReleaseVersionValue = {
		String value -> xpath("//input[@placeholder='Select Release Version'][@value='$value']")
	}
	private def noAvailableReleaseVersionMsg = {
		String message -> xpath("//div[contains(@class,'MuiAutocomplete-noOptions')][text()='$message']")
	}

	private def numberOfSelectedTestSuitesLocator = {
		String number -> xpath("//span[@data-testid='create-manual-test-run-header-ts-count'][./text()='$number']")
	}
	private def numberOfSelectedTestCasesLocator = {
		String number -> xpath("//span[@data-testid='create-manual-test-run-header-tc-count'][./text()='$number']")
	}
	private def numberOfSelectedConfigurationsLocator = {
		String number -> xpath("//span[@data-testid='create-manual-test-run-header-configurations-count'][./text()='$number']")
	}

	private def numberOfSelectedTestCasesOnNewTestSuiteLocator = {
		String number -> xpath("//div[@data-testid='selected-test-suites-entity-card']//span[contains(text(),'$number')]")
	}
	
	private TestObject selectedTestSuiteEntityCard = xpath("//div[@data-testid='selected-test-suites-entity-card']")
	private TestObject deleteSelectedTestSuiteEntityCardBtn = xpath("//div[@data-testid='selected-test-suites-entity-card']//button[@data-testid='entity-cards-overview-delete-button']")

	private TestObject selectedConfigurationsEntityCard = xpath("//div[@data-testid='selected-configurations-entity-card']")
	private TestObject deleteSelectedConfigurationsEntityCardBtn = xpath("//div[@data-testid='selected-configurations-entity-card']//button[@data-testid='entity-cards-overview-delete-button']")

	private def emptyTestSuiteConfigErrorMsg = {
		String errorMessageContent -> xpath("//div[@data-testid='create-manual-test-run-setup-form']//p[text()='$errorMessageContent']")
	}

	private def dlgDiscardTitle = {
		String discardDialogTitleContent -> xpath("//div[contains(@class,'MuiDialogTitle-root')][text()='$discardDialogTitleContent']")
	}
	private def dlgDiscardDescription = {
		String discardDialogDescriptionContent -> xpath("//p[contains(@class,'MuiDialogContentText-root')][text()='$discardDialogDescriptionContent']")
	}
	private def dlgDiscardActions = {
		String discardDialogBtn -> xpath("//div[contains(@class,'MuiDialogActions-root')]//button[text()='$discardDialogBtn']")
	}

	private String overLimitOfTestRunNameContent = "Test Run Name with 256 characters Test Run Name with 256 characters Test Run Name with 256 characters Test Run Name with 256 characters Test Run Name with 256 characters Test Run Name with 256 characters Test Run Name with 256 characters Test Run Name with"

	//	Action verify General information
	public NewCreateManualTestRun verifyTestRunNameIsDisplayed() {
		WebUI.verifyElementVisible(testRunNameLabel)
		return this
	}

	public NewCreateManualTestRun inputTestRunName(String name) {
		clearTextAndSendKeysByActions(testRunNameTextField, name)
		return this
	}

	public NewCreateManualTestRun verifyTestRunNameIsAbleToInputFreeTextValue(String testRunName) {
		WebUI.verifyElementVisible(testRunNameTextField)
		clearTextAndSendKeysByActions(testRunNameTextField, testRunName)
		return this
	}

	public NewCreateManualTestRun verifyMaximumLengthOfTestRunNameErrorMessage(String limitOfTestRunNameContent) {
		WebUI.verifyElementText(testRunNameErrorMsg, limitOfTestRunNameContent)
		return this
	}

	public NewCreateManualTestRun verifyErrorMessageIsDisplayedToValidateTestRunNameContentIsRequired(String errorMessageContent) {
		WebUI.verifyElementText(testRunNameErrorMsg, errorMessageContent)
		return this
	}

	public NewCreateManualTestRun verifyTestRunExecutorIsDisplayed() {
		WebUI.verifyElementVisible(testRunExecutorSelector)
		return this
	}

	public NewCreateManualTestRun verifyTestRunReleaseSelectorIsDisplayed() {
		WebUI.verifyElementVisible(testRunReleaseSelector)
		return this
	}

	public NewCreateManualTestRun verifyNumberOfSelectedTestSuitesIsEqual(String numberOfSelectedTestSuites) {
		WebUI.verifyElementVisible(numberOfSelectedTestSuitesLocator(numberOfSelectedTestSuites))
		return this
	}

	public NewCreateManualTestRun verifyNumberOfSelectedTestCasesIsEqual(String numberOfSelectedTestCases) {
		WebUI.verifyElementVisible(numberOfSelectedTestCasesLocator(numberOfSelectedTestCases))
		return this
	}

	public NewCreateManualTestRun verifyNumberOfSelectedConfigurationsIsEqual(String numberOfSelectedConfigurations) {
		WebUI.verifyElementVisible(numberOfSelectedConfigurationsLocator(numberOfSelectedConfigurations))
		return this
	}

	//	Action click on Select Executor, Release Version
	public NewCreateManualTestRun clickSelectExecutor() {
		WebUI.click(testRunExecutorSelector)
		return this
	}

	public NewCreateManualTestRun clickSelectReleaseVersion() {
		WebUI.click(testRunReleaseSelector)
		return this
	}

	// Action to verify Select Release Version
	public NewCreateManualTestRun selectOneReleaseVersion() {
		WebUI.waitForElementVisible(drpFirstOption, 5)
		WebUI.click(drpFirstOption)
		return this
	}

	public NewCreateManualTestRun verifySelectedReleaseVersionIsDisplayed() {
		// Get the value attribute of the input field
		String valueText = WebUI.getAttribute(testRunReleaseSelector, "value")
		WebUI.verifyElementVisible(selectedReleaseVersionValue(valueText))
		return this
	}

	public NewCreateManualTestRun deselectTheSelectedReleaseVersion() {
		WebUI.mouseOver(testRunReleaseSelector)
		WebUI.click(deselectReleaseVersionButton)
		return this
	}

	public NewCreateManualTestRun verifyNoReleaseVersionIsDisplayed() {
		WebUI.verifyElementText(testRunReleaseSelector, "")
		return this
	}

	public NewCreateManualTestRun searchReleaseVersionWithData(String releaseValue) {
		clearTextAndSendKeysByActions(testRunReleaseSelector, releaseValue)
		return this
	}

	public NewCreateManualTestRun verifyReleaseVersionShowMessage(String message) {
		WebUI.verifyElementVisible(noAvailableReleaseVersionMsg(message))
		return this
	}

	//	Action click on Select Test Suites, Configurations, Run Now, Schedule and Cancel
	public NewCreateManualTestRun clickSelectTestSuites() {
		WebUI.click(btn("Select Test Suites"))
		return this
	}

	public NewCreateManualTestRun clickSelectConfigurations() {
		WebUI.click(btn("Select Configurations"))
		return this
	}

	public NewCreateManualTestRun clickRunNowButton() {
		WebUI.click(btn("Run Now"))
		return this
	}

	public NewCreateManualTestRun clickScheduleButton() {
		WebUI.click(btn("Schedule"))
		return this
	}

	public NewCreateManualTestRun clickCancelButton() {
		WebUI.click(btn("Cancel"))
		return this
	}

	public NewCreateManualTestRun verifyRequiredToSelectTestSuitesAndConfigurationsIsDisplayed(String errorMessageContent) {
		WebUI.verifyElementVisible(emptyTestSuiteConfigErrorMsg(errorMessageContent))
		return this
	}

	public NewCreateManualTestRun verifyScheduleButtonIsDisableAsDefault() {
		WebUI.verifyElementNotClickable(btn("Schedule"))
		return this
	}

	//Action verify Select another Executor
	public NewCreateManualTestRun hoverOnLabelExecutor() {
		WebUI.mouseOver(executorLabel)
		return this
	}

	public NewCreateManualTestRun verifyAbleToAssignAnotherExecutor() {
		// Wait for options to show up
		WebUI.waitForElementVisible(drpFirstOption, 5)
		// Select the second option
		WebUI.sendKeys(testRunExecutorSelector, Keys.chord(Keys.ARROW_DOWN))
		WebUI.click(drpSecondOption)
		return this
	}

	public NewCreateManualTestRun verifyErrorMessageAssignYourSelfOrScheduleIsDisplayed(String errorMsg) {
		WebUI.verifyElementVisible(selectAnotherExecutorErrorMsg(errorMsg))
		return this
	}

	public NewCreateManualTestRun verifyErrorMessageAssignYourSelfOrScheduleIsNOTDisplayed(String errorMsg) {
		WebUI.verifyElementNotPresent(selectAnotherExecutorErrorMsg(errorMsg), GlobalVariable.sleepSomeTime)
		return this
	}

	//	Action verify Test Suite Entity Card
	public NewCreateManualTestRun verifySelectedTestSuiteEntityCardIsDisplayed() {
		WebUI.verifyElementVisible(selectedTestSuiteEntityCard)
		return this
	}

	public NewCreateManualTestRun clickDeleteSelectedTestSuiteEntityCardBtn() {
		WebUI.click(deleteSelectedTestSuiteEntityCardBtn)
		return this
	}

	public NewCreateManualTestRun verifySelectedTestSuiteEntityCardIsDisappeared() {
		WebUI.verifyElementNotPresent(selectedTestSuiteEntityCard, GlobalVariable.sleepSomeTime)
		return this
	}

	//	Action verify Configurations Entity Card
	public NewCreateManualTestRun verifySelectedConfigurationsEntityCardIsDisplayed() {
		WebUI.verifyElementVisible(selectedConfigurationsEntityCard)
		return this
	}

	public NewCreateManualTestRun clickDeleteSelectedConfigurationsEntityCard() {
		WebUI.click(deleteSelectedConfigurationsEntityCardBtn)
		return this
	}

	public NewCreateManualTestRun verifySelectConfigurationsEntityCardIsDisappeared() {
		WebUI.verifyElementNotPresent(selectedConfigurationsEntityCard, GlobalVariable.sleepSomeTime)
		return this
	}

	public NewCreateManualTestRun verifyRequiredTestSuiteOrConfigErrorMessage(String errorMessageContent) {
		WebUI.verifyElementVisible(emptyTestSuiteConfigErrorMsg(errorMessageContent))
		return this
	}

	//	Action verify The Discard Dialog
	public NewCreateManualTestRun verifyTheDiscardDialogIsDisplayedWithTitle(String discardDialogTitleContent) {
		WebUI.verifyElementVisible(dlgDiscardTitle(discardDialogTitleContent))
		return this
	}

	public NewCreateManualTestRun verifyTheDiscardDialogIsDisplayedWithDescription(String discardDialogDescriptionContent) {
		WebUI.verifyElementVisible(dlgDiscardDescription(discardDialogDescriptionContent))
		return this
	}

	public NewCreateManualTestRun verifyTheDiscardDialogIsDisplayedWithButton(String discardDialogBtn) {
		WebUI.verifyElementVisible(dlgDiscardActions(discardDialogBtn))
		return this
	}

	public NewCreateManualTestRun clickButtonOnTheDiscardDialog(String discardDialogBtn) {
		WebUI.click(dlgDiscardActions(discardDialogBtn))
		return this
	}

	public NewCreateManualTestRun verifyTheDiscardDialogIsDisappearedWithoutSeeingTitle(String discardDialogTitleContent) {
		WebUI.verifyElementNotPresent(dlgDiscardTitle(discardDialogTitleContent), GlobalVariable.sleepSomeTime)
		return this
	}

	public NewCreateManualTestRun clickOnOpenTestPakButton() {
		WebUI.click(btn("Open TestPak"))
		return this
	}

	public NewCreateManualTestRun clickOnContinueWithTestPakButton() {
		WebUI.click(btn("Continue with TestPak"))
		return this
	}
	
	public NewCreateManualTestRun verifyNumberOfSelectedTestCasesOnNewTestSuiteIsEqual(String numberOfSelectedTestCasesOnNewTestSuite) {
		WebUI.verifyElementVisible(numberOfSelectedTestCasesOnNewTestSuiteLocator(numberOfSelectedTestCasesOnNewTestSuite))
		return this
	}
	
}
