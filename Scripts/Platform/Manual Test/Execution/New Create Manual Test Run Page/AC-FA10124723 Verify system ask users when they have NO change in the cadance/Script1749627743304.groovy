import org.apache.commons.lang.RandomStringUtils

import internal.GlobalVariable
import katalon.constants.platform.manualtest.Message
import katalon.enums.platform.manualtest.Environment
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.executions.ExecutionsPage
import katalon.pages.platform.executions.ScheduleDetail
import katalon.pages.platform.manualtest.EditManualTestRun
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

'Verify that system ask users to confirm when they have NO change in the cadence & the updated information is reflected on Schedule Listing and Detail page accordingly'
String testRunName = "Manual Test Run" + RandomStringUtils.randomNumeric(6)
String editedAllTestRunName = testRunName + " - edit all of recurrings"
String editedOnlyOneTestRunName = testRunName + " - edit one of recurring"

Page.nav(NewCreateManualTestRun).verifyTestRunNameIsAbleToInputFreeTextValue(testRunName)
								.clickSelectTestSuites()
Page.nav(SelectTestSuitesDialog).searchTestSuiteOrTestCaseToAddIntoTestRun("Test Suite is having 1 test case")
								.clickPlusIconToSelectTestSuite()
								.clickSaveBtnOnSelectTestSuitesDialog()
Page.nav(NewCreateManualTestRun).clickSelectConfigurations()
Page.nav(SelectConfigurationsDialog).inputEnv("1", Environment.WIN.value, Environment.WIN.versions[0], Environment.CHROME.value, Environment.CHROME.versions[0])
									.clickSaveBtnOnSelectConfigurationsDialog()
Page.nav(NewCreateManualTestRun).clickScheduleButton()
Page.nav(ScheduleTestRunDialog).selectRecurringOption("EVERY")
								.selectRecurringOptionUnit("Day")
								.selectRecurringEndDate("ON")
								.changeEndDateToBe("Tomorrow")
Page.nav(ScheduleTestRunDialog).clickScheduleButtonOnScheduleDialog()
Page.nav(ExecutionsPage).searchTestRun(testRunName)
						.clickCreatedTestRunName(testRunName)
Page.nav(ScheduleDetail).clickEditScheduleButton()
Page.nav(EditManualTestRun).verifyTestRunNameIsAbleToInputFreeTextValue(editedAllTestRunName) 
							.clickSaveButton()
							.verifyConfirmEditRecurringTestRunDialogIsDisplayWithContent(Message.CONFIRM_HAVING_NO_CHANGE_IN_CADENCE_CONTENT)
							.selectThisAndFollowingTestRunsOption()
							.clickConfirmEditRecurringTestRunButton()
Page.nav(ExecutionsPage).searchTestRun(editedAllTestRunName)
						.verifyNoOfScheduledTestRunIsEqual(editedAllTestRunName, 2)
						.clickTestRun(editedAllTestRunName)
Page.nav(ScheduleDetail).verifyGeneralInformationIsDisplayedRepeatingUntil("Tomorrow")
						.clickEditScheduleButton()
Page.nav(EditManualTestRun).verifyTestRunNameIsAbleToInputFreeTextValue(editedOnlyOneTestRunName)
							.clickSaveButton()
							.verifyConfirmEditRecurringTestRunDialogIsDisplayWithContent(Message.CONFIRM_HAVING_NO_CHANGE_IN_CADENCE_CONTENT)
							.clickConfirmEditRecurringTestRunButton()
Page.nav(ExecutionsPage).searchTestRun(editedOnlyOneTestRunName)
						.verifyNoOfScheduledTestRunIsEqual(editedOnlyOneTestRunName, 1)
						.clickTestRun(editedOnlyOneTestRunName)
Page.nav(ScheduleDetail).verifyGeneralInformationIsDisplayedNoRepeating()
						