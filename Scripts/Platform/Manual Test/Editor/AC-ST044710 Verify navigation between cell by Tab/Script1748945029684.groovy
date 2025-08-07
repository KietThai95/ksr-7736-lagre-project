import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.fw.lib.TestCase
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.ManualTestCaseDetail

'Pre-condition: Find test case with name'
TestCase testcase = Page.nav(TestCase)
	.getTestCases()
	.withTSCName("Empty Test Case")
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

'Press Tab and verify the focus move to the next cell in the same row'
Page.nav(ManualTestCaseDetail).pressTabOnCell(rowId, "description")
								.verifyCellFocused(rowId, "expectedResults")
								.verifyCellUnFocused(rowId, "description")
								.pressTab()
								.verifyCellFocused(rowId, "testData")
								
'Press Shift Tab and verify the focus move back to the previous cell in the same row'
Page.nav(ManualTestCaseDetail).pressShiftTabOnCell(rowId, "testData")
								.verifyCellFocused(rowId, "expectedResults")
								.verifyCellUnFocused(rowId, "testData")
								.pressShiftTab()
								.verifyCellFocused(rowId, "description")