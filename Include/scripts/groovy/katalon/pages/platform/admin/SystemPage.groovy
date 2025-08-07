package katalon.pages.platform.admin

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class SystemPage extends BasePage<SystemPage> {
	private TestObject systemTitle = xpath("//h5[.='System']")
	private TestObject general = btn("General")
	private TestObject permision = btn("Permission")
	private TestObject systemConfigurations = btn("System Configurations")
	private TestObject systemIntegrations = btn("System Integrations")
	
	/* ACTION FUNCTIONS*/
	
	/* VERIFY FUNCTIONS*/
	
	public SystemPage verifySystemTitle() {
		WebUI.verifyElementVisible(systemTitle)
		return this
	}
	
}
