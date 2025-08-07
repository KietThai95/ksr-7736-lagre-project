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
'Delete text on cell with row 0 and column expectedResults'
'Double click on cell with row 0 and column expectedResults'
'Set text for cell'
'Delete text on cell with row 0 and column testData'
'Double click on cell with row 0 and column testData'
'Set text for cell'
'Multiple undo actions in sequence'
'Multiple redo actions in sequence'
'Verify user can Multiple redo successfully'
String randomDesText = "Input text " + UUID.randomUUID().toString()
String randomExpText = "Input text " + UUID.randomUUID().toString()
String randomDataText = "Input text " + UUID.randomUUID().toString()
Page.nav(ManualTestCaseDetail).deleteTextInOneCell("0", "description")
						.doubleClickOnCell('0', 'description')
						.sendText(randomDesText + Keys.ENTER )
						.deleteTextInOneCell("0", "expectedResults")
						.doubleClickOnCell('0', 'expectedResults')
						.sendText(randomExpText + Keys.ENTER )
						.deleteTextInOneCell("0", "testData")
						.doubleClickOnCell('0', 'testData')
						.sendText(randomDataText + Keys.ENTER )
						.undo()
						.undo()
						.undo()
						.redo()
						.redo()
						.redo()
						.verifyText(randomDesText,1)
						.verifyText(randomExpText,1)
						.verifyText(randomDataText,1)