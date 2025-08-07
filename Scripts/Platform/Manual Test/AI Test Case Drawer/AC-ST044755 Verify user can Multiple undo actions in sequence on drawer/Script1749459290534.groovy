import org.openqa.selenium.Keys

import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.fw.lib.Requirement
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.ManualTestCaseDetail
import katalon.pages.platform.manualtest.RequirementPage

'Pre-condition: Find requirement with name'
Requirement requirement = Page.nav(Requirement)
	.getRequirements()
	.withReqName("2. [ReqAnalysis] Prompt to evaluate the completeness of the requirement")
	.getFirst()
	

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inAccount("G3 Manual Test account")
	.withRole(role)
	.inProject("AI Generation")
	.getFirst()
	
'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Requirement  '
String urlRequirement = "${GlobalVariable.platformUrl}project/${user.projectId}/plans/requirements/${requirement.reqId}"
Page.nav(RequirementPage).navigateToUrl(urlRequirement)

'Click Generate test cases button'
Page.nav(RequirementPage).clickGenerateTestCaseButton()

'Click Skip And Generate button'
Page.nav(RequirementPage).clickSkipAndGenerateButton()

'Click on the first row to open the drawer'
Page.nav(RequirementPage).openDrawer("0")


String randomDesText = "Input text " + UUID.randomUUID().toString()
String randomExpText = "Input text " + UUID.randomUUID().toString()
String randomDataText = "Input text " + UUID.randomUUID().toString()


'Delete text on cell with row 0 and column description'
Page.nav(ManualTestCaseDetail).deleteTextInOneCell("0", "description")

'Double click on cell with row 0 and column description'
Page.nav(ManualTestCaseDetail).doubleClickOnCell('0', 'description')

'Set text for cell'
Page.nav(ManualTestCaseDetail).sendText(randomDesText + Keys.ENTER)

'Verify user edit successfully'
Page.nav(ManualTestCaseDetail).verifyText(randomDesText, 1)

'Delete text on cell with row 0 and column expectedResults'
Page.nav(ManualTestCaseDetail).deleteTextInOneCell("0", "expectedResults")

'Double click on cell with row 0 and column expectedResults'
Page.nav(ManualTestCaseDetail).doubleClickOnCell('0', 'expectedResults')

'Set text for cell'
Page.nav(ManualTestCaseDetail).sendText(randomExpText + Keys.ENTER)

'Verify user edit successfully'
Page.nav(ManualTestCaseDetail).verifyText(randomExpText, 1)

'Delete text on cell with row 0 and column testData'
Page.nav(ManualTestCaseDetail).deleteTextInOneCell("0", "testData")

'Double click on cell with row 0 and column testData'
Page.nav(ManualTestCaseDetail).doubleClickOnCell('0', 'testData')

'Set text for cell'
Page.nav(ManualTestCaseDetail).sendText(randomDataText + Keys.ENTER)

'Verify user edit successfully'
Page.nav(ManualTestCaseDetail).verifyText(randomDataText, 1)

'Undo the last action'
Page.nav(ManualTestCaseDetail).undo()

'Undo the second last action'
Page.nav(ManualTestCaseDetail).undo()

'Undo the third last action'
Page.nav(ManualTestCaseDetail).undo()

'Verify text is not in cell for description'
Page.nav(ManualTestCaseDetail).verifyTextNotInCell(randomDesText)

'Verify text is not in cell for expectedResults'
Page.nav(ManualTestCaseDetail).verifyTextNotInCell(randomExpText)

'Verify text is not in cell for testData'
Page.nav(ManualTestCaseDetail).verifyTextNotInCell(randomDataText)