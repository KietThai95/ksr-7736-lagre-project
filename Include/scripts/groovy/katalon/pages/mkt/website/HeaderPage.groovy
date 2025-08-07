package katalon.pages.mkt.website

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import katalon.fw.lib.BaseElement
import katalon.fw.lib.BasePage
import internal.GlobalVariable
import org.openqa.selenium.By


public class HeaderPage extends BasePage<HeaderPage> {

	//Header
	def header = "//div[@id='katalon_header']"

	//Banner Section
	def bannerSection = "${header}//section[@class='homepage_banner']"
	def bannerSectionContent = "${bannerSection}//span[@class='semibold_text']"
	def bannerSectionLnkReadMore = "${bannerSection}//a[text()='READ MORE']"
	def bannerSectionLnkContactUs = "${header}//a[@href='/contact-us']"
	def bannerSectionLnkMyAccount = "${header}//a[text()='My account']"
	def bannerSectionLnkLogin = "${header}//a[text()='Log in']"
	def bannerSectionLnkLogout = "${header}//a[text()='Log out']"

	//ReBrand Menu Section
	def rebrand = "${header}//section[@class='rebrand_header undefined']"
	def rebrandSectionLogo = "${rebrand}//a[@class='katalon_logo']"
	def rebrandSectionbtnViewDemo = "${rebrand}//a[text()='View demo']"
	def rebrandSectionbtnDownloadStudio = "${header}//a[text()='Download Studio']"


	//[Header] 'Products' menu
	def productMenu = "//div[@class='top_nav_title' and text()='Products']"
	def productMenuContent = "//div[@class='top_nav_dropdown products']"
	def productMenuLeftContent = "${productMenuContent}//div[@class='left_content']"
	def productMenuLeftTitle = "${productMenuLeftContent}//div[@class='category_title']"
	def productMenuKSLink = "${productMenuLeftContent}//a[@class='product_information']"
	def productMenuKSTitle = "${productMenuLeftContent}//div[@class='title']"
	def productMenuKSDesc = "${productMenuLeftContent}//div[@class='desc']"
	def productMenuRightContent = "${productMenuContent}//div[@class='right_content']"
	def productMenuRightTitles = "${productMenuRightContent}//div[@class='category_title']"
	def productMenuLearnMoreLink = "${productMenuContent}//following-sibling::div//a[text()='Learn more']"
	def productMenuIntegrationLink = "${productMenuContent}//following-sibling::div//a[text()='Integrations']"

	//[Header] 'Solutions' menu
	def solutionMenu = "//div[@class='top_nav_title' and text()='Solutions']"
	def solutionMenuContent = "//div[@class='top_nav_dropdown solutions']"
	def solutionMenuLeftApplication = "${solutionMenuContent}//div[@class='application_under_test']"
	def solutionMenuApplicationTitle = "${solutionMenuLeftApplication}//div[@class='application_title']"
	def solutionMenuRightIndustries = "${solutionMenuContent}//div[@class='industry']"
	def solutionMenuIndustriesTitle = "${solutionMenuRightIndustries}//div[@class='industry_title']"

	//[Header] 'Pricing' menu
	def menuPricing = "//div[@class='top_nav_title' and text()='Pricing']"

	//[Header] 'Resources' menu
	def resourceMenu = "//div[@class='top_nav_title' and text()='Resources']"
	def resourceMenuContent = "//div[@class='top_nav_dropdown resources']"
	def resourceMenuLeftContent = "${resourceMenuContent}//div[@class='resources_left_content']"
	def resourceMenuLeftTitle = "${resourceMenuLeftContent}//div[@class='resources_title']"
	def resourceMenuRightContent = "${resourceMenuContent}//div[@class='resources_right_content']"


	public HeaderPage verifyLink(String locatorXpath, String expectedHref) {
		def linkObject = xpath(locatorXpath)
		WebUI.verifyElementVisible(linkObject)
		WebUI.verifyElementClickable(linkObject)
		WebUI.verifyElementAttributeValue(linkObject, "href", expectedHref, 1)
		return this
	}

	public HeaderPage verifyLink(String locatorXpath, String expectedHref, String hrefDesc) {
		def linkObject = xpath(locatorXpath)
		WebUI.verifyElementVisible(linkObject)
		WebUI.verifyElementClickable(linkObject)
		WebUI.verifyElementAttributeValue(linkObject, "href", expectedHref, 1)
		WebUI.verifyElementText(linkObject, hrefDesc)
		return this
	}

	public HeaderPage verifyText(String locatorXpath, String expectedText) {
		def testObject = xpath(locatorXpath)
		WebUI.verifyElementText(testObject, expectedText)
		return this
	}

	public HeaderPage mouseOver(String locatorXpath) {
		def menuObject = xpath(locatorXpath)
		WebUI.mouseOver(menuObject)
		return this
	}

