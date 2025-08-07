import katalon.constants.platform.admin.OrganizationSubTab
import katalon.constants.platform.admin.Tab
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.organization.CreateOrganizationPopup
import katalon.pages.platform.admin.organization.CreateProjectPopup
import katalon.pages.platform.admin.organization.OrganizationManagementPage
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

'User navigate to Admin > Organization menu'
Page.nav(NavBar).naviagteToAdminItem(Tab.ORGANIZATION, OrganizationSubTab.ORGANIZATION_MANAGEMENT)

'Verify UI Org management page'
Page.nav(OrganizationManagementPage).verifyAccountId(user.accountId)
									.verifyAccountName(user.accountName)
									.verifyCreateButtonClickable()
									.verifyOrgProjectStructureListPresent()
									
'User clicks Create button and select Organization'
Page.nav(OrganizationManagementPage).clickCreateButton()
									.selectOrganizationItem()
									
'Verify create organization popup'									
Page.nav(CreateOrganizationPopup).verifyTitle()
								.verifyNameTextBoxPresent()
								.verifyParentOrganizationPresent(user.accountName)
								.verifyCancelButtonClickable()
								.verifyCreateButtonPresent()
								.clickCancelButton()
									
'Click Project item'
Page.nav(OrganizationManagementPage).clickCreateButton().selectProjectItem()

'Verify create project popup'
Page.nav(CreateProjectPopup).verifyTitle()
							.verifyCancelButtonClickable()
							.verifyCreateButtonPresent()
							.verifyNameTextBoxPresent()
							.verifyAdminDropdownFieldPresent()
							.verifyParentOrganizationPresent()
							.verifyDescriptionTextareaPresent()
