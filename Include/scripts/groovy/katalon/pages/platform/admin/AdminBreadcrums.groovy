package katalon.pages.platform.admin

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage
import katalon.pages.platform.common.NavBar

import org.openqa.selenium.WebElement

public class AdminBreadcrumbs extends BasePage<AdminBreadcrumbs>{
	
	public AdminBreadcrumbs verifyBreadcrumbsList(String[] breadcrumItems) {
		List<WebElement> breadcrumbList = WebUI.findWebElements(css("nav>ol>li>h6"), 5)
		
		for(int i = 0; i < breadcrumbList.size(); i++) {
			WebUI.verifyEqual(breadcrumbList.get(i).getText(), breadcrumItems[i])
		}
		
		return this
	}
	
	
}
