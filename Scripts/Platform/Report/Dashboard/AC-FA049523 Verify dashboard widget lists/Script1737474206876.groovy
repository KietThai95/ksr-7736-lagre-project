import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testdata.TestDataFactory

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.DashboardPage as DashboardPage

Credential user = Page.nav(Credential).getCredentials().inProject('RA Solid Project').getFirst()

'User login to Platform'

'Navigate to Home Dashboard'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

Page.nav(HomePage).navigateTo(user.projectId)

Page.nav(DashboardPage).waitUntilPageIsDisplayed()

'Click on Edit Button'
Page.nav(DashboardPage).switchEmbeddedSupersetIFrame()
					   .waitUntilPageIsDisplayed()
					   .clickOptionBtn()
					   .clickDashboardOptionMenuItem("Edit dashboard")
					   .waitUntilPageIsDisplayed()
					   .getEditorWitgetList()

'Verify the list of widgets (Report Library)'
TestData widgetList = TestDataFactory.findTestData('Data Files/Platform/Reports/Test Cases/AC-FA049523')

for (row = 1; row <= widgetList.getRowNumbers(); row++) {
    String widgetDisplayStatus = widgetList.getObjectValue(2, row)

    if (widgetDisplayStatus.toBoolean()) {
        Page.nav(DashboardPage).verifyWidgetIsVisibleOnEditorList(widgetList.getObjectValue(1, row))
    } else {
'Verify removed or hidden widgets no longer display on list'
        Page.nav(DashboardPage).verifyWidgetIsNotVisibleOnEditorList(widgetList.getObjectValue(1, row))
    }
}

