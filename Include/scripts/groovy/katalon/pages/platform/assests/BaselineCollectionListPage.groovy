package katalon.pages.platform.assests

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class BaselineCollectionListPage extends BasePage<BaselineCollectionListPage>{
	
	//TestObject
	TestObject createBtn = xpath("//button[text()='Create']")
	
	//Action
	public BaselineCollectionListPage clickCreateBtn() {
		WebUI.click(createBtn)
		return this
	}
	
	public BaselineCollectionListPage clickBLCName(String name) {
		WebUI.click(text(name))
		return this
	}

	// Verification
	
}
