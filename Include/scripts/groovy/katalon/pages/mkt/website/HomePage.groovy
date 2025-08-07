package katalon.pages.mkt.website

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.keyword.internal.WebUIAbstractKeyword
import org.openqa.selenium.JavascriptExecutor
import com.kms.katalon.core.webui.common.WebUiCommonHelper

import org.openqa.selenium.WebDriver
import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.WebElement
import katalon.fw.lib.BaseElement
import katalon.fw.lib.BasePage
import internal.GlobalVariable
import org.openqa.selenium.By




public class HomePage extends BasePage<HomePage> {
	//[Body] Main
	static def main = "//div[@class='HomePage_wrapHomePage__zdHwS']"

	//[Body] Hero Section
	static def heroSection = "${main}//section[@class='hero_section']"
	static def heroSectionTitle = "${heroSection}//div[@class='section_title']"
	static def heroSectionDesc = "${heroSection}//h1[@class='section_desc']"
	static def heroSectionBtnDownloadStudio = "${heroSection}//div[@class='button_section']//a"

	//[Body] Intro Section
	static def introSection = "${main}//section[@class='soqr_intro_section']"
	static def introSectionBtnReadTheReport = "${introSection}//div[@class='button_section']//a"

	//[Body] Katalon Feature Section
	static def katalonSection = "${main}//section[@class='katalon_feature_section']"
	static def katalonSectionFeatureTitle = "${katalonSection}//h2[@class='section_title']"
	static def katalonSectionFeatureList = "${katalonSection}//div[@class='katalon_feature_list']"
	static def katalonSectionMenuItem = "${katalonSectionFeatureList}//div[contains(@class, 'menu_item')]"
	static def katalonSectionBtnExplore = "${katalonSectionFeatureList}//div[@class='explore_all_features_section']//a"

	//[Body] Download Section
	static def downloadSection = "${main}//section[@class='download_section']"
	static def downloadSectionTitle = "${downloadSection}//h2[@class='title']"
	static def downloadSectionTutorials = "${downloadSection}//div[@class='tutorial_step']"
	static def downloadSectionBtn = "${downloadSection}//div[@class='download_container']//a"

	//[Body] Katalon Products and Integrations Section
	static def productIntegrationSection = "${main}//section[@class='katalon_products_and_integrations_section']"
	static def productSection = "${productIntegrationSection}//div[@class = 'katalon_products']"
	static def productTitle = "${productSection}//h2"
	static def integrationSection = "${productIntegrationSection}//div[@class = 'katalon_integrations']"
	static def integrationTitle = "${integrationSection}//h2"
	static def integrationDesc = "${integrationSection}//div[@class='desc']"
	static def integrationSectionBtnExplore = "${integrationSection}//a"

	//[Body] Community Section
	static def communitySection = "${main}//section[@class='community_section']"
	static def communitySectionTitle = "${communitySection}//h2"
	static def communitySectionDesc = "${communitySection}//div[@class='desc']"
	static def communitySectionOption= "${communitySection}//a"

	//[Body] AI Section
	static def aiSection = "${main}//section[@class='ai_section']"
	static def aiSectionTitle = "${aiSection}//h2"
	static def aiSectionDesc = "${aiSection}//div[@class='desc']"
	static def aiSectionBtnMeetKatalonAI= "${aiSection}//a"

	//[Body] Katalon Benefit Section
	static def benefitSection = "${main}//section[@class='katalon_benefit_section']"
	static def benefitSectionTitle = "${benefitSection}//h2"
	static def benefitSectionBtnBookACall = "${benefitSection}//a"


	public HomePage verifyLink(String locatorXpath, String expectedHref) {
		def linkObject = xpath(locatorXpath)
		WebUI.verifyElementVisible(linkObject)
		WebUI.verifyElementClickable(linkObject)
		WebUI.verifyElementAttributeValue(linkObject, "href", expectedHref, 1)
		return this
	}

	public HomePage verifyLink(String locatorXpath, String expectedHref, String hrefDesc) {
		def linkObject = xpath(locatorXpath)
		WebUI.verifyElementVisible(linkObject)
		WebUI.verifyElementClickable(linkObject)
		WebUI.verifyElementAttributeValue(linkObject, "href", expectedHref, 1)
		WebUI.verifyElementText(linkObject, hrefDesc)
		return this
	}

	public HomePage verifyText(String locatorXpath, String expectedText) {
		def testObject = xpath(locatorXpath)
		WebUI.verifyElementText(testObject, expectedText)
		return this
	}

	public HomePage mouseOver(String locatorXpath) {
		def menuObject = xpath(locatorXpath)
		WebUI.mouseOver(menuObject)
		return this
	}
	
	public HomePage verifyHeroSectionTite(String title) {
		verifyText(heroSectionTitle, title)
		return this
	}
	
	public HomePage verifyHeroSectionDesc(String desc) {
		verifyText(heroSectionDesc, desc)
		return this
	}
	
	public HomePage verifyHeroSectionBtnDownloadKS() {
		verifyLink(heroSectionBtnDownloadStudio, GlobalVariable.websiteUrl + "/download", "Download Studio")
		return this
	}
	
	public HomePage verifyBtnReadTheReport() {
		verifyLink(introSectionBtnReadTheReport, GlobalVariable.websiteUrl + "/state-quality-2024", "Read the report")
		return this
	}
	
	public HomePage verifyKatalonSectionFeatureTitle(String title) {
		verifyText(katalonSectionFeatureTitle, title)
		return this
	}
	
	public HomePage verifyBtnExplore() {
		verifyLink(katalonSectionBtnExplore, GlobalVariable.websiteUrl + "/katalon-studio", "Explore all features")
		return this
	}

