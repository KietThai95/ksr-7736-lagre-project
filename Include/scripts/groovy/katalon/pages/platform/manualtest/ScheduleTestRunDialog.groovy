package katalon.pages.platform.manualtest
import java.text.SimpleDateFormat

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.fw.lib.BasePage
import katalon.utilities.DateTimeUtility

public class ScheduleTestRunDialog extends BasePage<ScheduleTestRunDialog>{
	private TestObject scheduleTestRunDialog = xpath("//div[@data-testid='schedule-test-run-dialog']//div[contains(@class,'MuiPaper-root')]")
	private TestObject scheduleTestRunStartDateLocator = xpath("//input[@data-testid='schedule-start-date-date-picker']")
	private TestObject scheduleTestRunStartTimeLocator = xpath("//input[@data-testid='schedule-start-date-time-picker']")
	private TestObject cancelButtonOnScheduleDialogLocator = xpath("//div[contains(@class,'MuiDialogActions-root')]//button[contains(@class,'MuiButtonBase-root')][text()='Cancel']")
	private TestObject recurringIntervalNumber = xpath("//input[@data-testid='schedule-recurring-interval']")
	private TestObject recurringIntervalUnit = xpath("//div[@data-testid='schedule-recurring-interval-unit']//div[contains(@class,'MuiSelect-select')]")
	private TestObject scheduleTestRunEndDateLocator = xpath("//input[@data-testid='schedule-end-date-date-picker']")
	private TestObject scheduleButtonOnScheduleDialogLocator = xpath("//button[@data-testid='schedule-dialog-button']")
	
	private def scheduleTestRunStartDateValue = {String startDateValue -> xpath("//input[@data-testid='schedule-start-date-date-picker'][@value='$startDateValue']")}
	private def scheduleTestRunStartTimeValue = {String startTimeValue -> xpath("//input[@data-testid='schedule-start-date-time-picker'][@value='$startTimeValue']")}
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
	
	public ScheduleTestRunDialog verifyScheduleTestRunDialogIsDisplayed() {
		WebUI.verifyElementVisible(scheduleTestRunDialog)
		return this
	}

	public ScheduleTestRunDialog verifyScheduleTestRunDialogIsDisappeared() {
		WebUI.verifyElementNotPresent(scheduleTestRunDialog, GlobalVariable.sleepSomeTime)
		return this
	}
	
	public ScheduleTestRunDialog verifyStartDateIsDisplayedTodayAsDefault() {		
		String currentDate = DateTimeUtility.getCurrentDateTime("dd/MM/yyyy")
		WebUI.verifyElementVisible(scheduleTestRunStartDateValue(currentDate))
		return this
	}

	public ScheduleTestRunDialog changeStartDateToBe(String startDateValue) {
		String startDate
		switch(startDateValue) {
			case "Yesterday":
				startDate = DateTimeUtility.plusDays(-1, "dd/MM/yyyy")
				break
			case "Today":
				startDate = DateTimeUtility.plusDays(0, "dd/MM/yyyy")
				break
			case "Tomorrow":
				startDate = DateTimeUtility.plusDays(1, "dd/MM/yyyy")
				break
			default:
				throw new IllegalArgumentException("Invalid option: " + startDate)
		}
		clearTextWithBackSpaceAndSendKeys(scheduleTestRunStartDateLocator, startDate)
		WebUI.verifyElementVisible(scheduleTestRunStartDateValue(startDate))
		return this
	}

	public ScheduleTestRunDialog plusMinutesOfStartTimeMoreThanCurrentTime(int minutes) {
		String adjustedStartTime = DateTimeUtility.plusMinutes(minutes, "HH:mm")
		clearTextWithBackSpaceAndSendKeys(scheduleTestRunStartTimeLocator, adjustedStartTime)
		return this
	}

	public ScheduleTestRunDialog verifyErrorMsgIsDisplayedIfStartDateIsInThePastOrWithinOneHourFromNow(String invalidScheduleDateTimeErrMsg) {
		WebUI.verifyElementVisible(scheduleTestRunStartTimeErrorMsg(invalidScheduleDateTimeErrMsg))
		return this
	}

