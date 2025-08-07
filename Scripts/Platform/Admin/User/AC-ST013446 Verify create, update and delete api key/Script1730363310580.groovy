import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.user.CreateAPIKeyPopup
import katalon.pages.platform.admin.user.CreateAPIKeyPopup.Expiration
import katalon.pages.platform.admin.user.DeleteAPIKeyPopup
import katalon.pages.platform.admin.user.UserSettingsPage
import katalon.pages.platform.common.HeaderBar
import katalon.pages.platform.common.SignInPage
import katalon.utilities.DateTimeUtility

String createDate = DateTimeUtility.getCurrentDateTime("MM/dd/YYYY")

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inAccount("G3 Admin")
	.withRole("Owner")
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to User Settings page'
Page.nav(HeaderBar).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.USER_SETTINGS)

'Click Create api key button'
Page.nav(UserSettingsPage).clickCreateAPIKeyButton()

'Leave name field balnk and verify error message'
Page.nav(CreateAPIKeyPopup).clickCreate().verifyKeyNameErrorMessage("Name cannot be blank.")

'Input key name'
Page.nav(CreateAPIKeyPopup).inputKeyName(apiName)
							.selectExpiration(Expiration.CUSTOM, expiration)
							.inputDescription(description)
							.clickCreate()
							
'Verify create api key successfully'
Page.nav(UserSettingsPage).verifyAPIKeyPresentInTable(apiName, createDate, "ACTIVE", expiration, description)

'Edit api key'
Page.nav(UserSettingsPage).hoverAPIKeyName(apiName)
						.clickEditButton(apiName)

'Update expiration and description'
apiName = apiName+DateTimeUtility.getCurrentDateTime()
Page.nav(CreateAPIKeyPopup).verifyUpdateTitle()
							.inputKeyName(apiName)
							.inputDescription("")
							.clickUpdate()
							
'Verify update key success'	

Page.nav(UserSettingsPage).verifyAPIKeyPresentInTable(apiName, createDate, "ACTIVE", expiration)

'Click delete api key'
Page.nav(UserSettingsPage).hoverAPIKeyName(apiName)
						.clickDeleteButton(apiName)

'Confirm delete api key'												
Page.nav(DeleteAPIKeyPopup).verifyTitle().verifyContent(apiName).clickDelete()

'Verify delete api key successfully'
Page.nav(UserSettingsPage).verifyAPIKeyNotPresentInTable(apiName, createDate, "ACTIVE", expiration, description)
