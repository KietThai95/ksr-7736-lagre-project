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

'Delete text on cell with row 0 and column description'
'Double click on cell with row 0 and column description'
'Set text for cell'
'Copy from cell wwith row 0 and column description to cell with row 1 and column description'
'Verify copy successfully'
'Verify copy paste multirow successfully'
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
						.copyMultiRowsByKeyShortcut("0", "2", 2)
						.verifyText(randomDesText, 2)
						.verifyText(randomExpText, 2)
						.verifyText(randomDataText, 2)