	public ScheduleTestRunDialog verifyDefaultOfRecurringOptionIs(String recurringOption) {
		WebUI.verifyElementChecked(scheduleTestRunDefaultRecurringOption(recurringOption), 30)
		return this
	}

	public ScheduleTestRunDialog selectRecurringOptionUnit(String optionUnitValue) {
		WebUI.click(recurringIntervalUnit)
		WebUI.click(recurringOptionUnitValue(optionUnitValue))
		return this
	}
	
	public ScheduleTestRunDialog selectRecurringOption(String recurringOption) {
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
	
	public ScheduleTestRunDialog verifyRecurringIsPreFilledOneWeek(String expectedRecurringIntervalNumber, String expectedRecurringIntervalUnit) {
		String actualRecurringIntervalNumber = WebUI.getAttribute(recurringIntervalNumber, 'value')
		WebUI.verifyMatch(actualRecurringIntervalNumber, expectedRecurringIntervalNumber, false)
		String actualRecurringIntervalUnit = WebUI.getText(recurringIntervalUnit)
		WebUI.verifyMatch(actualRecurringIntervalUnit, expectedRecurringIntervalUnit, false)	
		return this
	}

	public ScheduleTestRunDialog inputRecurringNumber(String recurringNumber) {
		clearTextWithBackSpaceAndSendKeys(recurringIntervalNumber, recurringNumber)
		return this
	}
	
	public ScheduleTestRunDialog reselectRecurringOptionAndClearRecurringNumber(String recurringOption, String recurringNumber) {
		WebUI.click(scheduleTestRunCustomRecurringOption(recurringOption))
		clearTextWithBackSpaceAndSendKeys(recurringIntervalNumber, recurringNumber)
		return this
	}
	
	public ScheduleTestRunDialog verifyRecurringNumberIsChangedAutomaticallyTo(String expectedRecurringNumber) {
		String actualRecurringNumber = WebUI.getAttribute(recurringIntervalNumber, 'value')
		WebUI.verifyMatch(actualRecurringNumber, expectedRecurringNumber, false)
		return this
	}

	public ScheduleTestRunDialog verifyRecurringNumberAcceptanceIntervalErrorMsgIsDisplayed(String recurringErrorMsg) {
		WebUI.verifyElementVisible(recurringNumberAcceptanceIntervalErrorMsg(recurringErrorMsg))
		return this
	}

	public ScheduleTestRunDialog verifyRecurringNumberAcceptanceIntervalErrorMsgIsNOTDisplayed(String recurringErrorMsg) {
		WebUI.verifyTextNotPresent(recurringErrorMsg, false)
		return this
	}

	public ScheduleTestRunDialog verifyDefaultOfRecurringEndDateIs(String defaultEndDate) {
		WebUI.verifyElementChecked(recurringDefaultEndDate(defaultEndDate), 30)
		return this
	}

	public ScheduleTestRunDialog selectRecurringEndDate(String recurringEndDate) {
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

	public ScheduleTestRunDialog changeEndDateToBe(String endDateValue) {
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
	
	public ScheduleTestRunDialog verifyRecurringEndDateErrorMsgIsDisplayed(String endDateErrorMsg) {
		WebUI.verifyElementVisible(recurringEndDateErrorMsg(endDateErrorMsg))
		return this
	}

	public ScheduleTestRunDialog verifyRecurringEndDateErrorMsgIsNOTDisplayed(String endDateErrorMsg) {
		WebUI.verifyTextNotPresent(endDateErrorMsg, false)
		return this
	}

	public ScheduleTestRunDialog clickCancelButtonOnScheduleDialog() {
		WebUI.click(cancelButtonOnScheduleDialogLocator)
		return this
	}
	
	public ScheduleTestRunDialog clickScheduleButtonOnScheduleDialog() {
		WebUI.click(scheduleButtonOnScheduleDialogLocator)
		return this
	}
}
