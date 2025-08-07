import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.organization.CreateOrganizationPopup
import katalon.pages.platform.admin.organization.OrganizationManagementPage
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
					.getCredentials()
					.inAccount("G3 Admin")
					.withRole("Owner")
					.getFirst()

Credential member = Page.nav(Credential)
					.getCredentials()
					.inAccount("G3 Admin")
					.withRole("Member")
					.getFirst()
					
'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Organization page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.ORGANIZATION_URL)

'Click create organization'
Page.nav(OrganizationManagementPage).clickCreateButton().selectOrganizationItem()

'Leave the org name field blank and click Create button'
Page.nav(CreateOrganizationPopup).inputOrgName(" ").clickCreateButton()

'Verify error message for empty org name'
Page.nav(CreateOrganizationPopup).verifyInvalidOrgNameField()
								 .verifyCreateButtonDisabled()
								
'User input valid Org name'
Page.nav(CreateOrganizationPopup).inputOrgName("New Org")
								.verifyCreateButtonClickable()
								.selectOrg(user.orgId)
								.verifyCreateButtonClickable()

