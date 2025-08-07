import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.user.ChangePasswordPopup
import katalon.pages.platform.admin.user.EditUserInformationPopup
import katalon.pages.platform.admin.user.UserProfilePage
import katalon.pages.platform.common.HeaderBar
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

'User navigates to a project'
Page.nav(HomePage).navigateTo(user.projectId)

'Click user avatar > User Profile link'
Page.nav(HeaderBar).clickUserAvatar().clickUserProfileLink()

'Verify user profile page'
Page.nav(UserProfilePage).verifyTitle()
						.verifyEmail(user.email)
						.verifyEditInformationButtonClickable()
						.verifyChangePasswordButtonClickable()
						.verifyAccountInfoSection(user.accountName, user.orgName)
						.verifyProjectTablePresent()
						.verifyGetKatalonLicenseLink()
				
'Verify Edit information popup'
Page.nav(UserProfilePage).clickEditInformationButton()
Page.nav(EditUserInformationPopup).verifyTitle()
									.verifyEmail(user.email)
									.verifyTitleDropdownPresent()
									.verifyCancelButtonClickable()
									.verifySaveButtonPresent()
									.clickTitleDropdown()
									.verifyItemListOfTitleDropdown()
									.pressEsc()
									.clickCancel()
							
									
'Verify Chang Password popup'
Page.nav(UserProfilePage).clickChangePasswordButton()
Page.nav(ChangePasswordPopup).verifyTitle()
							.verifyChangeButtonClickable()
							.verifyCancelButtonClickable()
							.verifyCurrentPasswordTextboxPresent()
							.verifyNewPasswordTextboxPresent()
							.verifyConfirmPasswordTextboxPresent()
							.clickCancel()
								
'Click Account Tab and verify logged in account '
Page.nav(UserProfilePage).clickAccountTab()
						.verifyLoggedInAccountPresent(user.accountName)
			
						