import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.NewCreateManualTestRun
import katalon.pages.platform.manualtest.SelectTestSuitesDialog
import katalon.constants.platform.manualtest.Message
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

'Verify UI and functional of Select Test Suites dialog'
Page.nav(NewCreateManualTestRun).clickSelectTestSuites()
Page.nav(SelectTestSuitesDialog).verifySelectTestSuitesDialogIsDisplayed()
								.verifyKatalonCloudIsDisplayedOnTestSuiteTreeViewByDefault()
								.verifyFirstAvailableTestSuiteIsDisplayed()
								.verifyGotoTestSuiteBtnIsDisplayed()
								.clickPlusIconToSelectTestSuite()
								.verifySelectedTestSuiteIsDisplayedOnRightPanel()
								.clickMinusIconToDeselectTestSuite()
								.verifyMessageEmptyDataIsDisplayed(Message.HAVE_NO_TEST_SELECTED_MSG)
								.clickCancelBtnOnSelectTestSuitesDialog()
								.verifySelectTestSuitesDialogIsDisappeared()
Page.nav(NewCreateManualTestRun).clickSelectTestSuites()
Page.nav(SelectTestSuitesDialog).searchTestSuiteOrTestCaseToAddIntoTestRun("Test Suite is having 1 test case")
								.verifySearchedTestSuiteIsAvailable()
								.clickPlusIconToSelectTestSuite()
								.clickSaveBtnOnSelectTestSuitesDialog()
								.verifySelectTestSuitesDialogIsDisappeared()
Page.nav(NewCreateManualTestRun).verifyNumberOfSelectedTestSuitesIsEqual("1")
								.verifyNumberOfSelectedTestCasesIsEqual("1")
								.verifySelectedTestSuiteEntityCardIsDisplayed()
								.clickDeleteSelectedTestSuiteEntityCardBtn()
								.verifySelectedTestSuiteEntityCardIsDisappeared()
								.verifyNumberOfSelectedTestSuitesIsEqual("0")
								.verifyNumberOfSelectedTestCasesIsEqual("0")
								