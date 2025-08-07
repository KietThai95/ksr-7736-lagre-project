import katalon.constants.platform.core.Message
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.executions.AdvancedSettingsDialog
import katalon.pages.platform.executions.CreateTestRunPage
import katalon.pages.platform.executions.ExecutionsPage
import katalon.pages.platform.executions.ScheduleDetail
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

'Navigate to Execution'
Page.nav(ExecutionsPage).navigateTo(user.projectId)

testRunName = "Visual Testing - ${unique}"

'Click Create Test Run and select information'
Page.nav(ExecutionsPage).clickCreateTestRun("Create Automated Test Run")
	.inputTestRunName(testRunName)
	.clickTestSuiteBtn()

Page.nav(SelectTestSuitesDialog)
	.selectRepo(repoName)
	.selectTestSuites(testSuite)
	.clickSaveButton()
	
Page.nav(ScheduleDialog).clickSelectConfigurarion()

Page.nav(SelectConfigurationsDialog)
	.selectCloudHost(configurations)
	.clickSaveButton()

Page.nav(ExecutionsPage).selectedProfile(profile)

'Click Advanced Settings button'
Page.nav(CreateTestRunPage).clickAdvanceSettingsButton()

Page.nav(AdvancedSettingsDialog).enableVisualTestingToggle()
	.selectBaselineCollection('Generate a new Baseline Collection')
	.selectKRE(kreVer)
	.clickSaveBtn()
	
Page.nav(CreateTestRunPage).clickScheduleButton()
Page.nav(ScheduleDialog).clickScheduleButton()

Page.nav(ExecutionsPage).filterByTestRunName(testRunName)
	.verifyStatusOfVisualTesting("Not started")

@com.kms.katalon.core.annotation.SetUp
def setUp() {
	unique = new DateTimeUtility().getCurrentDateTime()
}

