import internal.GlobalVariable
import katalon.enums.platform.manualtest.Environment
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.NewCreateManualTestRun
import katalon.pages.platform.manualtest.SelectConfigurationsDialog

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

'Verify UI and functional of Select Configurations dialog'
Page.nav(NewCreateManualTestRun).clickSelectConfigurations()
Page.nav(SelectConfigurationsDialog).verifySelectConfigurationsDialogIsDisplayed()
								.clickCancelBtnOnSelectConfigurationsDialog()
								.verifySelectConfigurationsDialogIsDisappeared()
Page.nav(NewCreateManualTestRun).verifyNumberOfSelectedConfigurationsIsEqual("0")
								.clickSelectConfigurations()
Page.nav(SelectConfigurationsDialog).inputEnv("1", Environment.WIN.value, Environment.WIN.versions[0], Environment.CHROME.value, Environment.CHROME.versions[0])
								.clickAddNewEnvButton()
								.inputEnv("2", Environment.MAC.value, Environment.MAC.versions[0], Environment.CHROME.value, Environment.CHROME.versions[0])
								.clickSaveBtnOnSelectConfigurationsDialog()
Page.nav(NewCreateManualTestRun).verifySelectedConfigurationsEntityCardIsDisplayed()
								.verifyNumberOfSelectedConfigurationsIsEqual("2")
								.clickDeleteSelectedConfigurationsEntityCard()
								.verifyNumberOfSelectedConfigurationsIsEqual("1")
								.clickDeleteSelectedConfigurationsEntityCard()
								.verifyNumberOfSelectedConfigurationsIsEqual("0")
								.verifySelectConfigurationsEntityCardIsDisappeared()
								