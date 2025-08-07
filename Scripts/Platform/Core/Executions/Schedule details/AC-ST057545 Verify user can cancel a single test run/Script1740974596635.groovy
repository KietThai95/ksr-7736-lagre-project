import katalon.constants.platform.core.Message
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.executions.ExecutionsPage
import katalon.pages.platform.executions.ScheduleDialog
import katalon.pages.platform.executions.SelectConfigurationsDialog
import katalon.pages.platform.executions.SelectTestSuitesDialog
import katalon.utilities.DateTimeUtility

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)
Page.nav(HomePage).navigateTo(user.projectId)

'Navigate to Plans page'
Page.nav(ExecutionsPage).navigateTo(user.projectId)

String expectedtestRunName = "${testRunName} ${configurations} - ${unique}"

'Create button is clickable'
Page.nav(ExecutionsPage)
	.clickCreateTestRun("Create Automated Test Run")
	.inputTestRunName(expectedtestRunName)
	.clickTestSuiteBtn()
	
Page.nav(SelectTestSuitesDialog)
	.selectRepo(repoName)
	.selectTestSuites(testSuite)
	.clickSaveButton()

Page.nav(ScheduleDialog).clickSelectConfigurarion()

Page.nav(SelectConfigurationsDialog)
	.selectCloudHost(configurations)
	.clickSaveButton()
	
Page.nav(ExecutionsPage)
	.selectedProfile(profile)
	.clickScheduleButton()
	.clickConfirmScheduleButton()
	
Page.nav(ExecutionsPage)
	.clickTestRun(expectedtestRunName)
	.clickCancelBtn()
	.verifyCancelDialog()
	.clickConfirmCancelBtn()
	.verifyToastMsg(Message.TEST_RUN_CANCELED_SUCCESS)
	.verifyTestRunStartedSuccess(expectedtestRunName,"CANCELLED",10)

	
@com.kms.katalon.core.annotation.SetUp
def setUp() {
	unique = new DateTimeUtility().getCurrentDateTime()
}