	public HeaderPage verifyLinkList(List<Map<String, String>> linkList, def sectionXpath, def classHref) {
		linkList.eachWithIndex { link, index ->
			def titleXPath = "(${sectionXpath}//div[@class='content_title'])[${index + 1}]"
			def descXPath = "(${sectionXpath}//div[@class='content_desc'])[${index + 1}]"
			def hrefXPath = "(${sectionXpath}//a[@class='${classHref}'])[${index + 1}]"

			verifyText(titleXPath, link.title)
			verifyText(descXPath, link.desc)
			verifyLink(hrefXPath, link.href)
		}
		return this
	}

	public HeaderPage verifyHomePageBanner() {
		verifyText(bannerSectionContent, "Katalon rated as G2 Enterprise Leader")
		verifyLink(bannerSectionLnkReadMore, "https://katalon.com/resources-center/blog/katalon-g2-awards-summer-2024", "READ MORE")
		verifyLink(bannerSectionLnkContactUs, GlobalVariable.websiteUrl +  "/contact-us", "Contact us")
		verifyLink(bannerSectionLnkLogin, GlobalVariable.websiteUrl +  "/sign-in?ref=header_login_btn", "Log in")
		verifyLink(bannerSectionLnkLogin, GlobalVariable.websiteUrl +  "/sign-in?ref=header_login_btn", "Log in")
		return this
	}

	public HeaderPage verifyLogo() {
		verifyLink(rebrandSectionLogo, GlobalVariable.websiteUrl)
		return this
	}

	public HeaderPage verifyBtnViewDemo() {
		verifyLink(rebrandSectionbtnViewDemo, GlobalVariable.websiteUrl + "/view-a-demo", "View demo")
		return this
	}

	public HeaderPage verifyBtnDownloadStudio() {
		verifyLink(rebrandSectionbtnDownloadStudio, GlobalVariable.websiteUrl + "/download", "Download Studio")
		return this
	}

	public HeaderPage verifyIndustryLinks(List<Map<String, String>> industryList) {

		industryList.eachWithIndex { industry, index ->
			def hrefXPath = "(${solutionMenuRightIndustries}//a[@class='industry_item'])[${index + 1}]"
			verifyText(hrefXPath, industry.title)
			verifyLink(hrefXPath, industry.href)
		}
		return this
	}

	public HeaderPage verifyResourcesRightSide(List<Map<String, String>> resourceMenuRight) {

		resourceMenuRight.eachWithIndex { subMenu, index ->
			def titleXPath = "(${resourceMenuRightContent}//div[@class='resource_title'])[${index + 1}]"

			WebUI.verifyElementText(xpath(titleXPath), subMenu.title)

			def itemLists = subMenu.items
			itemLists.eachWithIndex{ items, itemIndex ->
				def hrefXPath = "(${titleXPath}//following-sibling::a[@class='resource_item'])[${itemIndex + 1}]"
				def hrefTitleXpath = "${hrefXPath}//div[@class='title']"

				verifyLink(hrefXPath, items.href)
				verifyText(hrefTitleXpath, items.title)
			}
		}
		return this
	}

	public HeaderPage verifyProductRightTitles(def rightTitles) {

		rightTitles.eachWithIndex { title, index ->
			def rightTitlesXpath = "(${productMenuRightContent}//div[@class='category_title'])[${index + 1}]"
			verifyText(rightTitlesXpath, title)
		}
		return this
	}

	public HeaderPage verifyMenuProducts() {
		WebUI.verifyElementVisible(xpath(productMenu))
		return this
	}

	public HeaderPage verifyMenuSolutions() {
		WebUI.verifyElementVisible(xpath(solutionMenu))
		return this
	}

	public HeaderPage verifyMenuPricing() {
		WebUI.verifyElementVisible(xpath(menuPricing))
		mouseOver(menuPricing)
		WebUI.verifyElementNotVisible(xpath("//div[@class='content_container']"))
		return this
	}

	public HeaderPage verifyMenuResources() {
		WebUI.verifyElementVisible(xpath(resourceMenu))
		WebUI.mouseOver(xpath(resourceMenu))
		return this
	}

