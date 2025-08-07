package katalon.pages.platform.manualtest
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.fw.lib.BasePage
import katalon.utilities.DateTimeUtility

public class EditManualTestRun extends BasePage<EditManualTestRun>{
	private TestObject testRunNameTextField = xpath("//div[@data-testid='create-manual-test-run-setup-form']//input[@data-testid='create-manual-test-run-header-name']")
	private TestObject testRunNameErrorMsg = xpath("//p[contains(@class,'Mui-error')]")

	private TestObject testRunExecutorSelector = xpath("//div[@data-testid='create-test-run-header-executor-selector']")
	private TestObject testRunReleaseSelector = xpath("//div[@data-testid='create-test-run-header-release-selector']")
	
	private def numberOfSelectedTestSuitesLocator = {String number -> xpath("//span[@data-testid='create-manual-test-run-header-ts-count'][./text()='$number']")}
	private def numberOfSelectedTestCasesLocator = {String number -> xpath("//span[@data-testid='create-manual-test-run-header-tc-count'][./text()='$number']")}
	private def numberOfSelectedConfigurationsLocator = {String number -> xpath("//span[@data-testid='create-manual-test-run-header-configurations-count'][./text()='$number']")}

	private TestObject selectedTestSuiteEntityCard = xpath("//div[@data-testid='selected-test-suites-entity-card']")
	private TestObject deleteSelectedTestSuiteEntityCardBtn = xpath("//div[@data-testid='selected-test-suites-entity-card']//button[@data-testid='entity-cards-overview-delete-button']")

	private TestObject selectedConfigurationsEntityCard = xpath("//div[@data-testid='selected-configurations-entity-card']")
	private TestObject deleteSelectedConfigurationsEntityCardBtn = xpath("//div[@data-testid='selected-configurations-entity-card']//button[@data-testid='entity-cards-overview-delete-button']")

	private def emptyTestSuiteConfigErrorMsg = {String errorMessageContent -> xpath("//div[@data-testid='create-manual-test-run-setup-form']//p[text()='$errorMessageContent']")}

	private def discardDialogTitle = {String discardDialogTitleContent -> xpath("//div[contains(@class,'MuiDialogTitle-root')][text()='$discardDialogTitleContent']")}
	private def discardDialogDescription = {String discardDialogDescriptionContent -> xpath("//p[contains(@class,'MuiDialogContentText-root')][text()='$discardDialogDescriptionContent']")}
	private def discardDialogActions = {String discardDialogBtn -> xpath("//div[contains(@class,'MuiDialogActions-root')]//button[text()='$discardDialogBtn']")}

	private TestObject scheduleTestRunStartDateLocator = xpath("//input[@data-testid='schedule-start-date-date-picker']")
	private TestObject scheduleTestRunStartTimeLocator = xpath("//input[@data-testid='schedule-start-date-time-picker']")
	private TestObject scheduleTestRunEndDateLocator = xpath("//input[@data-testid='schedule-end-date-date-picker']")
	
	private TestObject recurringIntervalNumber = xpath("//input[@data-testid='schedule-recurring-interval']")
	private TestObject recurringIntervalUnit = xpath("//div[@data-testid='schedule-recurring-interval-unit']//div[contains(@class,'MuiSelect-select')]")
	
	private def scheduleTestRunStartTimeErrorMsg = {String startTimeErrorMsg -> xpath("//p[contains(@class,'MuiFormHelperText-root')][text()='$startTimeErrorMsg']")}
	private def scheduleTestRunDefaultRecurringOption = {String recurringOptionValue -> xpath("//span[@data-testid='schedule-non-recurring-radio-button']//input[@value='$recurringOptionValue']")}
	private def scheduleTestRunCustomRecurringOption = {String recurringOptionValue -> xpath("//span[@data-testid='schedule-recurring-radio-button']//input[@value='$recurringOptionValue']")}
	private def recurringOptionUnitValue = {String optionUnitValue -> xpath("//li[@data-testid='schedule-recurring-interval-unit-menu-item'][@data-value='$optionUnitValue']")}
	private def recurringNumberAcceptanceIntervalErrorMsg = {String acceptanceIntervalErrorMsg -> xpath("//p[contains(@class,'MuiFormHelperText-root')][text()='$acceptanceIntervalErrorMsg']")}
	private def recurringDefaultEndDate = {String defaultEndDate -> xpath("//span[@data-testid='schedule-disable-end-date-radio-button']//input[@value='$defaultEndDate']")}
	private def scheduleTestRunDefaultRecurringEndDate = {String recurringDefaultEndDateValue -> xpath("//span[@data-testid='schedule-disable-end-date-radio-button']//input[@value='$recurringDefaultEndDateValue']")}
	private def scheduleTestRunCustomRecurringEndDate = {String recurringCustomEndDateValue -> xpath("//span[@data-testid='schedule-enable-end-date-radio-button']//input[@value='$recurringCustomEndDateValue']")}
	private def scheduleTestRunEndDateValue = {String endDateValue -> xpath("//input[@data-testid='schedule-end-date-date-picker'][@value='$endDateValue']")}
	private def recurringEndDateErrorMsg = {String endDateErrorMsg -> xpath("//p[contains(@class,'MuiFormHelperText-root')][text()='$endDateErrorMsg']")}
	
