import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.fw.lib.Requirement
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.RequirementPage


'Pre-condition: Find requirement with name'
Requirement requirement = Page.nav(Requirement)
	.getRequirements()
	.withReqName("5. [ReqAnalysis] User can stop the session during generating the questions")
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

'Navigate to Requirement'
String urlRequirement = "${GlobalVariable.platformUrl}project/${user.projectId}/plans/requirements/${requirement.reqId}"
Page.nav(RequirementPage).navigateToUrl(urlRequirement)

'Click Generate test cases button'
Page.nav(RequirementPage).clickGenerateTestCaseButton()

'Click Start Generating button'
Page.nav(RequirementPage).clickSkipAndGenerateButton()

'Click "Stop Generating" button'
Page.nav(RequirementPage).clickStopGeneratingButton()

'Click "Cancel Session" button'
Page.nav(RequirementPage).clickCancelSessionButton()

'Verify that the "Cancel Session" dialog is appeared'
Page.nav(RequirementPage).verifyCancelCurrentAISessionDialog()

'Click "Keep Session" button'
Page.nav(RequirementPage).clickKeepSessionButtonOnCancelCurrentAISessionDialog()

'Verify that the "Cancel Session" button is still visible'
Page.nav(RequirementPage).verifyCancelSessionButtonVisible()

'Click "Cancel Session" button'
Page.nav(RequirementPage).clickCancelSessionButton()

'Verify that the "Cancel Session" dialog is appeared'
Page.nav(RequirementPage).verifyCancelCurrentAISessionDialog()

'Click "Cancel" button on "Cancel Session" dialog'
Page.nav(RequirementPage).clickCancelButtonOnCancelCurrentAISessionDialog()

'verify that the "Generate test cases" button vissible'
Page.nav(RequirementPage).verifyGenerateTestCaseButtonVisible()



