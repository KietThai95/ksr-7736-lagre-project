import com.kms.katalon.core.annotation.TearDown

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
	.withTSCName("Verify that Schedule button is ENABLE when users have inputted valid information for all required fields")
	.getFirst()

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
		.getCredentials()
		.inAccount("G3 Manual Test account")
		.withRole(role)
		.inProject("Permission Testing")
		.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Test Cases detail'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/tests/test-cases/${testcase.tscId}"
Page.nav(HomePage).navigateToUrl(url)

'Wait until the page display'
Page.nav(ManualTestCaseDetail).waitUntilPageIsDisplayed()

'Verify New Step Button disabled'
Page.nav(ManualTestCaseDetail).verifyNewStepButonDisabled()

'Verify Group Functional Button not visible'
Page.nav(ManualTestCaseDetail).verifyButtonGroupNotVisible()

