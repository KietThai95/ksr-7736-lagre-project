import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.NewCreateManualTestRun
import katalon.pages.platform.common.Breadcrumbs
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

'Verify General Information -> Breadcrumb is displayed'
Page.nav(Breadcrumbs).verifyBreadcrumbsItemIsDisplayed()
					.verifyBreadcrumbsOnLevel2IsDisplayed("Create Manual Test Run")

'Verify General Information -> Test Run Name, Executor,Number Of Selected Test Suites, Test Cases, Configurations'
String overLimitOfTestRunNameContent = "Test Run Name with 256 characters Test Run Name with 256 characters Test Run Name with 256 characters Test Run Name with 256 characters Test Run Name with 256 characters Test Run Name with 256 characters Test Run Name with 256 characters Test Run Name with"
Page.nav(NewCreateManualTestRun).verifyTestRunNameIsDisplayed()
								.verifyTestRunNameIsAbleToInputFreeTextValue("Test Run Name 123 @#%")
								.verifyTestRunNameIsAbleToInputFreeTextValue("")
								.clickRunNowButton()
								.verifyErrorMessageIsDisplayedToValidateTestRunNameContentIsRequired(Message.TEST_RUN_NAME_REQUIRED_CONTENT)
								.verifyTestRunNameIsAbleToInputFreeTextValue(overLimitOfTestRunNameContent)
								.clickRunNowButton()
								.verifyMaximumLengthOfTestRunNameErrorMessage(Message.OVER_LIMIT_OF_TEST_RUN_NAME_CONTENT)
								.verifyTestRunExecutorIsDisplayed()
								.verifyTestRunReleaseSelectorIsDisplayed()
								.verifyNumberOfSelectedTestSuitesIsEqual("0")
								.verifyNumberOfSelectedTestCasesIsEqual("0")
								.verifyNumberOfSelectedConfigurationsIsEqual("0")
						