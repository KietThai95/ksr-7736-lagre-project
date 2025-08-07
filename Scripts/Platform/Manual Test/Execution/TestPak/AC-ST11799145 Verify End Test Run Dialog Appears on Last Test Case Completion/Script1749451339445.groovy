import internal.GlobalVariable
import katalon.enums.platform.manualtest.Environment
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.NewCreateManualTestRun
import katalon.pages.platform.manualtest.SelectConfigurationsDialog
import katalon.pages.platform.manualtest.SelectTestSuitesDialog
import katalon.pages.platform.manualtest.TestPak
import katalon.constants.platform.manualtest.Message
import katalon.pages.platform.manualtest.ExecutionPage
import katalon.pages.platform.common.Dialog

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
						.getCredentials()
						.withRole("Owner")
						.inProject("Quality Engineers")
						.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to New Create Manual Test Run page'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/executions/types/manual/schedules/create"
Page.nav(NewCreateManualTestRun).navigateToUrl(url)

'Verify End Test Run Dialog Appears on Last Test Case Completion'
String testRunName1 = "Test Run " + UUID.randomUUID().toString()
Page.nav(NewCreateManualTestRun).verifyTestRunNameIsAbleToInputFreeTextValue(testRunName1)
								.clickSelectTestSuites()
Page.nav(SelectTestSuitesDialog).searchTestSuiteOrTestCaseToAddIntoTestRun("Test Suite is having 1 test case")
								.clickPlusIconToSelectTestSuite()
								.clickSaveBtnOnSelectTestSuitesDialog()
Page.nav(NewCreateManualTestRun).clickSelectConfigurations()
Page.nav(SelectConfigurationsDialog).inputEnv("1", Environment.WIN.value, Environment.WIN.versions[0], Environment.CHROME.value, Environment.CHROME.versions[0])
									.clickSaveBtnOnSelectConfigurationsDialog()
Page.nav(NewCreateManualTestRun).clickRunNowButton()
Page.nav(TestPak).clickEnterResultButton()
				.clickOnTestCaseStatusChip()
				.inputTestCaseResult('PASSED')

Page.nav(Dialog).verifyDialogContainsTitle(Message.END_TEST_RUN_TITLE)
				.verifyDialogContainsContent(Message.END_TEST_RUN_CONTENT)				
Page.nav(TestPak).clickCancelBtnOnDialog()
				.verifyEndTestRunDialogIsDisappeared()
				
String testRunName2 = "Test Run " + UUID.randomUUID().toString()
Page.nav(NewCreateManualTestRun).navigateToUrl(url)
				.verifyTestRunNameIsAbleToInputFreeTextValue(testRunName2)
				.clickSelectTestSuites()
Page.nav(SelectTestSuitesDialog).searchTestSuiteOrTestCaseToAddIntoTestRun("Test Suite is having 1 test case")
				.clickPlusIconToSelectTestSuite()
				.clickSaveBtnOnSelectTestSuitesDialog()
Page.nav(NewCreateManualTestRun).clickSelectConfigurations()
Page.nav(SelectConfigurationsDialog).inputEnv("1", Environment.WIN.value, Environment.WIN.versions[0], Environment.CHROME.value, Environment.CHROME.versions[0])
					.clickSaveBtnOnSelectConfigurationsDialog()
Page.nav(NewCreateManualTestRun).clickRunNowButton()
Page.nav(TestPak).clickEnterResultButton()
				.clickOnTestCaseStatusChip()
				.inputTestCaseResult('PASSED')
				.clickEndBtnOnEndTestRunDialog()
Page.nav(ExecutionPage).verifySnackbarPresent(Message.TEST_RUN_SUCCESS_MESSAGE)
						.verifyTestRunPresent(testRunName2)