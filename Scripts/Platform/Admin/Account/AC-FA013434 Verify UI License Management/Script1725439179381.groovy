import katalon.constants.platform.admin.AccountSubTab
import katalon.constants.platform.admin.LicenseTab
import katalon.constants.platform.admin.Tab
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.account.AssignDedicatedLicensesPopup
import katalon.pages.platform.admin.account.LicenseManagementPage
import katalon.pages.platform.admin.account.UserLicenseAssignmentPopup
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
Page.nav(NavBar).naviagteToAdminItem(Tab.ACCOUNT, AccountSubTab.LICENSE_MANAGEMENT)

'Verify license info present'
Page.nav(LicenseManagementPage).verifySeatBasedLicensesPresent()
								.verifyTestCloudSessionBasedLicensesPresent()
								.verifyKRESessionBasedLicensesPresent()
								.verifyAUTBasedLicensePresent()
								
'Verify license tab present'
Page.nav(LicenseManagementPage).verifyLicenseTabClickable(LicenseTab.KSE)
								.verifyLicenseTabClickable(LicenseTab.TESTOPS)
								
'Verify Assign dedicated licenses button present'	
Page.nav(LicenseManagementPage).clickLicenseTab(LicenseTab.KSE)
							.verifyAssignDedicatedLicensesButtonClickable()
							.verifyPurchaseButtonClickable()

'Verify organization with dedicated TO licenses present'
Page.nav(LicenseManagementPage).verifyOrgsWithDedicatedLicensePresent()
				
'Click Assigned Members button'				
Page.nav(LicenseManagementPage).clickAssignedMemberButton("AC-${user.accountId}")
								
'Verify User License Assignment popup'								
Page.nav(UserLicenseAssignmentPopup).verifyTitle(LicenseTab.KSE)
									.verifySearchFieldPresent()
									.verifyUserTablePresent()
									.clickClose()
									
'Click Assign Dedicated License button'									
Page.nav(LicenseManagementPage).clickAssignedLicenseButton()

'Verify Assign dedicated license popup'
Page.nav(AssignDedicatedLicensesPopup).verifyTitle()
										.verifyAssignlButtonPresent()
										.verifyCancelButtonClickable()
										.verifyOrgDropdwonPresent()
										.verifyAssignLicenseSourceFieldPresent()