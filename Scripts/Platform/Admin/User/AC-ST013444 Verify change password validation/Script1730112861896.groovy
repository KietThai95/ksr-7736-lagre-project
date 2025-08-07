import katalon.constants.platform.admin.Message
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.user.ChangePasswordPopup
import katalon.pages.platform.admin.user.UserProfilePage
import katalon.pages.platform.common.SignInPage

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

'Leave all fields blank and click Change button'
Page.nav(ChangePasswordPopup).clickChange()
							.verifyCurrentPasswordErrorMessage("Please fill in Current Password")
							.verifyNewPasswordErrorMessage("Please fill in New Password")
							.verifyConfirmPasswordErrorMessage("Please fill in Confirm Password")
							
'Input invalid new password and verify error'
Page.nav(ChangePasswordPopup).inputNewPassword("123")
							.verifyNewPasswordErrorMessage(Message.INVALID_FORMAT_PASSWORD)
							
'Input confirm password different from new password and verify error'
Page.nav(ChangePasswordPopup).inputConfirmPassword("111")
							.verifyConfirmPasswordErrorMessage(Message.PASSWORD_NOT_MATCH)

'Input same current and new password and verify error'		
Page.nav(ChangePasswordPopup).inputCurrentPassword(newPassword)		
							.inputNewPassword(newPassword)	
							.verifyNewPasswordErrorMessage(Message.NEW_PASSWORD_MATCH_CURRENT)
							
'Input wrong current password and verify error'
Page.nav(ChangePasswordPopup).inputCurrentPassword("a")
							.inputConfirmPassword(newPassword)
							.clickChange()
							.verifyErrorDialog(Message.CURRENT_PASSWORD_INCORRECT)
