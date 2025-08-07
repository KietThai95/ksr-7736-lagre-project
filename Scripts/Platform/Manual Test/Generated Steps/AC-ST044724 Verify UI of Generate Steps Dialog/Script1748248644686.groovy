import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.fw.lib.TestCase
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.GenerateStepsDialog
import katalon.pages.platform.manualtest.ManualTestCaseDetail


'Pre-condition: Find an empty test case name'
TestCase testcase = Page.nav(TestCase)
	.getTestCases()
	.withTSCName("Verify UI of empty test case")
	.getFirst()

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inAccount("Katalon - Quality Engineering")
	.withRole(role)
	.inProject("Manual Test")
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()


'Navigate to Test Cases tab'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/tests/test-cases/${testcase.tscId}"
Page.nav(HomePage).navigateToUrl(url)

'Wait until the page'
Page.nav(ManualTestCaseDetail).waitUntilPageIsDisplayed()

'Click On Generate Steps button'
Page.nav(ManualTestCaseDetail).clickGenerateStepsButton()

'Wait until the page'
Page.nav(GenerateStepsDialog).waitUntilSaveButtonEnabled()

'Verify UI'
WebUI.takeFullPageScreenshotAsCheckpoint('AC-FA044724 checkoint 01')

