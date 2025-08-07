import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.constants.platform.admin.LicenseTab
import katalon.constants.platform.admin.Message
import katalon.constants.platform.admin.OrganizationSubTab
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.organization.ChangeLicenseSourcePopup
import katalon.pages.platform.admin.organization.UserDetailPage
import katalon.pages.platform.admin.organization.UserManagementPage
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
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
accountId = user.accountId

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Organization page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.USER_MANAGEMENT_URL)

'Search and select user'
Page.nav(UserManagementPage).searchUser(member.email).selectUser(member.email.toLowerCase())

'Click change TO license source'
Page.nav(UserDetailPage).clickChangeLicenseSource(LicenseTab.TESTOPS)

'Select TO license sourece'
Page.nav(ChangeLicenseSourcePopup).clickLicenseSourceDropdown()
									.selectLicenseSourceItem(accountId)
									.clickSave()
'Verify TO license source value'									
Page.nav(UserDetailPage).verifyLicenseSourceValue(LicenseTab.TESTOPS, user.accountName)

'Click change KSE license source'
Page.nav(UserDetailPage).clickChangeLicenseSource(LicenseTab.KSE)

'Select KSE license sourece'
Page.nav(ChangeLicenseSourcePopup).clickLicenseSourceDropdown()
									.selectLicenseSourceItem(accountId)
									.clickSave()
'Verify KSE license source value'
Page.nav(UserDetailPage).verifyLicenseSourceValue(LicenseTab.KSE, user.accountName)

'Click change TO Guest license source'
Page.nav(UserDetailPage).clickChangeLicenseSource(LicenseTab.TESTOPS_GUEST)

'Select TO Guest license sourece'
Page.nav(ChangeLicenseSourcePopup).clickLicenseSourceDropdown()
									.selectLicenseSourceItem(accountId)
									.clickSave()
									
'Verify TO Guest license source value'
Page.nav(UserDetailPage).verifyLicenseSourceValue(LicenseTab.TESTOPS_GUEST, user.accountName)

'Unassign all license sources and verify error'
Page.nav(UserDetailPage).clickChangeLicenseSource(LicenseTab.TESTOPS_GUEST)
Page.nav(ChangeLicenseSourcePopup).clickLicenseSourceDropdown()
									.selectLicenseSourceItem('0')
									.clickSave()
Page.nav(UserDetailPage).verifyLicenseSourceValue(LicenseTab.TESTOPS_GUEST, "-")
						.clickChangeLicenseSource(LicenseTab.TESTOPS)
Page.nav(ChangeLicenseSourcePopup).clickLicenseSourceDropdown()
									.selectLicenseSourceItem('0')
									.clickSave()
Page.nav(UserDetailPage).verifyLicenseSourceValue(LicenseTab.TESTOPS, "-")
						.clickChangeLicenseSource(LicenseTab.KSE)
Page.nav(ChangeLicenseSourcePopup).clickLicenseSourceDropdown()
									.selectLicenseSourceItem('0')
									.clickSave()
									.verifyError(Message.LICENSE_SOURCE_ERROR)
