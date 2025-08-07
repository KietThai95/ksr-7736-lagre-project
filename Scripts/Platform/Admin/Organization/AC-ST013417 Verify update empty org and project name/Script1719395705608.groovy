import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.organization.AccountViewPage
import katalon.pages.platform.admin.organization.OrgViewPage
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
					.getCredentials()
					.inAccount("G3 Admin")
					.withRole("Owner")
					.getFirst()
					
'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Organization page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.ORGANIZATION_URL)

'Clear the organization name'
Page.nav(AccountViewPage).hoverToOrgNameById(user.orgId)
						.clickEditOrgNameIcon(user.orgId)
						.inputToOrgNameTextBox(user.orgId, "")
						.clickSave()
						.verifyErrorEmptyField()
						.clickCancel()
						
'Clear the project name'						
Page.nav(AccountViewPage).clickExpandOrgById(user.orgId)
						.hoverToProjectNameById(user.projectId)
						.clickEditProjectNameIcon(user.projectId)
						.inputProjectNameTextBox(user.projectId, "")
						.clickSave()

'Verify error empty name'												
Page.nav(AccountViewPage).verifyErrorEmptyField()
						.clickCancel()

'Select an Org'												
Page.nav(AccountViewPage).clickOrgIdText(user.orgId)

'Clear Org Name in Org view page'						
Page.nav(OrgViewPage).hoverToOrgName()
					.clickOrgName()	
					.inputToOrgNameTextBox("")
					.clickSave()
					
'Verify error empty org name'					
Page.nav(OrgViewPage).verifyErrorEmptyOrgName()
					.clickCancel()
						
						