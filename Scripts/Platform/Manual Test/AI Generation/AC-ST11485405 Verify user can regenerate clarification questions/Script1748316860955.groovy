import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.fw.lib.Requirement
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.RequirementPage
import katalon.pages.platform.common.Dialog
import katalon.constants.platform.manualtest.Message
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

'Navigate to Requirement page'
String urlRequirement = "${GlobalVariable.platformUrl}project/${user.projectId}/plans/requirements/${requirement.reqId}"
Page.nav(RequirementPage).navigateToUrl(urlRequirement)

'Click Generate test cases button'
Page.nav(RequirementPage).clickGenerateTestCaseButton()

'Input clarification text'
Page.nav(RequirementPage).inputClarification(1, "Test clarification")

'Input clarification text'
Page.nav(RequirementPage).inputClarification(2, "Test clarification")

'Input additional requirement'
Page.nav(RequirementPage).inputAdditionalRequirement("Create 10 Test Cases")

'Click regenerate Clarification Questions'
Page.nav(RequirementPage).clickRegenerateClarificationQuestions()

'Verify the Confirm To Regenerate Dialog is displayed'
Page.nav(Dialog).verifyDialogContainsTitle(Message.CONFIRM_TO_REGENERATE_DIALOG_TITLE)
				.verifyDialogContainsContent(Message.CONFIRM_TO_REGENERATE_DIALOG_CONTENT)
				
'Click Cancel button on Confirm To Regenerate Dialog'
Page.nav(RequirementPage).clickCancelButtonOnConfirmToRegenerateDialog()

'Verify the Confirm To Regenerate Dialog is disappeared'
Page.nav(RequirementPage).verifyConfirmToRegenerateDialogIsDisappeared()

'Verify all existing answers are kept, and custom prompt will be preserved'
Page.nav(RequirementPage).verifyAllExistingAnswersAreKept(1, "Test clarification")
						.verifyAllExistingAnswersAreKept(2, "Test clarification")
						.verifyCustomPromptIsPreserved("Create 10 Test Cases")

'Click regenerate Clarification Questions again'
Page.nav(RequirementPage).clickRegenerateClarificationQuestions()

'Click Confirm button on Confirm To Regenerate Dialog'
Page.nav(RequirementPage).clickConfirmButtonOnConfirmToRegenerateDialog()

'Verify all answers are removed, but custom prompt will be preserved'
Page.nav(RequirementPage).verifyAllAnswersAreRemoved(1, "")
						.verifyAllAnswersAreRemoved(2, "")
						.verifyCustomPromptIsPreserved("Create 10 Test Cases")