	private TestObject cancelDialogButton = xpath("//button[@data-testid='manage-test-run-cancel-confirm-button']")
	
	private def confirmEditRecurringTestRunDialogContent = {String confirmDialogContent -> xpath("//div[@data-testid='confirm-edit-recurring-test-run-dialog']//span[text()='$confirmDialogContent']")}
	private TestObject cancelEditRecurringTestRunButton = xpath("//button[@data-testid='confirm-edit-recurring-test-run-dialog-cancel-button']")
	private TestObject confirmEditRecurringTestRunButton = xpath("//button[@data-testid='confirm-edit-recurring-test-run-dialog-confirm-button']")
	private TestObject thisAndFutureTestRunsRadioButton = xpath("//span[@data-testid='this-and-future-test-runs-radio-button']")
	
	public EditManualTestRun inputTestRunName(String name) {
		clearTextAndSendKeysByActions(testRunNameTextField, name)
		return this
	}

	public EditManualTestRun verifyTestRunNameIsAbleToInputFreeTextValue(String testRunName) {
		WebUI.verifyElementVisible(testRunNameTextField)
		clearTextAndSendKeysByActions(testRunNameTextField, testRunName)
		return this
	}

	public EditManualTestRun verifyMaximumLengthOfTestRunNameErrorMessage(String limitOfTestRunNameContent) {
		WebUI.verifyElementText(testRunNameErrorMsg, limitOfTestRunNameContent)
		return this
	}

	public EditManualTestRun verifyErrorMessageIsDisplayedToValidateTestRunNameContentIsRequired(String errorMessageContent) {
		WebUI.verifyElementText(testRunNameErrorMsg, errorMessageContent)
		return this
	}
	
	public EditManualTestRun verifyTestRunExecutorIsDisplayed() {
		WebUI.verifyElementVisible(testRunExecutorSelector)
		return this
	}

	public EditManualTestRun verifyTestRunReleaseSelectorIsDisplayed() {
		WebUI.verifyElementVisible(testRunReleaseSelector)
		return this
	}

	public EditManualTestRun verifyNumberOfSelectedTestSuitesIsEqual(String numberOfSelectedTestSuites) {
		WebUI.verifyElementVisible(numberOfSelectedTestSuitesLocator(numberOfSelectedTestSuites))
		return this
	}

	public EditManualTestRun verifyNumberOfSelectedTestCasesIsEqual(String numberOfSelectedTestCases) {
		WebUI.verifyElementVisible(numberOfSelectedTestCasesLocator(numberOfSelectedTestCases))
		return this
	}

	public EditManualTestRun verifyNumberOfSelectedConfigurationsIsEqual(String numberOfSelectedConfigurations) {
		WebUI.verifyElementVisible(numberOfSelectedConfigurationsLocator(numberOfSelectedConfigurations))
		return this
	}

	//	Action click on Select Test Suites, Configurations, Run Now, Schedule and Cancel
	public EditManualTestRun clickSelectTestSuites() {
		WebUI.click(btn("Select Test Suites"))
		return this
	}

	public EditManualTestRun clickSelectConfigurations() {
		WebUI.click(btn("Select Configurations"))
		return this
	}

	public EditManualTestRun clickSaveButton() {
		WebUI.click(btn("Save"))
		return this
	}

	public EditManualTestRun clickCancelButton() {
		WebUI.click(btn("Cancel"))
		return this
	}

