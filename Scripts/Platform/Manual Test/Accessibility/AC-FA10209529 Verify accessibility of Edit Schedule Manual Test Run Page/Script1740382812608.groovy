import org.apache.commons.lang.RandomStringUtils

import internal.GlobalVariable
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
import katalon.fw.lib.BasePage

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

'Verify accessibility of Edit Schedule Test Run page'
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
Page.nav(ScheduleTestRunDialog).clickScheduleButtonOnScheduleDialog()
Page.nav(ExecutionsPage).searchTestRun(testRunName)
						.verifyListTestRunMatchSearchKeywordDisplayCorrectly(testRunName)
						.clickCreatedTestRunName(testRunName)
Page.nav(ScheduleDetail).clickEditScheduleButton()
Page.nav(EditManualTestRun).checkAccessibility()