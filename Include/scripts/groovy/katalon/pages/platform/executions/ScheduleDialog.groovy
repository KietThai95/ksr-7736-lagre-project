package katalon.pages.platform.executions

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class ScheduleDialog extends BasePage<ScheduleDialog> {
	def recurRadioLst = ["Does not repeat", "Every"]

	def endRadioLst = ["Never", "On"]

	def dayOfWeekLst = [
		"MON",
		"TUE",
		"WED",
		"THU",
		"FRI",
		"SAT",
		"SUN"
	]

	// Select
	TestObject selectStartDate = xpath("//*[./*[text()='Start Date']]//input")
	TestObject selectStartTime = xpath("//*[./*[text()='Start Time']]//input")
	TestObject selectRecurrence = xpath("//*[./*[text()='Recurring']]//*[./*[.='Every']]//*[@role='combobox']")

	// Button
	TestObject cancelBtn = xpath("//*[@role='dialog']//button[text()='Cancel']")
	TestObject scheduleBtn = xpath("//*[@role='dialog']//button[text()='Schedule']")
	TestObject xBtn = xpath("//*[@role='dialog']//button[.//*[@data-icon='xmark']]")
	TestObject selectConfigurationsBtn = xpath("//button[text() = 'Select Configurations']")

	def recurRadio = { String option -> xpath("//*[./*[text()='Recurring']]//*[./*[text()='$option']]//input[@type='radio']") }
	def endRadio = { String option -> xpath("//*[./*[text()='End']]//*[./*[text()='$option']]//input[@type='radio']") }

	def dayOfWeekBtn = { String day -> xpath("//*[./*[text()='Recurring']]//button[.='$day']") }

	/* Action */
	// Click
	public ScheduleDialog clickRecurRadioButton(String option) {
		if(!recurRadioLst.toList().contains(option))
			throw new IllegalArgumentException("Recurring option is incorrect")
		WebUI.click(recurRadio(option))
		return this
	}

	public ScheduleDialog clickEndRadioButton(String option) {
		if(!endRadioLst.toList().contains(option))
			throw new IllegalArgumentException("End option is incorrect")
		WebUI.click(endRadio(option))
		return this
	}

	public ScheduleDialog clickRecurrence() {
		WebUI.click(selectRecurrence)
		return this
	}

	public ScheduleDialog clickScheduleButton() {
		WebUI.click(scheduleBtn)
		return this
	}

	public ScheduleDialog clickCancelButton() {
		WebUI.click(cancelBtn)
		return this
	}

	public ScheduleDialog clickSelectConfigurarion() {
		WebUI.click(selectConfigurationsBtn)
		return this
	}

	// Input
	public ScheduleDialog inputStartDate(String date) {
		clearTextAndSendKeysByActions(selectStartDate, date)
		return this
	}

	public ScheduleDialog inputStartTime(String time) {
		WebUI.sendKeys(selectStartTime, time)
		return this
	}

	/* Verification */
	public ScheduleDialog verifyScheduleAutomatedTestRunDisplayed() {
		WebUI.verifyElementVisible(selectStartDate)
		WebUI.verifyElementVisible(selectStartTime)
		WebUI.verifyElementVisible(text("Recurring"))
		WebUI.verifyElementVisible(text("End"))
		WebUI.verifyElementClickable(xBtn)
		WebUI.verifyElementClickable(scheduleBtn)
		WebUI.verifyElementClickable(cancelBtn)
		return this
	}

	public ScheduleDialog verifyRecurRadioButtonClickable() {
		for (ele in recurRadioLst) {
			WebUI.verifyElementClickable(recurRadio(ele))
		}
		return this
	}

	public ScheduleDialog verifyEndRadioButtonNotClickable() {
		for (ele in endRadioLst) {
			WebUI.verifyElementNotClickable(endRadio(ele))
		}
		return this
	}

	public ScheduleDialog verifyEndRadioButtonClickable() {
		for (ele in endRadioLst) {
			WebUI.verifyElementClickable(endRadio(ele))
		}
		return this
	}

	public ScheduleDialog verifyDayOfWeekClickable() {
		for (ele in dayOfWeekLst) {
			WebUI.verifyElementClickable(dayOfWeekBtn(ele))
		}
		return this
	}

	public ScheduleDialog verifyDayOfWeekNotClickable() {
		for (ele in dayOfWeekLst) {
			WebUI.verifyElementClickable(dayOfWeekBtn(ele))
		}
		return this
	}
}
