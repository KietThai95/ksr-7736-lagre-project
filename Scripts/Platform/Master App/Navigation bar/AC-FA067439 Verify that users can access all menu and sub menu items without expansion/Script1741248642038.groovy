import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.Breadcrumbs
import katalon.pages.platform.common.ComingSoonPage
import katalon.pages.platform.common.HeaderBar
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
						.getCredentials()
						.withRole("Owner")
						.inProject("Quality Engineers")
						.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Verify that users can access all menu and sub menu items without expansion'
Page.nav(HeaderBar).clickOnProjectSelector()
					.enterProjectName(user.projectName)
					.clickOnAssignedProjectName()

Page.nav(NavBar).verifyNavBarVisible()
				.verifyNavItemIsClickable("Plans")
				.clickNavItemTab("Plans")
				Page.nav(Breadcrumbs).verifyBreadcrumbsItemIsDisplayed()
									 .verifyTextPresentOnBreadcrumbsItem("Plans")
												
Page.nav(NavBar).verifyNavItemIsClickable("Tests")
				.clickNavItemTab("Tests")
				Page.nav(Breadcrumbs).verifyBreadcrumbsItemIsDisplayed()
									 .verifyTextPresentOnBreadcrumbsItem("Tests")
Page.nav(NavBar).clickNavSubMenuItemOfMenuItem("Test Cases", "Tests", "Toggle list of Tests")
				Page.nav(Breadcrumbs).verifyBreadcrumbsOnLevel2IsDisplayed("Test Cases")
Page.nav(NavBar).clickNavSubMenuItemOfMenuItem("Test Suites", "Tests", "Toggle list of Tests")
				Page.nav(Breadcrumbs).verifyBreadcrumbsOnLevel2IsDisplayed("Test Suites")
Page.nav(NavBar).verifyNavSubMenuItemOfMenuItemIsClickable("Journey Maps", "Tests", "Toggle list of Tests")

Page.nav(NavBar).verifyNavItemIsClickable("Assets")
				.clickNavSubMenuItemOfMenuItem("Test Objects", "Assets", "Toggle list of Assets")
				Page.nav(ComingSoonPage).verifyPageDisplayed()
Page.nav(NavBar).clickNavSubMenuItemOfMenuItem("Environments", "Assets", "Toggle list of Assets")
				Page.nav(ComingSoonPage).verifyPageDisplayed()
Page.nav(NavBar).clickNavSubMenuItemOfMenuItem("Test Data", "Assets", "Toggle list of Assets")
				Page.nav(ComingSoonPage).verifyPageDisplayed()
				
Page.nav(NavBar).verifyNavItemIsClickable("Executions")
				.clickNavItemTab("Executions")
				Page.nav(Breadcrumbs).verifyBreadcrumbsItemIsDisplayed()
									 .verifyTextPresentOnBreadcrumbsItem("Executions")
			
Page.nav(NavBar).verifyNavItemIsClickable("Reports")
				.clickNavItemTab("Reports")
				Page.nav(Breadcrumbs).verifyBreadcrumbsItemIsDisplayed()
									 .verifyTextPresentOnBreadcrumbsItem("Report")
Page.nav(NavBar).clickNavSubMenuItemOfMenuItem("Test Runs", "Reports", "Toggle list of Reports")
				Page.nav(Breadcrumbs).verifyBreadcrumbsOnLevel2IsDisplayed("Test Runs")
Page.nav(NavBar).clickNavSubMenuItemOfMenuItem("All Reports", "Reports", "Toggle list of Reports")
				Page.nav(Breadcrumbs).verifyBreadcrumbsOnLevel2IsDisplayed("All Reports")

Page.nav(NavBar).verifyNavItemIsClickable("Settings")
				.verifyNavSubMenuItemOfMenuItemIsClickable("General", "Settings", "Toggle list of Settings")
				.verifyNavSubMenuItemOfMenuItemIsClickable("Members", "Settings", "Toggle list of Settings")
				.verifyNavSubMenuItemOfMenuItemIsClickable("Integrations", "Settings", "Toggle list of Settings")
				.verifyNavSubMenuItemOfMenuItemIsClickable("Configurations", "Settings", "Toggle list of Settings")
