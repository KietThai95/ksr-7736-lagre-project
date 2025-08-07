import org.apache.commons.lang.RandomStringUtils

import internal.GlobalVariable
import katalon.constants.platform.manualtest.Message
import katalon.enums.platform.manualtest.Environment
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.executions.ExecutionsPage
import katalon.pages.platform.manualtest.NewCreateManualTestRun
import katalon.pages.platform.manualtest.ScheduleTestRunDialog
import katalon.pages.platform.manualtest.SelectConfigurationsDialog
import katalon.pages.platform.manualtest.SelectTestSuitesDialog

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inAccount("Katalon - Quality Engineering")
	.withRole(role)
	.inProject("Manual Test Automation 1")
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to New Create Manual Test Run page'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/executions/types/manual/schedules/create"
Page.nav(NewCreateManualTestRun).navigateToUrl(url)

'Verify Schedule Test Run Dialog UI and Functionality'
String testRunName = "Manual Test Run" + RandomStringUtils.randomNumeric(2)
Page.nav(NewCreateManualTestRun).verifyTestRunNameIsAbleToInputFreeTextValue(testRunName)
								.clickSelectTestSuites()
Page.nav(SelectTestSuitesDialog).searchTestSuiteOrTestCaseToAddIntoTestRun("Test Suite is having 1 test case")
								.clickPlusIconToSelectTestSuite()
								.clickSaveBtnOnSelectTestSuitesDialog()
Page.nav(NewCreateManualTestRun).clickSelectConfigurations()
Page.nav(SelectConfigurationsDialog).inputEnv("1", Environment.WIN.value, Environment.WIN.versions[0], Environment.CHROME.value, Environment.CHROME.versions[0])
									.clickSaveBtnOnSelectConfigurationsDialog()
Page.nav(NewCreateManualTestRun).clickScheduleButton()
Page.nav(ScheduleTestRunDialog).verifyScheduleTestRunDialogIsDisplayed()
								.verifyStartDateIsDisplayedTodayAsDefault()
								.changeStartDateToBe("Yesterday")
								.verifyErrorMsgIsDisplayedIfStartDateIsInThePastOrWithinOneHourFromNow(Message.SELECT_INVALID_SCHEDULE_TIME_ERROR_MSG)
								.clickCancelButtonOnScheduleDialog()
								.verifyScheduleTestRunDialogIsDisappeared()
Page.nav(NewCreateManualTestRun).clickScheduleButton()							
Page.nav(ScheduleTestRunDialog).plusMinutesOfStartTimeMoreThanCurrentTime(59)
								.verifyErrorMsgIsDisplayedIfStartDateIsInThePastOrWithinOneHourFromNow(Message.SELECT_INVALID_SCHEDULE_TIME_ERROR_MSG)
								.verifyDefaultOfRecurringOptionIs("DOES_NOT_REPEAT")
								.selectRecurringOption("EVERY")
								.verifyRecurringIsPreFilledOneWeek("1", "Week")
								.inputRecurringNumber("1000")
								.selectRecurringOptionUnit("Day")
								.selectRecurringOptionUnit("Week")
								.selectRecurringOptionUnit("Month")
								.verifyRecurringNumberIsChangedAutomaticallyTo("999")
								.selectRecurringOption("DOES_NOT_REPEAT")
								.reselectRecurringOptionAndClearRecurringNumber("EVERY","0")
								.verifyRecurringNumberAcceptanceIntervalErrorMsgIsDisplayed(Message.RECURRING_ACCEPTANCE_INTERVAL_ERROR_MSG)
								.inputRecurringNumber("999")
								.verifyRecurringNumberAcceptanceIntervalErrorMsgIsNOTDisplayed(Message.RECURRING_ACCEPTANCE_INTERVAL_ERROR_MSG)
								.verifyDefaultOfRecurringEndDateIs("NEVER")
								.selectRecurringEndDate("ON")
								.changeEndDateToBe("Yesterday")
								.verifyRecurringEndDateErrorMsgIsDisplayed(Message.RECURRING_END_DATE_BEFORE_START_DATE_ERROR_MSG)
								.plusMinutesOfStartTimeMoreThanCurrentTime(90)
								.verifyRecurringNumberAcceptanceIntervalErrorMsgIsNOTDisplayed(Message.RECURRING_ACCEPTANCE_INTERVAL_ERROR_MSG)
								.changeEndDateToBe("Tomorrow")
								.verifyRecurringEndDateErrorMsgIsNOTDisplayed(Message.RECURRING_END_DATE_BEFORE_START_DATE_ERROR_MSG)
								.clickScheduleButtonOnScheduleDialog()
Page.nav(ExecutionsPage).searchTestRun(testRunName)
						.verifyListTestRunMatchSearchKeywordDisplayCorrectly(testRunName)
