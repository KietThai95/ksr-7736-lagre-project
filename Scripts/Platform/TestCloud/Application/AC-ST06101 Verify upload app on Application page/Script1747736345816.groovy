import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HeaderBar
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.executions.ApplicationPage
import katalon.pages.platform.reports.DashboardPage
import katalon.utilities.DateTimeUtility
import katalon.utilities.FileUtility

// Currently, this test can be only run on Firefox browser. Chrome browser throws an error net::ERR_ACCESS_DENIED when uploading
'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inProject(project)
	.getFirst()
	
'User navigates to TestOps Page'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'User select project'
Page.nav(HeaderBar).clickOnProjectSelector().enterProjectName(user.projectName).clickOnAssignedProjectName()
Page.nav(DashboardPage).waitUntilPageIsDisplayed()

'User navigates to Application page'
Page.nav(NavBar).clickNavItemTab("TestCloud")
Page.nav(ApplicationPage).clickApplicationButton().verifyApplicationPageLoadsSuccessfully()

'User clicks Upload Application button'
Page.nav(ApplicationPage).clickUploadApplication()

'User uploads multiple files at once'
Page.nav(ApplicationPage).uploadFile(FileUtility.getAbsolutePath('Data Files/Platform/Executions/Application/calculator.ipa'))

'User waits until all the files are uploaded successfully'
Page.nav(ApplicationPage)
	.waitUntilAppIsDisplayed("calculator", 3 * 60)
	.waitUntilAllAppsReady(3 * 60, 2)

List expectedApps = [
	[
		'AppName': 'calculator',
		'AppVersion': '1.0',
		'AppOS': 'iOS',
		'AppStatus': 'READY',
		'AppIdentify': 'com.petri.calculator.calculator'
	]
]
	
'Verify all apps meta data are correct'
Page.nav(ApplicationPage).verifyApplicationsMetadata(expectedApps)

'Verify user can copy App Id'
Page.nav(ApplicationPage)
	.clickCopyAppIdBtn(1)
	.verifyCopyAppIdSuccessfully(1)
	
'User clicks Upload Application button'
Page.nav(ApplicationPage).clickUploadApplication()

'User re-uploads the app'
Page.nav(ApplicationPage).uploadFile(FileUtility.getAbsolutePath('Data Files/Platform/Executions/Application/calculator.ipa'))

'User waits until all the files are uploaded successfully'
Page.nav(ApplicationPage)
	.waitUntilAppIsDisplayed('calculator', 3 * 60)
	.waitUntilAppIsReady('calculator', 3 * 60, 2)
	
expectedApps =	expectedApps + [
	[
		'AppName': 'calculator',
		'AppVersion': '1.0',
		'AppOS': 'iOS',
		'AppStatus': 'READY',
		'AppIdentify': 'com.petri.calculator.calculator'
	]
]

'Verify all apps meta data are correct and the re-uploaded app is displayed in the new row'
Page.nav(ApplicationPage).verifyApplicationsMetadata(expectedApps)

'Delete all uploaded app above'
for (int i = 0; i < expectedApps.size(); i++) {
	String appName = expectedApps.get(i).getAt("AppName")
	
	Page.nav(ApplicationPage)
		.searchApplication(appName)
		.clickDeleteBtn(appName)
		.verifyConfirmDialogDisplayed()
		.verifyConfirmMessage(appName)
		.clickConfirmBtn()
		.clearSearch()
}

@com.kms.katalon.core.annotation.SetUp
def setUp() {
	unique = new DateTimeUtility().getCurrentDateTime()
}