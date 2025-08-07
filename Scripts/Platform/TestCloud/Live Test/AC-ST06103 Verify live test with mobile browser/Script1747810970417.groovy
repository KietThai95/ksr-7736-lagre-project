import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HeaderBar
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.executions.LiveTestPage
import katalon.pages.platform.reports.DashboardPage
import katalon.utilities.FileUtility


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
Page.nav(LiveTestPage).clickMobileBrowserButton().switchToSessionFrame().verifyMobileBrowserPageDisplayed()

'Start a new live test session'
Page.nav(LiveTestPage)
	.inputURL("https://www.google.com")
	.searchDevice("Galaxy S24")
	.selectDevice("Galaxy S24", "14")
	.clickStartButton()
	.verifyMbBrowserSessionIsCreatedSuccessfully()
	
'Switch to new device'
Page.nav(LiveTestPage)
	.clickSwitchDeviceButton()
	.clickSwitchButton()
	.searchDevice("Pixel 8")
	.selectDevice("Pixel 8", "14")
	.clickStartButton()
	.sleep(10)
	.verifyMbBrowserSessionIsCreatedSuccessfully()
	
'End session'
Page.nav(LiveTestPage)
	.clickEndSessionButton()
	.clickYesEndSessionButton()
	.verifyMobileBrowserPageDisplayed()