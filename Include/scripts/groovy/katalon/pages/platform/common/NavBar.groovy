package katalon.pages.platform.common
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.constants.platform.admin.Tab
import katalon.fw.lib.BasePage

public class NavBar extends BasePage<NavBar>{
	private def navBar = xpath("//div[@id='navbar']")
	private def navItem = {String text -> xpath("//li[contains(@class,'MuiListItem-root')]//div[@aria-label='$text']") }
	private def navSubItem = {String text -> xpath("//div[contains(@class,'KatalonListItem')][@aria-label='$text']")}

	private def navItemNotExpand = { String text -> css(".MuiListItem-root a[href*='${text.toLowerCase().replaceAll(" ", "-")}']") }
	private def navItemDisable = {String text -> xpath("//a[contains(@class,'Mui-disabled')]//div[contains(@class,'MuiListItemText-root')][./span[text()='$text']]") }

	private def collapseOnNavItem = {String text -> xpath("//button[@aria-label='$text']//*[local-name()='svg' and @data-icon='chevron-up']")}
	private def expandOnNavItem = {String text -> xpath("//button[@aria-label='$text']//*[local-name()='svg' and @data-icon='chevron-down']")}

	private def expandIcon = css("button[aria-label='Toggle navbar']")
	private def collapseIcon = css("button[aria-label='Toggle navbar']")

	private def navBarIsExpanded = xpath("//*[local-name()='svg' and @aria-label='Collapse drawer']")
	private def navBarIsCollapsed = xpath("//*[local-name()='svg' and @aria-label='Expand drawer']")

	private def navSubItemWithTabName = {String mainTabName,tabName -> xpath("//div[@aria-label='$mainTabName']/../../following-sibling::li//div[@aria-label='$tabName']")}

	public NavBar verifyNavBarVisible() {
		WebUI.verifyElementVisible(navBar)
		return this
	}

	public NavBar expand() {
		WebUI.click(expandIcon)
		return this
	}

	public NavBar collapse() {
		WebUI.click(collapseIcon)
		return this
	}

	/* Hover on menu item */	
	public NavBar hoverNavItemTab(String navItemName) {
		WebUI.mouseOver(navItem(navItemName))
		return this
	}

	public NavBar hoverExpand() {
		WebUI.mouseOver(expandIcon)
		return this
	}

	public NavBar hoverTestsTab() {
		WebUI.mouseOver(navItemNotExpand("Tests"))
		return this
	}

	private TestObject getNavItem(String name, boolean isExpand) {
		return isExpand ? navItem(name) : navItemNotExpand(name)
	}

	/* Click on menu item */
	public NavBar clickNavItemTab(String navItemName) {
		WebUI.click(navItem(navItemName))
		return this
	}

	public NavBar clickPlansTab(boolean isExpand = false) {
		WebUI.click(getNavItem("Plans", isExpand))
		return this
	}

	public NavBar clickTestsTab() {
		WebUI.click(navItem("Tests"))
		return this
	}

	public NavBar clickTestCasesTab(boolean isExpand = false) {
		WebUI.click(getNavItem("Test Cases", isExpand))
		return this
	}

	public NavBar clickTestSuitesTab(boolean isExpand = false) {
		WebUI.click(getNavItem("Test Suites", isExpand))
		return this
	}

	public NavBar clickReportsTab() {
		WebUI.click(navItem("Reports"))
		return this
	}

	public NavBar clickAdminTab() {
		WebUI.click(navItem("Admin"))
		WebUI.click(css("button[aria-label='Toggle list of Admin']"))
		return this
	}

	public NavBar clickAccountTab() {
		clickDynamicTab(Tab.ACCOUNT)
		return this
	}

	public NavBar clickOrganizationTab() {
		clickDynamicTab(Tab.ORGANIZATION)
		return this
	}

	public NavBar clickOrgTab() {
		clickDynamicTab(Tab.ORG)
		return this
	}

	public NavBar clickSystemTab() {
		clickDynamicTab(Tab.SYSTEM)
		return this
	}

	public NavBar clickProjectTab() {
		clickDynamicTab(Tab.PROJECT)
		return this
	}

	public NavBar clickDynamicTab(String tabName) {
		click(navItem(tabName))
		return this
	}

	public NavBar naviagteToAdminItem(String tabName, String subtabName) {
		expand()

		if(!tabName.equals("Account")) {
			expandNavItem("Toggle list of ${tabName}")
		}

		click(navSubItemWithTabName(tabName, subtabName))

		collapse()
		return this
	}

	/*Action to click sub menu items*/
	public NavBar clickNavSubMenuItemOfMenuItem(String subMenuItemName, String menuItemName, String expandNavItem) {
		if(WebUI.verifyElementVisible(navBarIsCollapsed)) {
			hoverNavItemTab(menuItemName)
			WebUI.click(navSubItem(subMenuItemName))
		}
		else {
			expandNavItem(expandNavItem)
			clickNavItemTab(subMenuItemName)
		}
		return this
	}

	/* Click on the collapse or expand of nav menu item */
	public NavBar collapseNavItem(String navItem) {
		WebUI.click(collapseOnNavItem(navItem))
		return this
	}

	public NavBar expandNavItem(String navItem) {
		WebUI.click(expandOnNavItem(navItem))
		return this
	}
	/* Verify Element Is Click Able */
	public NavBar verifyNavItemIsClickable(String navItemName) {
		WebUI.verifyElementClickable(navItem(navItemName))
		return this
	}

	public NavBar verifyNavSubMenuItemOfMenuItemIsClickable(String subMenuItemName, String menuItemName, String expandNavItem) {
		if(WebUI.verifyElementVisible(navBarIsCollapsed)) {
			hoverNavItemTab(menuItemName)
			WebUI.verifyElementClickable(navSubItem(subMenuItemName))
		}
		else {
			WebUI.verifyElementClickable(navItem(menuItemName))
			expandNavItem(expandNavItem)
			WebUI.verifyElementClickable(navItem(subMenuItemName))
		}
		return this
	}

	public NavBar verifyCollapsedNavItemIsClickable(String navItem) {
		WebUI.verifyElementClickable(collapseOnNavItem(navItem))
		return this
	}

	public NavBar verifyExpandedNavItemIsClickable(String navItem) {
		WebUI.verifyElementClickable(expandOnNavItem(navItem))
		return this
	}

	/* Verify Element Is Not Click Able */
	public NavBar verifyNavItemIsDisabled(String navItemName) {
		WebUI.verifyElementVisible(navItemDisable(navItemName))
		return this
	}

	/* Verify Element Is Displayed */
	public NavBar verifyTextNoPermissionIsDisplayed() {
		WebUI.verifyTextPresent("No permissions", false)
		return this
	}

	public NavBar verifyCollapseIconIsDisplayed() {
		WebUI.verifyElementVisible(collapseIcon)
		return this
	}

	public NavBar verifyExpandIconIsDisplayed() {
		WebUI.verifyElementVisible(expandIcon)
		return this
	}

	public NavBar verifyDynamicSubTabPresent(String tabName) {
		verifyElementVisible(css("div[aria-label='${tabName}']"), 30)
		return this
	}
}
