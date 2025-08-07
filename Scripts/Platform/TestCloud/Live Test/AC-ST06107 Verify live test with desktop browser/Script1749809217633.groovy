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
Page.nav(LiveTestPage).clickDesktopBrowserButton()
	.switchToSessionFrame()
	.verifyDesktopBrowserPageDisplayed()

'Start a new live test session'
Page.nav(LiveTestPage)
	.sleep(2)
	.inputDesktopURL("https://docs.katalon.com/")
	.selectOS("Windows 10")
	.selectBrowser("Edge")
	.selectVersion("135")
	.selectResolution("1680x1050")
	.clickStartDesktopSession()
	.waitForSwitchDesktopBtnDisplays()
	.verifyDesktopSessionIsCreatedSuccessfully("Edge", "135", "Windows 10", "1680x1050")
	
'Switch to new os and browser'
Page.nav(LiveTestPage)
	.clickSwitchDesktopBrowserBtn()
	.selectOS("Windows 11")
	.selectBrowser("Firefox")
	.selectVersion("137")
	.selectResolution("1680x1050")
	.clickStartDesktopSession()
	.sleep(1)
	.waitForSwitchDialogDisappear()
	.waitForSwitchDesktopBtnDisplays()
	.verifyDesktopSessionIsCreatedSuccessfully("Firefox", "137", "Windows 11", "1680x1050")
	
'End session'
Page.nav(LiveTestPage)
	.clickEndDesktopBrowserBtn()
	.clickYesEndDesktopBrowserBtn()
	.verifyDesktopBrowserPageDisplayed()