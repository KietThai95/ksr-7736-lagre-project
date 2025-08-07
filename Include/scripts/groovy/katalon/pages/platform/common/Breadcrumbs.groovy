package katalon.pages.platform.common
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import katalon.fw.lib.BasePage

public class Breadcrumbs extends BasePage<NavBar>{
	private def breadcrumbsItem = xpath("//nav[contains(@class,'MuiBreadcrumbs')]//li[contains(@class,'MuiBreadcrumbs-li')]")
	private def breadcrumbsPageName = {String pageName -> xpath("//nav[contains(@class,'MuiBreadcrumbs')]//li[contains(@class,'MuiBreadcrumbs-li')]//span[text()='$pageName']")}
	private def breadcrumbsLevel2 = xpath("//nav[contains(@class,'MuiBreadcrumbs')]//li[contains(@class,'MuiBreadcrumbs-li')][2]")
	private def testRunNameBreadcrumbs = {String testRunName -> xpath("//a[@data-testid='test-run-header-breadcrumbs-schedule-detail'][text()='$testRunName']")}
	private def projectSettingsItem = {String projectItem -> xpath("//div[@data-testid='katalon-one']//div[contains(@class,'MuiBox-root')][text()='$projectItem']")}
	
	public Breadcrumbs verifyBreadcrumbsItemIsDisplayed() {
		WebUI.verifyElementVisible(breadcrumbsItem)
		return this
	}

	public Breadcrumbs verifyDisplayedBreadcrumbsIsOnPage(String pageName) {
		WebUI.verifyElementVisible(breadcrumbsPageName(pageName))
		return this
	}

	public Breadcrumbs verifyBreadcrumbsOnLevel2IsDisplayed(String pageName) {
		WebUI.verifyElementText(breadcrumbsLevel2, pageName)
		return this
	}
	
	public Breadcrumbs verifyTextPresentOnBreadcrumbsItem(String breadcrumbsItemName) {
		WebUI.verifyElementText(breadcrumbsItem, breadcrumbsItemName)
		return this
	}
	
	public Breadcrumbs verifyTextPresentOnProjectSettings(String projectItem) {
		WebUI.verifyElementVisible(projectSettingsItem(projectItem))
		return this
	}

	public Breadcrumbs verifyTestRunNameIsDisplayedOnHeaderBreadcrumbs(String testRunName) {
		WebUI.verifyElementVisible(testRunNameBreadcrumbs(testRunName))
		return this
	}
}
