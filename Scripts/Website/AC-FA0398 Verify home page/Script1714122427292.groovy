import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.fw.lib.Page
import katalon.pages.mkt.website.HomePage
import katalon.pages.mkt.website.HeaderPage
import katalon.pages.mkt.website.FooterPage



'Navigate to the homepage'
Page.nav(HomePage).navigateToUrl(GlobalVariable.websiteUrl)
				  .verifyCurrentUrl(GlobalVariable.websiteUrl)
				  .verifyWindownTitleMatch("Katalon AI-augmented Test Automation Platform")

'Verify the header elements'
Page.nav(HeaderPage).verifyHomePageBanner()
				    .verifyLogo()
					.verifyBtnViewDemo()
					.verifyBtnDownloadStudio()

'Verify the menus'
Page.nav(HeaderPage).verifyMenuProducts()
				    .verifyMenuSolutions()
				    .verifyMenuPricing()
				    .verifyMenuResources()

				  
'Verify the menu content'
Page.nav(HeaderPage).verifyProductMenuContent()
					.verifySolutionMenuContent()
					.verifyResourcesMenuContent()

'Verify the Main content'
Page.nav(HomePage).verifyHeroSectionTite("Create and run your tests faster at any scale.")
				  .verifyHeroSectionDesc("Katalon is your all-in-one test automation solution.")
				  .verifyHeroSectionBtnDownloadKS()
				  .verifyBtnReadTheReport()
				  .verifyKatalonSectionFeatureTitle("Make test automation easy with Katalon Studio")
				  .verifyMenuItemKatalonFeatureSection()
				  .verifyBtnExplore()
				  .verifyDownloadSectionTitle("Improve your test coverage from day one")
				  .verifyTutorialSteps()
				  .verifyDownloadSectionBtnKS()
				  .verifyProductTitles()  
				  .verifyProductListOnMain()
				  .verifyIntegrationSectionTite("Your tech stack deserves the best")
				  .verifyIntegrationSectionDesc("Quickly connect tests with dozens of native integrations, no hacky workarounds.")
				  .verifyIntegrationSectionBtnExplore()
				  .verifyCommunitySectionTite("Your Community Advantage")	
				  .verifyCommunitySectionDesc("Join the world's largest automated software testing product community. Collaborate with 0 testing pros like you. Ask questions, get answers.")		
				  .verifyCommunityOptions()  
				  .verifyAISectionTite("Say hi to AI")
				  .verifyAISectionDesc("AI empowers teams like yours to work smarter.\nKatalon’s flexible approach allows you to choose the right level of AI assistance to boost efficiency, impact, and scalability.")
				  .verifyBtnMeetKatalonAI()
				  .verifyBenefitSectionTitle("Automated software testing that supports your company at any scale")
				  .verifyBtnBookACall()
				  

'Verify the Footer content'
Page.nav(FooterPage).verifyFooterMenus()
				    .verifyFooterAddress()



