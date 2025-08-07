import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.fw.lib.Requirement
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.RequirementPage

'Pre-condition: Find requirement with name'
Requirement requirement = Page.nav(Requirement)
	.getRequirements()
	.withReqName("3. [AI Generate TC] User can stop generating test case shells when it takes too much time")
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

'Input clarification text'
Page.nav(RequirementPage).inputClarification(1, "Test clarification")

'Input clarification text'
Page.nav(RequirementPage).inputClarification(2, "Test clarification")	

'Input clarification text'
Page.nav(RequirementPage).inputClarification(3, "Test clarification")

'Input clarification text'
Page.nav(RequirementPage).inputClarification(4, "Test clarification")	

'Input clarification text'
Page.nav(RequirementPage).inputClarification(5, "Test clarification")

'Click Start Generating button'
Page.nav(RequirementPage).clickStartGeneratingButton()

'Wait until the "Accept ALL" button appears'
Page.nav(RequirementPage).waitForSaveAllButton()

'Click Discard All button'
Page.nav(RequirementPage).clickDiscardAllButton()

'Verify that the "Generate test case" button is visible'
Page.nav(RequirementPage).verifyGenerateTestCaseButtonVisible()

'Verify that the "Link Test Case" button is visible'
Page.nav(RequirementPage).verifyLinkTestCaseButtonVisible()

'Verify that the "Create Test Case" button is visible'
Page.nav(RequirementPage).verifyCreateTestCaseButtonVisible()