	public EditManualTestRun clickCancelButtonOnCancelDialog() {
		WebUI.click(cancelDialogButton)
		return this
	}
	
	//	Action on Test Suite Entity Card
	public EditManualTestRun clickDeleteSelectedTestSuiteEntityCardBtn() {
		WebUI.click(deleteSelectedTestSuiteEntityCardBtn)
		return this
	}
	
	public EditManualTestRun verifyRequiredToSelectTestSuitesAndConfigurationsIsDisplayed(String errorMessageContent) {
		WebUI.verifyElementVisible(emptyTestSuiteConfigErrorMsg(errorMessageContent))
		return this
	}
	
	//	Action on Configurations Entity Card
	public EditManualTestRun clickDeleteSelectedConfigurationsEntityCard() {
		WebUI.click(deleteSelectedConfigurationsEntityCardBtn)
		return this
	}

	public EditManualTestRun verifyRequiredTestSuiteOrConfigErrorMessage(String errorMessageContent) {
		WebUI.verifyElementVisible(emptyTestSuiteConfigErrorMsg(errorMessageContent))
		return this
	}

	//	Action verify The Discard Dialog
	public EditManualTestRun verifyTheDiscardDialogIsDisplayedWithTitle(String discardDialogTitleContent) {
		WebUI.verifyElementVisible(discardDialogTitle(discardDialogTitleContent))
		return this
	}

	public EditManualTestRun verifyTheDiscardDialogIsDisplayedWithDescription(String discardDialogDescriptionContent) {
		WebUI.verifyElementVisible(discardDialogDescription(discardDialogDescriptionContent))
		return this
	}

	public EditManualTestRun verifyTheDiscardDialogIsDisplayedWithButton(String discardDialogBtn) {
		WebUI.verifyElementVisible(discardDialogActions(discardDialogBtn))
		return this
	}

	public EditManualTestRun clickButtonOnTheDiscardDialog(String discardDialogBtn) {
		WebUI.click(discardDialogActions(discardDialogBtn))
		return this
	}

	public EditManualTestRun verifyTheDiscardDialogIsDisappearedWithoutSeeingTitle(String discardDialogTitleContent) {
		WebUI.verifyElementNotPresent(discardDialogTitle(discardDialogTitleContent), GlobalVariable.sleepSomeTime)
		return this
	}
	// Action to verify Schedule detail
	public EditManualTestRun plusMinutesOfStartTimeMoreThanCurrentTime(int minutes) {
		String adjustedStartTime = DateTimeUtility.plusMinutes(minutes, "HH:mm")
		clearTextWithBackSpaceAndSendKeys(scheduleTestRunStartTimeLocator, adjustedStartTime)
		return this
	}

	public EditManualTestRun verifyErrorMsgIsDisplayedIfStartDateIsInThePastOrWithinOneHourFromNow(String invalidScheduleDateTimeErrMsg) {
		WebUI.verifyElementVisible(scheduleTestRunStartTimeErrorMsg(invalidScheduleDateTimeErrMsg))
		return this
	}
	public EditManualTestRun verifyDefaultOfRecurringOptionIs(String recurringOption) {
		WebUI.verifyElementChecked(scheduleTestRunDefaultRecurringOption(recurringOption), 30)
		return this
	}

	public EditManualTestRun selectRecurringOptionUnit(String optionUnitValue) {
		WebUI.click(recurringIntervalUnit)
		WebUI.click(recurringOptionUnitValue(optionUnitValue))
		return this
	}
	
	public EditManualTestRun selectRecurringOption(String recurringOption) {
		switch(recurringOption) {
			case "DOES_NOT_REPEAT":
				WebUI.click(scheduleTestRunDefaultRecurringOption(recurringOption))
				break
			case "EVERY":
				WebUI.click(scheduleTestRunCustomRecurringOption(recurringOption))
				break
			default:
				throw new IllegalArgumentException("Invalid option: " + recurringOption)
		}
		return this
	}
	
	public EditManualTestRun verifyRecurringIsPreFilledOneWeek(String expectedRecurringIntervalNumber, String expectedRecurringIntervalUnit) {
		String actualRecurringIntervalNumber = WebUI.getAttribute(recurringIntervalNumber, 'value')
		WebUI.verifyMatch(actualRecurringIntervalNumber, expectedRecurringIntervalNumber, false)
		String actualRecurringIntervalUnit = WebUI.getText(recurringIntervalUnit)
		WebUI.verifyMatch(actualRecurringIntervalUnit, expectedRecurringIntervalUnit, false)
		return this
	}

