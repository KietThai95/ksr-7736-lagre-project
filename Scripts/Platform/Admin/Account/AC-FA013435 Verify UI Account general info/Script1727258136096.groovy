import katalon.constants.platform.admin.AccountSubTab
import katalon.constants.platform.admin.Tab
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.account.AccountGeneralPage
import katalon.pages.platform.admin.account.EditAccountInfoPopup
import katalon.pages.platform.common.HeaderBar
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
					.getCredentials()
					.inAccount("G3 Admin")
					.withRole("Owner")
					.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'User navigates to a project'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(HeaderBar).clickAdminIcon()

'User navigate to Admin > Account menu'
Page.nav(NavBar).naviagteToAdminItem(Tab.ACCOUNT, AccountSubTab.GENEREAL)

'Verify Account General page'
Page.nav(AccountGeneralPage).verifyEditAccountBtnClickable()
							.verifyLogoPresent()
							.verifyCompanyNamePresent(user.accountName)
							.verifyAccountIdPresent(user.accountId)
							.verifyBillingNamePresent()
							.verifyBillingEmailPresent()

'Click Edit button'
Page.nav(AccountGeneralPage).clickEditAccountBtn()

'Verify Edit Account Information popup'
Page.nav(EditAccountInfoPopup).verifyTitle()		
							.verifyLogoPresent()
							.verifyCompanyNameInputFieldPresent()
							.verifyBillingEmailInputFieldPresent()
							.verifyBillingNameInputFieldPresent()	
							.verifyCancelBtnClickable()
							.verifySaveBtnPresent()			
