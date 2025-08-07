import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import external.enums.SprintStatusTypes
import external.models.JiraCredential
import external.services.JiraService
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.plans.PlansPage
import katalon.pages.platform.plans.RequirementDetailPage
import katalon.services.common.LoginService
import katalon.services.common.UserService
import katalon.services.platform.plans.PlansService

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential).getCredentials().withRole(role).inProject(project).getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)
Page.nav(HomePage).navigateTo(user.projectId)

String jiraBoard = new JiraCredential().boardName
'Navigate to Plans tab'
Page.nav(PlansPage)
	.navigateToPlanPage(user.projectId)
	.switchProject(jiraBoard)

'Create new sprint from Jira using API'
sprintId = Page.nav(JiraService).createSprint(sprintName).parseResponseBodyToJsonObject().id

'Add issue to sprint using API'
Page.nav(JiraService).moveIssueToSprint([requirement.sourceId], sprintId)

'Verify'
'- Sprint name is displayed'
Page.nav(PlansPage).verifySprintVisible(sprintName)

'Click recently created Sprint'
Page.nav(PlansPage).clickSprint(sprintName)

'Verify'
'- Sprint status is "FUTURE SPRINT"'
Page.nav(PlansPage).verifySidebarStatus(SprintStatusTypes.FUTURE.toString().toUpperCase() + " SPRINT")

'Active sprint using API'
Page.nav(JiraService).updateSprint(sprintId, ["state": SprintStatusTypes.ACTIVE.toString()])

'Verify'
'- Sprint status is updated'
Page.nav(PlansPage).verifySidebarStatus(SprintStatusTypes.ACTIVE.toString().toUpperCase() + " SPRINT")
	
'Update sprint name, start date and end date using API'
ZonedDateTime startDate = ZonedDateTime.now().plusDays(2)
ZonedDateTime endDate = ZonedDateTime.now().plusDays(4)
Page.nav(JiraService).updateSprint(sprintId, ["name" : updatedSprintName, "startDate": startDate.withZoneSameInstant(ZoneOffset.UTC).toString(), "endDate": endDate.withZoneSameInstant(ZoneOffset.UTC).toString()])

'Verify'
'- Sprint name is updated'
'- Sprint start date and end date is correct'
DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy")
Page.nav(PlansPage)
	.verifySprintVisible(updatedSprintName)
	.verifySprintNotPresent(sprintName)
	.verifySidebarDate(startDate.format(formatter), endDate.format(formatter))

'Close sprint using API'
Page.nav(JiraService).updateSprint(sprintId, ["state": SprintStatusTypes.CLOSED.toString()])

'Verify'
'- Sprint status is updated'
Page.nav(PlansPage).verifySidebarStatus(SprintStatusTypes.CLOSED.toString().toUpperCase() + " SPRINT")

'Navigate to Requirement detail'
Page.nav(RequirementDetailPage).navigateToReqDetailPage(user.projectId, requirement.id.toString())

'Verify'
'- Sprint is displayed correctly'
Page.nav(RequirementDetailPage).verifySprintVisible(updatedSprintName)

'Delete sprint using API'
Page.nav(JiraService).deleteSprint(sprintId)
isDeleted = true

'Verify'
'- Sprint is not displayed'
'The requirement detail page does not reflect real-time changes so it might take some time'
'to update the latest data before trying to refresh the page'
WebUI.delay(2)
Page.nav(RequirementDetailPage).refreshPage().verifySprintNotPresent(updatedSprintName)

'Navigate to Plans tab'
Page.nav(PlansPage)
	.navigateToPlanPage(user.projectId)
	.switchProject(jiraBoard)

'Verify'
'- Sprint is deleted'
Page.nav(PlansPage).verifySprintNotPresent(updatedSprintName)

@SetUp
def setUp() {
    'Pre-condition: Find a user to log in'
    Credential user = Page.nav(Credential).getCredentials().withRole('Owner').inProject('Platform General').getFirst()

    'Login to get the token'
    Page.nav(LoginService).loginWithEncryptedPwd(user.email, user.pwd, user.accountId).getAccessToken()

    Page.nav(UserService).getRequestHeader(user.projectId)

    'Read Test data and parse value'
    sprintName = 'Sprint AC-ST054741'
    updatedSprintName = 'Sprint Updated AC-ST054741'

    'Get sprint name and requirement from Jira'
    def jiraRequirement = Page.nav(JiraService).searchIssueByJQL()[0].fields
    def jiraSprint = jiraRequirement.customfield_10020[0]

    'Get sprintId by name from TO'
    def sprintId = Page.nav(PlansService)
		.getSprints()
		.filterByName(jiraSprint.name)[0].id

    'Get requirement by sprintId from TO'
    requirement = Page.nav(PlansService)
		.getRequirementsOfSprint(sprintId.toString())
		.filterBySummary(jiraRequirement.summary)[0]

    requirementSprintId = jiraSprint.id.toString()
}

@TearDown
def tearDown() {
    if (!(isDeleted)) {
        Page.nav(JiraService).deleteSprint(sprintId)
    }
    
    Page.nav(JiraService).moveIssueToSprint([requirement.sourceId], requirementSprintId.toInteger())
}