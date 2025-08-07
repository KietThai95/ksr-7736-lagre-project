import internal.GlobalVariable
import katalon.constants.platform.manualtest.Message
import katalon.enums.platform.manualtest.Environment
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.Breadcrumbs
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.NewCreateManualTestRun
import katalon.pages.platform.manualtest.SelectConfigurationsDialog
import katalon.pages.platform.manualtest.SelectTestSuitesDialog
import katalon.pages.platform.tests.TestSuitesPage
import katalon.utilities.DateTimeUtility
import katalon.pages.platform.common.NavBar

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

'Verify users can select an individual test case and add to a test run, So that they can verify it and save time from organizing it to one single test suite by themself'
String testRunName = "New Test Run with individual Test Case"
Page.nav(NewCreateManualTestRun).clickSelectTestSuites()
Page.nav(SelectTestSuitesDialog).searchTestSuiteOrTestCaseToAddIntoTestRun("Test Case is having no test suite")
								.clickViewModeSelector()
								.selectTheOptionViewBy("Test Case Folders")
								.verifySearchedTestCaseIsAvailable("Test Case is having no test suite")
								.clickPlusIconToSelectTestCase()
								.verifyRightPanelDisplaySelectedTestsWithName("New Test Suite")
								.hoverOnIconNextToNewTestSuite()
								.verifyTooltipIsDisplayedWithContent(Message.NEW_TEST_SUITE_TOOLTIP_CONTENT)
								.expandNewTestSuite()
								.verifyRightPanelDisplaySelectedTestsWithName("Test Case is having no test suite")
								.clickMinusIconToDeselectNewTestSuite()
								.verifyMessageEmptyDataIsDisplayed(Message.HAVE_NO_TEST_SELECTED_MSG)
								.clickPlusIconToSelectTestCase()
								.clickSaveBtnOnSelectTestSuitesDialog()
Page.nav(NewCreateManualTestRun).verifyNumberOfSelectedTestCasesOnNewTestSuiteIsEqual("1")
								.verifyTestRunNameIsAbleToInputFreeTextValue(testRunName)
								.clickSelectConfigurations()
Page.nav(SelectConfigurationsDialog).inputEnv("1", Environment.WIN.value, Environment.WIN.versions[0], Environment.CHROME.value, Environment.CHROME.versions[0])
									.clickSaveBtnOnSelectConfigurationsDialog()
Page.nav(NewCreateManualTestRun).clickRunNowButton()
Page.nav(NavBar).clickNavSubMenuItemOfMenuItem("Test Suites", "Tests", "Toggle list of Tests")
Page.nav(TestSuitesPage).verifyTestSuiteVisible(testRunName + " - " + new DateTimeUtility().getCurrentDateTime("yyyy-MM-dd HH.mm"))
