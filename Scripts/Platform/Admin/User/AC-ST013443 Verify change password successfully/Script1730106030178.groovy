import com.kms.katalon.core.annotation.TearDown
import com.kms.katalon.util.CryptoUtil

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.user.ChangePasswordPopup
import katalon.pages.platform.admin.user.UserProfilePage
import katalon.pages.platform.common.SignInPage
import katalon.services.common.LoginService
import katalon.services.common.UserService

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inAccount("G3 Admin KSE")
	.withRole("Member")
	.getFirst()
	
email = user.email
pwd = user.pwd

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Click change password'
Page.nav(UserProfilePage).clickChangePasswordButton()

'Input valid current password, new password and confirm password'
Page.nav(ChangePasswordPopup).inputCurrentPassword(pwd, true)
							.inputNewPassword(newPassword, true)
							.inputConfirmPassword(newPassword, true)
							.clickChange()
							
'User login again with new password'
Page.nav(SignInPage).enterCredentialWithoutNavigation(user.email, newPassword)
					.clickSignIn()
					.selectCustomDomain(user.customDomain)
					.clickContinue()
					.verifySignInSuccessfully()

							
@TearDown
def resetPassword() {
	Page.nav(LoginService).loginWithEncryptedPwd(email, newPassword).getToken()
	Page.nav(UserService).changePasswordWithEncryptedPwd(newPassword, pwd)
}