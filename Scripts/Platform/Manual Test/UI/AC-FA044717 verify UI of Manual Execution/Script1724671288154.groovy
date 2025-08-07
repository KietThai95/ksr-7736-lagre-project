import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.ManualExecutionPage



'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inAccount("Katalon - Quality Engineering")
	.withRole(role)
	.inProject("Manual Test")
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Manual Execution tab'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/executions/types/manual"
Page.nav(ManualExecutionPage).navigateToUrl(url)

'Wait until the page'
Page.nav(ManualExecutionPage).waitUntilPageIsDisplayed()

'Verify UI of Test Run Dialog - Step 1'
WebUI.takeFullPageScreenshotAsCheckpoint('AC-FA044717 checkoint 01')

						


