package katalon.pages.platform.admin

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage



public class ProjectPage extends BasePage<ProjectPage>{
	private TestObject projectTitle = xpath("//h5[.='Project']")
	private TestObject general = btn("General")
	private TestObject scriptRepository = btn("Script Repository")
	private TestObject projectConfigurations = btn("Project Configurations")
	private TestObject projectIntegrations = btn("Project Integrations")
	
	/* ACTION FUNCTIONS*/
	
	
	/* VERIFY FUNCTIONS*/
	
	public ProjectPage verifyProjectTitle() {
		WebUI.verifyElementVisible(projectTitle)
		return this
	}
	
}
