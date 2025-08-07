import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.organization.AccountViewPage
import katalon.pages.platform.admin.organization.OrgViewPage
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.utilities.CommonUtility

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
					.getCredentials()
					.inAccount("G3 Admin KSE")
					.withRole("Owner")
					.getFirst()
					
'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Organization page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.ORGANIZATION_URL)

'User edits org name in list Org'
String newOrgName = "Auto org "+ CommonUtility.generateFormattedString().substring(0, 3)
Page.nav(AccountViewPage).hoverToOrgNameById(user.orgId)
						.clickEditOrgNameIcon(user.orgId)
						.inputToOrgNameTextBox(user.orgId, newOrgName)
						.clickSave()
						
'User verify new org name in org list'
Page.nav(AccountViewPage).verifyOrgName(user.orgId, newOrgName)

'User click Org Id to navigate to Org view'
Page.nav(AccountViewPage).clickOrgIdText(user.orgId)
						
'User edit Org Name on General section'						
Page.nav(OrgViewPage).hoverToOrgName()
					.clickOrgName()
					.inputToOrgNameTextBox(user.orgName)
					.clickSave()

'Verify org name on General section'										
Page.nav(OrgViewPage).verifyOrgName(user.orgName)
