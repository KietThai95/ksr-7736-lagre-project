
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.constants.platform.core.Message
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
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

'Navigate to Test Cases tab'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(NavBar).clickNavItemTab("Executions")

String expectedtestRunName = "${testRunName} - ${unique}"

'Click Create Test Run and select information'
Page.nav(ExecutionsPage).clickCreateTestRun("Create Automated Test Run")
	.inputTestRunName(expectedtestRunName)
	.selectTestRunType(testRunType)
	.clickTestSuiteBtn()
	
Page.nav(SelectTestSuitesDialog)
	.selectRepo(repoName)
	.inputSearch(testSuite)
	.selectTestSuites(testSuite)
	.clickSaveButton()
	
Page.nav(ScheduleDialog).clickSelectConfigurarion()

Page.nav(SelectConfigurationsDialog)
	.selectMobileNativeApp(nativeApp)
	.selectCloudMobile(configurations)
	.clickSaveButton()

Page.nav(ExecutionsPage).selectedProfile(profile)

'Verified the information after selecting'
Page.nav(ExecutionsPage).verifySelectedTS(testSuite)
	.verifySelectedMobileConfig(configurations)

/* Verification after clicking Run now*/
Page.nav(ExecutionsPage).clickRunNow()
	.verifyToastMsg(Message.TEST_RUN_CREATED_SUCCESS)
	.filterByTestRunName(expectedtestRunName)
	.verifyTestRunStartedSuccess(expectedtestRunName,10)
	.clickTestRun(expectedtestRunName)
	
'Verify the schedule detail page'
Page.nav(ScheduleDetail).verifyAllGeneralInformation()
	.verifyMobileDeviceList(configurations)
	
@com.kms.katalon.core.annotation.SetUp
def setUp() {
	unique = new DateTimeUtility().getCurrentDateTime()	
}