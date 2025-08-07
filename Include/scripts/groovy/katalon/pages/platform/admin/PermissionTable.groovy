package katalon.pages.platform.admin

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.enums.platform.admin.FeatureEnum
import katalon.fw.lib.BasePage



public class PermissionTable extends BasePage<PermissionTable>{
	
	private def header = {String text -> css("div[role='columnheader'][aria-label='$text']")}
	private def subHeaderLabel = {String text -> css("div[role='columnheader'][data-field='$text'] div[aria-label]") }
	private def subFeaturesText = ["Dashboard":"DshB", "InformationBoard": "InfoB", "Messages": "Msgs", 
									"AccountGeneral": "Gen", "Subscription":"Subs", "LicenseUtilization" : "LicUtil",
									"OrganizationManagement": "OrgM", "PortfolioManagement": "PortM", "UserManagement": "UserM"
									]
	
	
	public PermissionTable verifyHeadersVisible(String... headerNames) {
		headerNames.each { label ->
			scrollToAndVerifyElementVisible(header(label))
		}
		return this
	}
	
	public PermissionTable verifyHeadersAndSubHeadersVisible(String... headerNames) {
		for(String name : headerNames) {
			println name
			scrollToAndVerifyElementVisible(header(name))
			List<String> subHeaderText = getSubFeatures(name)
			for(String subName : subHeaderText) {
				println subName + subFeaturesText[subName]
				WebUI.verifyElementText(subHeaderLabel(subName), subFeaturesText[subName])
			}
		}
		return this
	}
	
	public List<String> getSubFeatures(String mainFeature) {
		FeatureEnum f = FeatureEnum[mainFeature.toUpperCase()]
		return f.getValue().split('-')
	}
	
	public void scrollToAndVerifyElementVisible(TestObject element) {
		WebUI.verifyElementVisible(element)
		WebUI.scrollToElement(element, 5)
	}
}
