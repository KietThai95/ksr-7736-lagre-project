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

def environments = [
	["1", Environment.WIN.value, Environment.WIN.versions[0], Environment.CHROME.value, Environment.CHROME.versions[0]],
	["2", Environment.MAC.value, Environment.MAC.versions[1], Environment.SAFARI.value, Environment.SAFARI.versions[0]],
	["3", Environment.MAC.value, Environment.MAC.versions[2], Environment.EDGE.value, Environment.EDGE.versions[0]],
	["4", Environment.WIN.value, Environment.WIN.versions[0], Environment.FIREFOX.value, Environment.FIREFOX.versions[1]],
	["5", Environment.WIN.value, Environment.WIN.versions[0], Environment.FIREFOX.value, Environment.FIREFOX.versions[2]]
]

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
   .getCredentials()
   .inAccount("G3 Manual Test account")
   .withRole(role)
   .inProject("New Flow 1")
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
for (env in environments) {
	'Input environment details into the dialog'
	Page.nav(SelectConfigurationsDialog).inputEnv(env[0], env[1], env[2], env[3], env[4])

	'Click Add button to add new enviroment'
	Page.nav(SelectConfigurationsDialog).clickAddNewEnvButton()
}

'Input environment on Select Configuration Dialog'
Page.nav(SelectConfigurationsDialog).inputEnv("6", Environment.MAC.value, Environment.MAC.versions[0], Environment.CHROME.value, Environment.CHROME.versions[0])

'Click Save button to save configurations'
Page.nav(SelectConfigurationsDialog).clickSaveBtnOnSelectConfigurationsDialog()

'Click Run Now button on Create Manual Test Run page'
Page.nav(NewCreateManualTestRun).clickRunNowButton()

'Close Navigation Warning Banner'
Page.nav(TestPak).closeNavigationWarningBanner()

'Click Enter Test Result Button'
Page.nav(TestPak).clickEnterResultButton()
				.sleepALittleTime()
				
'Click Next button to move to next test case'
Page.nav(TestPak).clickNextButton()

'Verify Confirm to Skip This Test Case Dialog appears'
Page.nav(TestPak).verifyConfirmToSkipThisTestCaseDialog()

'Click Confirm Button on Dialog'
Page.nav(TestPak).clickConfirmBtnOnDialog()

'Click Previous button to back to previous test case'
Page.nav(TestPak).clickPreviousButton()

'Click Confirm Button on Dialog'
Page.nav(TestPak).clickConfirmBtnOnDialog()

'Verify test case result marked as Skipped'
Page.nav(TestPak).verifyTestCaseResult('SKIPPED')