	public HomePage verifyMenuItemKatalonFeatureSection(def menuItemList) {

		menuItemList.eachWithIndex { menu, index ->

			def menuItem = "(${katalonSectionMenuItem})[${index + 1}]"
			def titleItem = "(${katalonSectionMenuItem}//h3[@class='menu_title'])[${index + 1}]"
			def descItem = "(${katalonSectionMenuItem}//div[@class='menu_desc'])[${index + 1}]"

			// Get the WebElement from the TestObject
			WebElement menuElement = WebUiCommonHelper.findWebElement(xpath(menuItem), 30)

			// Use JavaScript to scroll the element into view
			WebUI.executeJavaScript("arguments[0].scrollIntoView({block: 'center'});", Arrays.asList(menuElement))

			// Click on the menu item using JavaScript
			WebUI.executeJavaScript("arguments[0].click();", Arrays.asList(menuElement))


			verifyText(titleItem, menu.title)
			verifyText(descItem, menu.desc)
		}

		return this
	}
	
	public HomePage verifyDownloadSectionTitle(String title) {
		verifyText(downloadSectionTitle, title)
		return this
	}
	
	public HomePage verifyDownloadSectionBtnKS(String desc) {
		verifyLink(downloadSectionBtn, GlobalVariable.websiteUrl + "/download", "Download Studio")
		return this
	}	

	public HomePage verifyTutorialSteps(def tutorialSteps) {

		tutorialSteps.eachWithIndex { step, index ->

			def stepName = "(${downloadSectionTutorials}//h3[@class='step_name'])[${index + 1}]"
			def stepDesc = "(${downloadSectionTutorials}//div[@class='step_desc'])[${index + 1}]"

			verifyText(stepName, step.title)
			verifyText(stepDesc, step.desc)
		}

		return this
	}

	public HomePage verifyProductListOnMain() {
		
		def productList = [
			[href: "https://katalon.com/katalon-runtime-engine", title: "Runtime Engine", desc: "Flexible, on-prem execution for CI/CD, parallel & scheduled test execution."],
			[href: "https://katalon.com/testcloud", title: "TestCloud", desc: "Instant cloud execution with on-demand browser, OS, and mobile environments."],
			[href: "https://katalon.com/testops", title: "TestOps", desc: "Centralized testing command center with AI-powered optimizations and advanced analytics."],
			[href: "https://katalon.com/truetest", title: "TrueTest", desc: "Rapid AI-generated regression tests modeled on real user behavior."]
		]

		productList.eachWithIndex { product, index ->
			def titleXPath = "(${productSection}//h3[@class='product_name'])[${index + 1}]"
			def descXPath = "(${productSection}//div[@class='product_desc'])[${index + 1}]"
			def hrefXPath = "(${productSection}//a[contains(@class,'product_item')])[${index + 1}]"

			verifyText(titleXPath, product.title)
			verifyText(descXPath, product.desc)
			verifyLink(hrefXPath, product.href)
		}
		return this
	}

	public HomePage verifyProductTitles() {
		
		def listTitles = [
			"Expand Studio to run tests anywhere",
			"Scale to an enterprise-class platform"
		]

		listTitles.eachWithIndex { title, index ->
			def titleXpath = "(${productTitle})[${index + 1}]"
			verifyText(titleXpath, title)
		}
		return this
	}
	
	public HomePage verifyIntegrationSectionTite(String title) {
		verifyText(integrationTitle, title)
		return this
	}
	
	public HomePage verifyIntegrationSectionDesc(String desc) {
		verifyText(integrationDesc, desc)
		return this
	}
	
	public HomePage verifyIntegrationSectionBtnExplore() {
		verifyLink(integrationSectionBtnExplore, GlobalVariable.websiteUrl + "/integrations", "Explore integrations")
		return this
	}
	
	public HomePage verifyCommunitySectionTite(String title) {
		verifyText(communitySectionTitle, title)
		return this
	}
	
	public HomePage verifyCommunitySectionDesc(String desc) {
		verifyText(communitySectionDesc, desc)
		return this
	}

	public HomePage verifyCommunityOptions() {
		
		def communityOptions = [
			[href: "https://forum.katalon.com/new-topic?title=Give%20your%20topic%20a%20title&body=Type%20your%20question%20here.%20Then%20choose%20a%20suitable%20category%20and%20tag(s)", title: "Ask a question"],
			[href: "https://academy.katalon.com/", title: "Free training"],
			[href: "https://katalon.com/community-hub", title: "Meet the community"]
		]

		communityOptions.eachWithIndex { option, index ->
			def hrefXPath = "(${communitySectionOption})[${index + 1}]"
			verifyText(hrefXPath, option.title)
			verifyLink(hrefXPath, option.href)
		}
		return this
	}
	
	public HomePage verifyAISectionTite(String title) {
		verifyText(aiSectionTitle, title)
		return this
	}
	
	public HomePage verifyAISectionDesc(String desc) {
		verifyText(aiSectionDesc, desc)
		return this
	}
	
	public HomePage verifyBtnMeetKatalonAI() {
		verifyLink(aiSectionBtnMeetKatalonAI, GlobalVariable.websiteUrl + "/ai-powered-testing-platform", "Meet Katalon AI")
		return this
	}
	
	public HomePage verifyBenefitSectionTitle(String title) {
		verifyText(benefitSectionTitle, title)
		return this
	}
	
	public HomePage verifyBtnBookACall() {
		verifyLink(benefitSectionBtnBookACall, GlobalVariable.websiteUrl + "/#contact-us", "Book a call")
		return this
	}
}

