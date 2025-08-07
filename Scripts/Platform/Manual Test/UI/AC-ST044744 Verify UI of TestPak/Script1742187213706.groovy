import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.ExecutionPage

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inAccount("G3 Manual Test account")
	.withRole(role)
	.inProject("Jira Integration")
	.getFirst()
	
'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Testpak'
String urlTestPak = "${GlobalVariable.platformUrl}project/${user.projectId}/executions/1/testpak?"
Page.nav(ExecutionPage).navigateToUrl(urlTestPak)

'Verify UI of Schedule Test Run Dialog'
WebUI.takeFullPageScreenshotAsCheckpoint('AC-FA044744 checkoint 01')