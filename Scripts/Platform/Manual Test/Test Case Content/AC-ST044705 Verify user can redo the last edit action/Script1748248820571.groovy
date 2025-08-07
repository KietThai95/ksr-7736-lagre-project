import org.openqa.selenium.Keys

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

'Delete text on cell with row 0 and column description'
'Double click on cell with row 0 and column description'
'Set text for cell'
'Double click on cell with row 0 and column description'
'Set text for cell'
'Verify user edit  successfully'
'Undo the last action'
'Verify user can undo successfully'
'Redo the last action'
'Verify user can redo successfully'
String randomFirstText = "Input text " + UUID.randomUUID().toString()
String randomSecondText = "Input text " + UUID.randomUUID().toString()
Page.nav(ManualTestCaseDetail).deleteTextInOneCell("0", "description")
						.doubleClickOnCell('0', 'description')
						.sendText(randomFirstText + Keys.ENTER )
						.doubleClickOnCell('0', 'description')
						.sendText(randomSecondText + Keys.ENTER )
						.verifyText(randomFirstText + randomSecondText,1)
						.undo()
						.verifyText(randomFirstText,1)
						.redo()
						.verifyText(randomFirstText + randomSecondText,1)