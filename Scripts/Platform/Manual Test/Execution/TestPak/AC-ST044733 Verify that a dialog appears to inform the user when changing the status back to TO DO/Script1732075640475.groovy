import internal.GlobalVariable
import katalon.enums.platform.manualtest.Environment
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.ManualExecutionPage
import katalon.pages.platform.manualtest.NewCreateManualTestRun
import katalon.pages.platform.manualtest.SelectConfigurationsDialog
import katalon.pages.platform.manualtest.SelectTestSuitesDialog
import katalon.pages.platform.manualtest.TestPak


'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inAccount("G3 Manual Test account")
	.withRole(role)
	.inProject("New Flow")
	.getFirst()
	
'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Manual Execution tab'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/executions/types/manual"
Page.nav(ManualExecutionPage).navigateToUrl(url)

'Click on Enter Test Result button to create Manual Test Run'
Page.nav(ManualExecutionPage).clickCreateButton()

String testRunName = "Test Run " + UUID.randomUUID().toString()

'Input Test Run Name on Create Manual Test Run page'
Page.nav(NewCreateManualTestRun).inputTestRunName(testRunName)
						
'Click Select Test Suites on Create Manual Test Run page'
Page.nav(NewCreateManualTestRun).clickSelectTestSuites()

'Select the 1st test suite & save'
Page.nav(SelectTestSuitesDialog).clickPlusIconToSelectTestSuite()
								.clickSaveBtnOnSelectTestSuitesDialog()

'Click Select Configurations on Create Manual Test Run page'
Page.nav(NewCreateManualTestRun).clickSelectConfigurations()

'Input environment on Select Configuration Dialog'
Page.nav(SelectConfigurationsDialog).inputEnv("1", Environment.WIN.value, Environment.WIN.versions[0], Environment.CHROME.value, Environment.CHROME.versions[0])
	
'Click Add button to add new enviroment'
Page.nav(SelectConfigurationsDialog).clickAddNewEnvButton()

'Input environment on Select Configuration Dialog'
Page.nav(SelectConfigurationsDialog).inputEnv("2", Environment.MAC.value, Environment.MAC.versions[0], Environment.CHROME.value, Environment.CHROME.versions[0])

'Click Save button to save configurations'
Page.nav(SelectConfigurationsDialog).clickSaveBtnOnSelectConfigurationsDialog()

'Click Run Now button on Create Manual Test Run page'
Page.nav(NewCreateManualTestRun).clickRunNowButton()

'Enter Test Result for 1st test case'
Page.nav(TestPak).clickEnterResultButton()

'Click on test case status chip for 1st test case  > PASSED > TO DO'
Page.nav(TestPak).clickOnTestCaseStatusChip()
				.inputTestCaseResult('PASSED')
				.clickOnTestCaseStatusChip()
				.inputTestCaseResult('TO DO')

'Verify Retest This Test Case Dialog appears'
Page.nav(TestPak).verifyRetestThisTestCaseDialog('Passed')

'Click Cancel Button on Dialog'
Page.nav(TestPak).clickCancelBtnOnDialog()

'Change status to TO DO'
Page.nav(TestPak).clickOnTestCaseStatusChip()
				.inputTestCaseResult('TO DO')

'Verify Retest This Test Case Dialog appears'
Page.nav(TestPak).verifyRetestThisTestCaseDialog('Passed')
				
'Click Retest Button on Dialog'
Page.nav(TestPak).clickRetestBtnOnDialog()


'Click on test case status chip for 1st test case > FAILED > TO DO'
Page.nav(TestPak).clickOnTestCaseStatusChip()
				.inputTestCaseResult('FAILED')
				.clickOnTestCaseStatusChip()
				.inputTestCaseResult('TO DO')

'Verify Retest This Test Case Dialog appears'
Page.nav(TestPak).verifyRetestThisTestCaseDialog('Failed')

'Click Retest Button on Dialog'
Page.nav(TestPak).clickRetestBtnOnDialog()


'Click on test case status chip for 1st test case > BLOCKED > TO DO'
Page.nav(TestPak).clickOnTestCaseStatusChip()
				.inputTestCaseResult('BLOCKED')
				.clickOnTestCaseStatusChip()
				.inputTestCaseResult('TO DO')

'Verify Retest This Test Case Dialog appears'
Page.nav(TestPak).verifyRetestThisTestCaseDialog('Blocked')

'Click Retest Button on Dialog'
Page.nav(TestPak).clickRetestBtnOnDialog()


'Click on test case status chip for 1st test case > SKIPPED > TO DO'
Page.nav(TestPak).clickOnTestCaseStatusChip()
				.inputTestCaseResult('SKIPPED')
				.clickOnTestCaseStatusChip()
				.inputTestCaseResult('TO DO')

'Verify Retest This Test Case Dialog appears'
Page.nav(TestPak).verifyRetestThisTestCaseDialog('Skipped')

'Click Retest Button on Dialog'
Page.nav(TestPak).clickRetestBtnOnDialog()
