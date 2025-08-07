
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import groovy.json.JsonSlurper
import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.PlatformTable
import katalon.pages.platform.common.SearchTextbox
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.DashboardPage
import katalon.pages.platform.reports.TestRunDetailPage
import katalon.pages.platform.reports.TestRunFilePage
import katalon.utilities.CommonUtility

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(DashboardPage).waitUntilPageIsDisplayed()

'Navigate to Reports - Test Runs'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/ra/test-runs"
Page.nav(HomePage).navigateToUrl(url).waitUntilPageIsDisplayed()

'Open test run'
Page.nav(SearchTextbox).inputSearchWithBebounce(testRunName).sleep(5)
String testRunId = Page.nav(PlatformTable).getCellData(1, 2).replace("#", "")
Page.nav(HomePage).navigateToUrl(url + "/${testRunId}").waitUntilPageIsDisplayed()

'Verify test run details'
Page.nav(TestRunDetailPage).verifyTestRunStatus("PASSED")

Page.nav(TestRunDetailPage)
	.verifyTotalNumberOfTestResults(trTotal)
	.verifyNumberOfPassedResult(trPassed)
	.verifyFailedResultNumber(trFailed)
	.verifyErrorResultNumber(trError)
	.verifyIncompleteResultNumber(trIncomplete)
	.verifySkippedResultNumber(trSkipped)

for (int i = 0; i < testEnvronments.size(); i++) {
	Page.nav(TestRunDetailPage)
		.verifySessionStatus("Success")
	
	String gitRepo = Page.nav(PlatformTable).targetTable("Sessions").getCellData(i + 1, 3)
	WebUI.verifyEqual(gitRepo, repoName)
	
	String testCloudEnvironment = Page.nav(PlatformTable).targetTable("Sessions").getCellData(i + 1, 4)
	WebUI.verifyEqual(testEnvronments.contains(testCloudEnvironment), true)
	
	//reset
	Page.nav(PlatformTable).targetTable("main")
}

Page.nav(TestRunDetailPage).selectTab('Files').waitUntilPageIsDisplayed()
Page.nav(SearchTextbox).inputSearch("html").pressEnter()
Page.nav(TestRunFilePage).waitUntilNoDataNotDisplay().verifyFilesDisplay()

Page.nav(SearchTextbox).clearSearch().inputSearch("mp4").pressEnter()
Page.nav(TestRunFilePage).waitUntilNoDataNotDisplay().verifyFilesAreRenamedCorrectly(expectedVideoList)

Page.nav(SearchTextbox).clearSearch().inputSearch("appium").pressEnter()
Page.nav(TestRunFilePage).waitUntilNoDataNotDisplay().verifyFilesAreRenamedCorrectly(expectedAppiumList)

Page.nav(SearchTextbox).clearSearch().inputSearch("device").pressEnter()
Page.nav(TestRunFilePage).waitUntilNoDataNotDisplay().verifyFilesAreRenamedCorrectly(expectedDeviceList)

@com.kms.katalon.core.annotation.SetUp
def setUp() {
	def jsonSlurper = new JsonSlurper()
	devices = jsonSlurper.parseText(configurations)
	
	testEnvronments = []
	devices.each { testEnvronments.add("TestCloud " + it.type + " " + it.version + " " + it.deviceName) }
	expectedVideoList = CommonUtility.convertString2ListString(videoList, ',')
	expectedAppiumList = CommonUtility.convertString2ListString(appiumLogList, ',')
	expectedDeviceList = CommonUtility.convertString2ListString(deviceLogList, ',')
}