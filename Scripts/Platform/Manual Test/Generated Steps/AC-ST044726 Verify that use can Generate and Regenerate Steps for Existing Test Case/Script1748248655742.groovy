import com.kms.katalon.core.annotation.TearDown
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.fw.lib.TestCase
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.GenerateStepsDialog
import katalon.pages.platform.manualtest.ManualTestCaseDetail


'Pre-condition: Find test case with name'
TestCase testcase = Page.nav(TestCase)
	.getTestCases()
	.withTSCName("Verify Generate Steps for Existing Test Case")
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

'Wait until the page display'
Page.nav(ManualTestCaseDetail).waitUntilPageIsDisplayed()

'Click on Generate Steps button'
Page.nav(ManualTestCaseDetail).clickRegenerateStepsButton()

'Wait until the Generate Steps process finishes loading'
Page.nav(GenerateStepsDialog).waitUntilSaveButtonEnabled()

'Click on Regenerate button on Dialog'
Page.nav(GenerateStepsDialog).clickRetryRegenerationButton()

'Wait until the Generate Steps process finishes loading'
Page.nav(GenerateStepsDialog).waitUntilSaveButtonEnabled()

'Get content of first generated step'
String stepContent =  Page.nav(GenerateStepsDialog).getStepContent("0", "description")

'Click on Save button on Dialog'
Page.nav(GenerateStepsDialog).clickSaveButton()

'Verify Overwrite Existing Test Steps message appears'
Page.nav(GenerateStepsDialog).verifyTitleOfConfirmMsg()
							.verifyContentOfConfirmMsg()							

'Click on Overwrite button on Overwrite Existing Test Steps message'
Page.nav(GenerateStepsDialog).clickOverwriteButtonOnConfirmMsg()

'Verify generated steps overwrites existing Test steps'
Page.nav(ManualTestCaseDetail).verifyStepContent("0", "description", stepContent)

