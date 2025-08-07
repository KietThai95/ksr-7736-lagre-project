import com.kms.katalon.core.annotation.TearDown

import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.account.AccountGeneralPage
import katalon.pages.platform.admin.account.EditAccountInfoPopup
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.services.common.LoginService
import katalon.services.platform.admin.AccountService

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
					.getCredentials()
					.inAccount("G3 Admin")
					.withRole("Owner")
					.getFirst()
					
accountId = user.accountId
accountName = user.accountName		

'User navigate to TO G3'
Page.nav(LoginService).loginWithEncryptedPwd(user.email, user.pwd).getToken()
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Account page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.ACCOUNT_URL)

'Click Edit Account button'
Page.nav(AccountGeneralPage).clickEditAccountBtn()

'Edit account information on the popup'
Page.nav(EditAccountInfoPopup).inputCompanyName(" ")
							.clickSave()
							.verifyErrorEmptyMessage()
							.inputCompanyName("Updated G3 Admin KSE")
							.inputBillingName("This is billing name")
							.inputBillingEmail("abc")
							.verifyErrorInvalidEmailMessage()
							.inputBillingEmail("katalon@katalon.com")
							.clickSave()

'Verify update account info successfully'														
Page.nav(AccountGeneralPage).verifyCompanyNamePresent("Updated G3 Admin KSE")
							.verifyBillingEmailPresent("katalon@katalon.com")
							.verifyBillingNamePresent("This is billing name")
													
@TearDown
def teardown() {
	Page.nav(AccountService).updateAccount(accountId, accountName, "", "").verifyStatusCode(200)
}