package katalon.pages.mkt.website

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import katalon.fw.lib.BaseElement
import katalon.fw.lib.BasePage
import internal.GlobalVariable
import org.openqa.selenium.By


public class FooterPage extends BasePage<FooterPage>{
	
	//[Footer]
    def footer = "//div[@class='Footer_wrapFooter__2HFBG']"
	def footerContactSecion ="${footer}//div[@class='contact-left']"
	def footerContactAddress = "${footerContactSecion}//div[contains(@class, 'address')]"
	def footerContactEmailTitle = "${footerContactSecion}//a//parent::div"
	def footerContactEmail = "${footerContactSecion}//a"
	
	public FooterPage verifyLink(String locatorXpath, String expectedHref) {
		def linkObject = xpath(locatorXpath)
		WebUI.verifyElementVisible(linkObject)
		WebUI.verifyElementClickable(linkObject)
		WebUI.verifyElementAttributeValue(linkObject, "href", expectedHref, 1)
		return this
	}

	public FooterPage verifyLink(String locatorXpath, String expectedHref, String hrefDesc) {
		def linkObject = xpath(locatorXpath)
		WebUI.verifyElementVisible(linkObject)
		WebUI.verifyElementClickable(linkObject)
		WebUI.verifyElementAttributeValue(linkObject, "href", expectedHref, 1)
		WebUI.verifyElementText(linkObject, hrefDesc)
		return this
	}

	public FooterPage verifyText(String locatorXpath, String expectedText) {
		def testObject = xpath(locatorXpath)
		WebUI.verifyElementText(testObject, expectedText)
		return this
	}

	public FooterPage mouseOver(String locatorXpath) {
		def menuObject = xpath(locatorXpath)
		WebUI.mouseOver(menuObject)
		return this
	}
	
	public FooterPage verifyFooterMenus() {
		
		def footerMenus = [
			[title: "Why Katalon", items: [
				[href: "https://katalon.com/business-outcomes", title: "Business Outcomes"],
				[href: "https://katalon.com/business-outcomes#speed", title: "Speed"],
				[href: "https://katalon.com/business-outcomes#flexibility-scalability-scalability", title: "Flexibility & Scalability"],
				[href: "https://katalon.com/business-outcomes#visibility-feature-feature", title: "Visibility"],
				[href: "https://katalon.com/business-outcomes#innovation-ai-ai", title: "Innovation & AI"],
				[href: "https://katalon.com/business-outcomes#affordability-roi", title: "Affordability & ROI"],
				[href: "https://katalon.com/case-studies", title: "Success Stories"]
			]],
			[title: "Platform", items: [
				[href: "https://katalon.com/katalon-platform", title: "Platform Overview"],
				[href: "https://katalon.com/katalon-studio", title: "Katalon Studio"],
				[href: "https://katalon.com/katalon-runtime-engine", title: "Katalon Runtime Engine"],
				[href: "https://katalon.com/testcloud", title: "Katalon TestCloud"],
				[href: "https://katalon.com/testops", title: "Katalon TestOps"],
				[href: "https://katalon.com/truetest", title: "TrueTest"],
				[href: "https://katalon.com/pricing", title: "Pricing"]
			]],
			[title: "Solutions", items: [
				[href: "https://katalon.com/visual-testing", title: "Visual Testing"],
				[href: "https://katalon.com/web-testing", title: "Web Testing"],
				[href: "https://katalon.com/api-testing", title: "API Testing"],
				[href: "https://katalon.com/mobile-testing", title: "Mobile Testing"],
				[href: "https://katalon.com/desktop-testing", title: "Desktop Testing"],
				[href: "https://katalon.com/integrations", title: "Integrations"]
			]],
			[title: "Resources", items: [
				[href: "https://academy.katalon.com/", title: "Academy"],
				[href: "https://katalon.com/resources-center/blog", title: "Blog"],
				[href: "https://katalon.com/community-hub", title: "Community"],
				[href: "https://katalonsupport.force.com/katalonhelpcenter/s/", title: "Technical Support"],
				[href: "https://katalon.com/webinars", title: "Webinars"],
				[href: "https://katalon.com/download", title: "Download Katalon Studio"],
				[href: "https://katalon.com/onboarding-hub?ref=web_page", title: "Onboarding Hub"]
			]],
			[title: "Docs", items: [
				[href: "https://docs.katalon.com/docs", title: "Documentation"],
				[href: "https://katalon.com/getting-started", title: "Getting Started"],
				[href: "https://github.com/katalon-studio/docker-images", title: "Image Library on Docker"],
				[href: "https://github.com/katalon-studio", title: "Sample Projects on GitHub"]
			]],
			[title: "Company", items: [
				[href: "https://katalon.com/about-us", title: "About Katalon"],
				[href: "https://katalon.com/careers", title: "Careers"],
				[href: "https://katalon.com/webinars#event", title: "Events"],
				[href: "https://katalon.com/resources-center/blog#news", title: "News"],
				[href: "https://katalon.com/partners", title: "Partners"]
			]]
		]
		
		footerMenus.eachWithIndex { menu, index ->
			def footerSection = "(${footer}//div[contains(@class, 'footer-section')])[${index + 1}]"
			def footerTitle = "${footerSection}//div[contains(@class, 'title')]"
						
			WebUI.verifyElementText(xpath(footerTitle), menu.title)
			
			def itemLists = menu.items
			itemLists.eachWithIndex{ items, itemIndex ->
				def footerLink = "(${footerSection}//a[contains(@class, 'link')])[${itemIndex + 1}]"
				verifyLink(footerLink, items.href, items.title)
			}
		}
		return this

	}
	
	public FooterPage verifyFooterAddress() {
				
		def contactInfo = [
			address: "1720 Peachtree Street NW, Suite 870, Atlanta, GA 30309",
			emails: [
				[title: "General inquiries: business@katalon.com", email: "mailto:business@katalon.com"],
				[title: "Legal inquiries: legal@katalon.com", email: "mailto:legal@katalon.com"],
				[title: "Partnership inquiries: partner@katalon.com", email: "mailto:partner@katalon.com"]
			]
		]
		
		verifyText(footerContactAddress, contactInfo.address)
		def emailList = contactInfo.emails
		emailList.eachWithIndex{ email, index ->
			def emailTitleXpath = "(${footerContactEmailTitle})[${index + 1}]"
			def emailXpath = "(${footerContactEmail})[${index + 1}]"
			verifyText(emailTitleXpath, email.title)
			verifyLink(emailXpath, email.email)
		}
		
		return this
		
	}
	
}
