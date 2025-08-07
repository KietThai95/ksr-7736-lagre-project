import internal.GlobalVariable
import katalon.constants.platform.manualtest.Message
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.fw.lib.Requirement
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.RequirementPage


'Pre-condition: Find requirement with name'
Requirement requirement = Page.nav(Requirement)
	.getRequirements()
	.withReqName("4. Select the location before saving the generated test cases")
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

'Click Start Generating button'
Page.nav(RequirementPage).clickSkipAndGenerateButton()

'Wait until the "Save ALL" button appears'
Page.nav(RequirementPage).waitForSaveAllButton()

'Verify that the "Save All" button is visible'
Page.nav(RequirementPage).verifySaveAllButtonVisible()

'Verify that the "Reject All" button is visible'
Page.nav(RequirementPage).verifyDiscardAllButtonVisible()

'Verify that the "Cancel Session" button is visible'
Page.nav(RequirementPage).verifyCancelSessionButtonVisible()

'Verify that the "Link Test Case" button is not enabled'
Page.nav(RequirementPage).verifyLinkTestCaseButtonNotEnabled()

'Verify that the "Create Test Case" button is not enabled'
Page.nav(RequirementPage).verifyCreateTestCaseButtonNotEnabled()

'Selec the location to save the generated test cases'
Page.nav(RequirementPage).clickOnDropdownSelectLocation()
						.selectTheTestCaseFolder('Katalon Cloud')

'Click Accept once button'
Page.nav(RequirementPage).clickAcceptOnceButton()

'Verify successfull message appears'
Page.nav(RequirementPage).verifySnackbarPresent(Message.CREATE_TEST_CASE_SUCCESS_MESSAGE)

'Click Save All button'
Page.nav(RequirementPage).clickSaveAllButton()

'Verify that the "Generate test case" button is visible'
Page.nav(RequirementPage).verifyGenerateTestCaseButtonVisible()

'Verify that the "Link Test Case" button is visible'
Page.nav(RequirementPage).verifyLinkTestCaseButtonVisible()

'Verify that the "Create Test Case" button is visible'
Page.nav(RequirementPage).verifyCreateTestCaseButtonVisible()