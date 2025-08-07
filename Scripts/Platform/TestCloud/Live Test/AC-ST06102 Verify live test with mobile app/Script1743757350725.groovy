import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HeaderBar
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.executions.LiveTestPage
import katalon.pages.platform.reports.DashboardPage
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

'User navigates to Live Test - Mobile app page'
Page.nav(NavBar).clickNavItemTab("TestCloud")
Page.nav(LiveTestPage).switchToSessionFrame().verifyMobileAppPageDisplayed()

// iOS
'Upload app'
Page.nav(LiveTestPage)
	.selectPlatform("IOS")
	.uploadApp(FileUtility.getAbsolutePath('Data Files/Platform/Executions/Application/calculator.ipa'))
	.waitUntilAppIsUploadedSuccessfully()

'Start a new live test session'
Page.nav(LiveTestPage)
	.searchApp("calculator.ipa")
	.selectApp("1.0")
	.searchDevice("iPhone 14")
	.selectDevice("iPhone 14 Pro", "16")
	.clickStartButton()
	.verifyAppSessionIsCreatedSuccessfully()
	
'Switch to new device'
Page.nav(LiveTestPage)
	.clickSwitchDeviceButton()
	.clickSwitchButton()
	.searchDevice("iPhone 16")
	.selectDevice("iPhone 16", "18")
	.clickStartButton()
	.sleep(10)
	.verifyAppSessionIsCreatedSuccessfully()
	
'End session'
Page.nav(LiveTestPage)
	.clickEndSessionButton()
	.clickYesEndSessionButton()
	.verifyMobileAppPageDisplayed()

'Delete app'
Page.nav(LiveTestPage)
	.searchApp("calculator.ipa")
	.clickSettingButton("1.0")
	.clickDeleteAppButton()
	.clickConfirmDeleteButton()
	.verifyDeleteAppSuccessfully("calculator.ipa")