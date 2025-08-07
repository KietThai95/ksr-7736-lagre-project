package katalon.pages.platform.common

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class DropdownList extends BasePage<DropdownList>{
	def itemName = { name -> xpath("//*[@role='menuitem']//*[text()='$name'] | //*[@role='option']//*[text()='$name']") }

	public DropdownList clickItem(String name) {
		WebUI.click(itemName(name))
		return this
	}

	public DropdownList verifyItemsInList(List<String> lst) {
		for (item in lst) {
			WebUI.verifyElementVisible(itemName(item))
		}
		return this
	}
}
