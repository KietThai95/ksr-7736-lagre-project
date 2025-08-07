package katalon.pages.platform.assests

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable
import katalon.fw.lib.BasePage

public class BaselineCollectionDetailPage extends BasePage<BaselineCollectionDetailPage>{

	//TestObject
	TestObject newBLCVer = xpath("//*[contains(@class, 'selected-version') and text() ='Version 1 (Latest Version)']")
	TestObject deleteIcon = xpath("//*[@role='img' and @aria-label='Delete']")
	
	def nameOfBCL = { String name -> xpath("//li[@class = 'MuiBreadcrumbs-li']/span[@aria-label = '$name']")}
	def imageList = {String name -> xpath("//*[@aria-label='$name']")}
	 
	//Action
	public BaselineCollectionDetailPage clickCreateBtn() {
		return this
	}
	
	public BaselineCollectionDetailPage clickDeleteIcon() {
		WebUI.click(deleteIcon)
		return this
	}
	
	public BaselineCollectionDetailPage clickDeleteBtn() {
		WebUI.click(btn("Delete"))
		return this
	}

	// Verification
	
	public BaselineCollectionDetailPage verifyNewBLC(String name) {
		WebUI.verifyElementVisible(newBLCVer)
		WebUI.verifyElementVisible(nameOfBCL(name))
		return this
	}
	
	public BaselineCollectionDetailPage verifyImageList(List<String> listImageName) {
		listImageName.each { imageName ->
			WebUI.verifyElementVisible(imageList(imageName))
		}
		return this
	}
	
	public BaselineCollectionDetailPage verifyImageIsNotPresent(String imageName) {
		WebUI.verifyElementNotPresent(text(imageName), GlobalVariable.sleepSomeTime)
		return this
	}
}
