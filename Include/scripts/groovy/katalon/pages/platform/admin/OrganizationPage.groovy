package katalon.pages.platform.admin

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class OrganizationPage extends BasePage<OrganizationPage>{
	private TestObject orgTitle = xpath("//h5[.='Organization']")
	private TestObject orgManagement = btn("Organization Management")
	private TestObject portfolioManagement = btn("Portfolio Management")
	private TestObject userManagement = btn("User Management")
	
	/* ACTION FUNCTIONS*/
	
	/* VERIFY FUNCTIONS*/
	
	public OrganizationPage verifyOrgTitle() {
		WebUI.verifyElementVisible(orgTitle)
		return this
	}
	
}