	public HeaderPage verifyProductMenuContent() {
		def rightSectionTitles = [
			"EXPAND TO RUN AUTOMATED TESTS ANYWHERE",
			"SCALE TO AN ENTERPRISE-CLASS PLATFORM"
		]
		def productList = [
			[href: "https://katalon.com/katalon-runtime-engine", title: "Runtime Engine", desc: "Flexible, on-prem execution for CI/CD, parallel & scheduled test execution."],
			[href: "https://katalon.com/testcloud", title: "TestCloud", desc: "Instant, cloud execution with on-demand browser, OS, and mobile environments."],
			[href: "https://katalon.com/testops", title: "TestOps", desc: "Centralized command center with AI-powered testing & advanced analytics."],
			[href: "https://katalon.com/truetest", title: "TrueTest", desc: "Rapid, AI-generated regression tests modeled on real user behavior."]
		]
		mouseOver(productMenu)
		verifyText(productMenuLeftTitle, 'CREATE AUTOMATED TESTS FASTER: FOR TEAMS OF ANY SIZE')
		verifyLink(productMenuKSLink, GlobalVariable.websiteUrl + "/katalon-studio")
		verifyText(productMenuKSTitle, 'Katalon Studio')
		verifyText(productMenuKSDesc, 'Quickly create your tests with low-code, full-code scripting, or AI for web, mobile, desktop, and API.')
		verifyProductRightTitles(rightSectionTitles)
		verifyLinkList(productList, productMenuRightContent, "product_item")
		verifyLink(productMenuLearnMoreLink, GlobalVariable.websiteUrl + "/katalon-studio")
		verifyLink(productMenuIntegrationLink, GlobalVariable.websiteUrl + "/integrations")
		mouseOver(rebrandSectionLogo) //collapse the selected menu
		return this
	}

	public HeaderPage verifySolutionMenuContent() {
		def applicationList = [
			[href: "https://katalon.com/web-testing", title: "Web Testing", desc: "Quickly create your tests, debug with advanced tools, and execute across multiple browsers."],
			[href: "https://katalon.com/api-testing", title: "API Testing", desc: "Streamline your testing for any API architecture, and unify API, web, and mobile testing in one platform."],
			[href: "https://katalon.com/mobile-testing", title: "Mobile Testing", desc: "Easily and efficiently test your Android and iOS apps across browsers, devices, and operating systems."],
			[href: "https://katalon.com/desktop-testing", title: "Desktop Testing", desc: "Test your Windows apps with Studio, simplifying workflows and seamlessly transitioning between AUTs within one tool."]
		]
		def industryList = [
			[href: "https://katalon.com/finance-software-testing", title: "Finance"],
			[href: "https://katalon.com/retail-software-testing", title: "Retail"],
			[href: "https://katalon.com/telecom-software-testing", title: "Telecoms"],
			[href: "https://katalon.com/utility-software-testing", title: "Utility"],
			[href: "https://katalon.com/healthcare-software-testing", title: "Healthcare"],
			[href: "https://katalon.com/government-software-testing", title: "Government"],
		]
		mouseOver(solutionMenu)
		verifyText(solutionMenuApplicationTitle, 'Application Under Test')
		verifyLinkList(applicationList, solutionMenuLeftApplication, "application_item")
		verifyText(solutionMenuIndustriesTitle, 'SOLUTIONS BY INDUSTRY')
		verifyIndustryLinks(industryList)
		mouseOver(rebrandSectionLogo) //collapse the selected menu
		return this
	}

	public HeaderPage verifyResourcesMenuContent() {
		def leftResourcesList = [
			[href: "https://katalon.com/community-hub", title: "Community Help", desc: "Get help, advice, tips, and tricks from thousands of testing pros like you."],
			[href: "https://docs.katalon.com/", title: "Product Docs", desc: "Explore detailed step-by-step guides, feature specs, and release notes to support your work."],
			[href: "https://academy.katalon.com/", title: "Training and Certification", desc: "Access over 50 free courses to enhance your testing skills and earn certifications on Katalon’s tools."],
			[href: "https://developers.katalon.com/reference/api-reference", title: "API Docs", desc: "Enhance your test orchestration at scale with custom integrations via our TestOps API."]
		]
		def rightResoucesList = [
			[title: "EXPLORE", items: [
					[href: "https://katalon.com/resources-center/blog", title: "Blog"],
					[href: "https://katalon.com/integrations", title: "Integrations"],
					[href: "https://katalon.com/webinars", title: "Webinars"],
					[href: "https://katalon.com/case-studies", title: "Success stories"]
				]],
			[title: "COMPANY", items: [
					[href: "https://katalon.com/about-us", title: "About us"],
					[href: "https://katalon.com/careers", title: "Careers"],
					[href: "https://katalon.com/partners", title: "Find a Partner"],
					[href: "https://katalon-inc.my.site.com/katalonhelpcenter/s/", title: "Technical support"],
					[href: "https://katalon.com/contact-us", title: "Contact Sales"]
				]]
		]
		mouseOver(resourceMenu)
		verifyText(resourceMenuLeftTitle, 'Unlock your full testing potential')
		verifyLinkList(leftResourcesList, resourceMenuLeftContent, "resource_block_item")
		verifyResourcesRightSide(rightResoucesList)
		mouseOver(rebrandSectionLogo) //collapse the selected menu
		return this
	}
}


