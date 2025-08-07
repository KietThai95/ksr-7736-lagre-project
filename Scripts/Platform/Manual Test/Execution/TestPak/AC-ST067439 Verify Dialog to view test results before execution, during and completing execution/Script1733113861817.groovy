import internal.GlobalVariable
import katalon.enums.platform.manualtest.Environment
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.ManualExecutionPage
import katalon.pages.platform.manualtest.TestPak
import katalon.pages.platform.manualtest.TestRunDialog
import katalon.pages.platform.manualtest.ViewTestCaseResultsDialog
import katalon.pages.platform.manualtest.NewCreateManualTestRun
import katalon.pages.platform.manualtest.SelectTestSuitesDialog
import katalon.pages.platform.manualtest.SelectConfigurationsDialog

def environments = [
	[
		"1", Environment.WIN.value, Environment.WIN.versions[0], Environment.CHROME.value, Environment.CHROME.versions[0]]
	]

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

'Verify Run Now button is disable as default'
'Verify when users Run Now with enough information -> Navigate users to TestPak'
String testRunName = "Test Run " + UUID.randomUUID().toString()
Page.nav(NewCreateManualTestRun).verifyTestRunNameIsAbleToInputFreeTextValue(testRunName)
								.clickSelectTestSuites()
Page.nav(SelectTestSuitesDialog).searchTestSuiteOrTestCaseToAddIntoTestRun("Test Suite is having 1 test case")
								.clickPlusIconToSelectTestSuite()
								.clickSaveBtnOnSelectTestSuitesDialog()
Page.nav(NewCreateManualTestRun).clickSelectConfigurations()
Page.nav(SelectConfigurationsDialog).inputEnv("1", Environment.WIN.value, Environment.WIN.versions[0], Environment.CHROME.value, Environment.CHROME.versions[0])
									.clickSaveBtnOnSelectConfigurationsDialog()
Page.nav(NewCreateManualTestRun).clickRunNowButton()

'Enter Test Result for 1st test case'
Page.nav(TestPak).clickEnterResultButton()
				
'Click View Test Case Results'
Page.nav(TestPak).clickViewTestCaseResultsButton()

'Verify Test Case Results Dialog show number of non-ToDo test results equal 0 over the total of test case results in the test run before executing'
'Verify Test Case Results Dialog show number of test case results grouped by status (To Do, Passed, Failed, Blocked, Skipped) and equal 0 before executing'
'Verify Test Case Results Dialog show progress bar'
Page.nav(ViewTestCaseResultsDialog).verifyTotalExecutedTestCasesEqual("0")
									.verifyTotalTestCasesEqual()
									.verifyNoOfToDoTestCasesEqualTotalTestCasesBeforeExecution("TODO")
									.verifyNoOfTestCasesWithStatusEqual("PASSED","0")
									.verifyNoOfTestCasesWithStatusEqual("FAILED","0")
									.verifyNoOfTestCasesWithStatusEqual("BLOCKED","0")
									.verifyNoOfTestCasesWithStatusEqual("SKIPPED","0")
									.verifyProgressBarIsDiplayedWithColorCode("#696969")

'Verify Table of individual environment/test show environment name and number of results by status (To Do, Passed, Failed, Blocked, Skipped)'
'Verify Table of individual environment/test collapse all environments by default'
'Verify when expand 1 environment, expand all test suites under it to show test cases grouped by test suite and their results'
Page.nav(ViewTestCaseResultsDialog).verifyNoOfToDoTestCasesResultInUniqueEnvironmentEqualTotalTestCasesBeforeExecution("TODO")
									.verifyNoOfTestCasesWithStatusInUniqueEnvironmentEqual("PASSED","0")
									.verifyNoOfTestCasesWithStatusInUniqueEnvironmentEqual("FAILED","0")
									.verifyNoOfTestCasesWithStatusInUniqueEnvironmentEqual("BLOCKED","0")
									.verifyNoOfTestCasesWithStatusInUniqueEnvironmentEqual("SKIPPED","0")
									.verifyAlllEnvironmentIsCollapsedByDefault()
									.clickEnvironmentCollapseIcon()
									.verifyAllTestCasesAreExpanded()
									.clickCloseDialogButton()
									
'Verify Test Case Results Dialog show number of executed TCs, Count according TCs status, and Update according Progress bar after updating Test Result for TCs'
'Verify Table of individual environment/test Show according duration of each Env and each TC and Count according TCs status'
Page.nav(TestPak).clickOnTestCaseStatusChip()
				.inputTestCaseResult('PASSED')
				.clickCancelBtnOnDialog()
				.clickViewTestCaseResultsButton()
Page.nav(ViewTestCaseResultsDialog).verifyTotalExecutedTestCasesEqual("1")
									.verifyNoOfTestCasesWithStatusEqual("PASSED","1")
									.verifyProgressBarIsDiplayedWithColorCode("#379b3c")
									.verifyNoOfTestCasesWithStatusInUniqueEnvironmentEqual("PASSED","1")
									.clickCloseDialogButton()
Page.nav(TestPak).clickOnTestCaseStatusChip()
				.inputTestCaseResult('FAILED')
				.clickViewTestCaseResultsButton()
Page.nav(ViewTestCaseResultsDialog).verifyTotalExecutedTestCasesEqual("1")
									.verifyNoOfTestCasesWithStatusEqual("FAILED","1")
									.verifyProgressBarIsDiplayedWithColorCode("#a62917")
									.verifyNoOfTestCasesWithStatusInUniqueEnvironmentEqual("FAILED","1")
									.clickCloseDialogButton()
Page.nav(TestPak).clickOnTestCaseStatusChip()
				.inputTestCaseResult('BLOCKED')
				.clickViewTestCaseResultsButton()
Page.nav(ViewTestCaseResultsDialog).verifyTotalExecutedTestCasesEqual("1")
									.verifyNoOfTestCasesWithStatusEqual("BLOCKED","1")
									.verifyProgressBarIsDiplayedWithColorCode("#ff7e7c")
									.verifyNoOfTestCasesWithStatusInUniqueEnvironmentEqual("BLOCKED","1")
									.clickCloseDialogButton()
Page.nav(TestPak).clickOnTestCaseStatusChip()
				.inputTestCaseResult('SKIPPED')
				.clickViewTestCaseResultsButton()
Page.nav(ViewTestCaseResultsDialog).verifyTotalExecutedTestCasesEqual("1")
									.verifyNoOfTestCasesWithStatusEqual("SKIPPED","1")
									.verifyProgressBarIsDiplayedWithColorCode("#4545bf")
									.verifyNoOfTestCasesWithStatusInUniqueEnvironmentEqual("SKIPPED","1")
									.clickCloseDialogButton()
													