	public EditManualTestRun inputRecurringNumber(String recurringNumber) {
		clearTextWithBackSpaceAndSendKeys(recurringIntervalNumber, recurringNumber)
		return this
	}
	
	public EditManualTestRun reselectRecurringOptionAndClearRecurringNumber(String recurringOption, String recurringNumber) {
		WebUI.click(scheduleTestRunCustomRecurringOption(recurringOption))
		clearTextWithBackSpaceAndSendKeys(recurringIntervalNumber, recurringNumber)
		return this
	}
	
	public EditManualTestRun verifyRecurringNumberIsChangedAutomaticallyTo(String expectedRecurringNumber) {
		String actualRecurringNumber = WebUI.getAttribute(recurringIntervalNumber, 'value')
		WebUI.verifyMatch(actualRecurringNumber, expectedRecurringNumber, false)
		return this
	}

	public EditManualTestRun verifyRecurringNumberAcceptanceIntervalErrorMsgIsDisplayed(String recurringErrorMsg) {
		WebUI.verifyElementVisible(recurringNumberAcceptanceIntervalErrorMsg(recurringErrorMsg))
		return this
	}

	public EditManualTestRun verifyRecurringNumberAcceptanceIntervalErrorMsgIsNOTDisplayed(String recurringErrorMsg) {
		WebUI.verifyTextNotPresent(recurringErrorMsg, false)
		return this
	}

	public EditManualTestRun verifyDefaultOfRecurringEndDateIs(String defaultEndDate) {
		WebUI.verifyElementChecked(recurringDefaultEndDate(defaultEndDate), 30)
		return this
	}

	public EditManualTestRun selectRecurringEndDate(String recurringEndDate) {
		switch(recurringEndDate) {
			case "NEVER":
				WebUI.click(scheduleTestRunDefaultRecurringEndDate(recurringEndDate))
				break
			case "ON":
				WebUI.click(scheduleTestRunCustomRecurringEndDate(recurringEndDate))
				break
			default:
				throw new IllegalArgumentException("Invalid option: " + recurringEndDate)
		}
		return this
	}

	public EditManualTestRun changeEndDateToBe(String endDateValue) {
		String endDate
		switch(endDateValue) {
			case "Yesterday":
				endDate = DateTimeUtility.plusDays(-1, "dd/MM/yyyy")
				break
			case "Today":
				endDate = DateTimeUtility.plusDays(0, "dd/MM/yyyy")
				break
			case "Tomorrow":
				endDate = DateTimeUtility.plusDays(1, "dd/MM/yyyy")
				break
			default:
				throw new IllegalArgumentException("Invalid option: " + endDate)
		}
		clearTextWithBackSpaceAndSendKeys(scheduleTestRunEndDateLocator, endDate)
		WebUI.verifyElementVisible(scheduleTestRunEndDateValue(endDate))
		return this
	}
	
	public EditManualTestRun verifyRecurringEndDateErrorMsgIsDisplayed(String endDateErrorMsg) {
		WebUI.verifyElementVisible(recurringEndDateErrorMsg(endDateErrorMsg))
		return this
	}

	public EditManualTestRun verifyRecurringEndDateErrorMsgIsNOTDisplayed(String endDateErrorMsg) {
		WebUI.verifyTextNotPresent(endDateErrorMsg, false)
		return this
	}

	//Action to verify confirmation dialog
	public EditManualTestRun verifyConfirmEditRecurringTestRunDialogIsDisplayWithContent(String content) {
		WebUI.verifyElementVisible(confirmEditRecurringTestRunDialogContent(content))
		return this
	}
	
	public EditManualTestRun clickCancelEditRecurringTestRunButton() {
		WebUI.click(cancelEditRecurringTestRunButton)
		return this
	}
	
	public EditManualTestRun clickConfirmEditRecurringTestRunButton() {
		WebUI.click(confirmEditRecurringTestRunButton)
		return this
	}
	
	public EditManualTestRun selectThisAndFollowingTestRunsOption() {
		WebUI.click(thisAndFutureTestRunsRadioButton)
		return this
	}
}
