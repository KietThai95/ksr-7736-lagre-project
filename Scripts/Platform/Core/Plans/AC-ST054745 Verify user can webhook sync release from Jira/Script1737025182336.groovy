import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import external.enums.ReleaseStatusTypes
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

String jiraProject = new JiraCredential().boardName
'Click Plans tab'
Page.nav(PlansPage)
	.navigateToPlanPage(user.projectId)
	.switchProject(jiraProject)

'Create new release from Jira using API'
releaseId = Page.nav(JiraService).createRelease(releaseName, desc).parseResponseBodyToJsonObject().id

'Add issue to release using API'
Page.nav(JiraService).moveIssueToRelease(requirement.sourceId, releaseId)

'Verify'
'- Release name is displayed'
Page.nav(PlansPage).verifyReleaseVisible(releaseName)

'Click recently created release'
Page.nav(PlansPage).clickRelease(releaseName)

'Verify'
'- release status is "FUTURE"'
Page.nav(PlansPage).verifySidebarStatus(ReleaseStatusTypes.UNRELEASED.toString().toUpperCase())

'Release a fix version using API'
Page.nav(JiraService).updateRelease(releaseId, ["released": true])

'Verify'
'- Release status is updated'
Page.nav(PlansPage).verifySidebarStatus(ReleaseStatusTypes.RELEASED.toString().toUpperCase())
	
'Update release name, start date and end date using API'
ZonedDateTime startDate = ZonedDateTime.now().plusDays(2).withZoneSameInstant(ZoneOffset.UTC)
ZonedDateTime releaseDate = ZonedDateTime.now().plusDays(4).withZoneSameInstant(ZoneOffset.UTC)
DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
Page.nav(JiraService).updateRelease(releaseId, ["name" : updatedReleaseName, "startDate": startDate.format(formatter), "releaseDate": releaseDate.format(formatter)])

'Verify'
'- release name is updated'
'- release start date and end date is correct'
formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy")
Page.nav(PlansPage)
	.verifyReleaseVisible(updatedReleaseName)
	.verifyReleaseNotPresent(releaseName)
	.verifySidebarDate(releaseDate.format(formatter))

'Close release using API'
Page.nav(JiraService).updateRelease(releaseId, ["archived": true])

'Verify'
'- release status is updated'
Page.nav(PlansPage).verifyReleaseNotPresent(updatedReleaseName)

'Navigate to Requirement detail'
Page.nav(RequirementDetailPage).navigateToReqDetailPage(user.projectId, requirement.id.toString())

'Verify'
'- release is displayed correctly'
Page.nav(RequirementDetailPage).verifyReleaseVisible(updatedReleaseName)

'Active release using API'
Page.nav(JiraService).updateRelease(releaseId, ["released": true])

'Verify'
'- release is displayed correctly'
'The requirement detail page does not reflect real-time changes so it might take some time'
'to update the latest data before trying to refresh the page'
WebUI.delay(2)
Page.nav(RequirementDetailPage).refreshPage().verifyReleaseVisible(updatedReleaseName)

'Delete release using API'
Page.nav(JiraService).deleteRelease(releaseId)
isDeleted = true

'Click Plans tab'
Page.nav(PlansPage)
	.navigateToPlanPage(user.projectId)
	.switchProject(jiraProject)

'Verify'
'- Release is deleted'
Page.nav(PlansPage).verifyReleaseNotPresent(updatedReleaseName)

'Verify'
'- Release is not displayed'
Page.nav(RequirementDetailPage)
	.navigateToReqDetailPage(user.projectId, requirement.id.toString())
	.verifyReleaseNotPresent(updatedReleaseName)

'Verify'
'- release is deleted'
Page.nav(PlansPage).verifyReleaseNotPresent(updatedReleaseName)

@SetUp
def setUp() {
    'Pre-condition: Find a user to log in'
    Credential user = Page.nav(Credential).getCredentials().withRole('Owner').inProject('Platform General').getFirst()

    'Login to get the token'
    Page.nav(LoginService).loginWithEncryptedPwd(user.email, user.pwd, user.accountId).getAccessToken()

    Page.nav(UserService).getRequestHeader(user.projectId)

    'Read Test data and parse value'
    releaseName = 'Release AC-ST054745'
    updatedReleaseName = 'Release Updated AC-ST054745'
	desc = 'Description for Release AC-ST054745'

	def jiraRelease
	def jiraRequirement
	def listIssue = Page.nav(JiraService).searchIssueByJQL()
	
    'Get release name and requirement from Jira'
	listIssue.each { issue ->
		def jiraRequirement = issue.fields.fixVersions

		if (!jiraRequirement.toString().contains("[]")) {
			jiraRelease = jiraRequirement
			break
    }
	}
	
	if(jiraRelease.toString().contains("[]")) {
		'Get sprint name from Jira'
	    def jiraSprint = jiraRequirement.customfield_10020[0]
	
	    'Get sprintId by name from TO'
	    def sprintId = Page.nav(PlansService)
			.getSprints()
			.filterByName(jiraSprint.name)[0].id
	
	    'Get requirement by sprintId from TO'
	    requirement = Page.nav(PlansService)
			.getRequirementsOfSprint(sprintId.toString())
			.filterBySummary(jiraRequirement.summary)[0]
		requirementReleaseId = null
	}else {
		'Get releaseId by name from TO'
		def releaseId = Page.nav(PlansService)
			.getReleases()
			.filterByName(jiraRelease[0].name)[0].id
	
		'Get requirement by releaseId from TO'
		requirement = Page.nav(PlansService)
			.getRequirementsOfRelease(releaseId.toString())
			.filterBySummary(jiraRequirement.summary)[0]
		requirementReleaseId = jiraRelease[0].id.toString()
	}
}

@TearDown
def tearDown() {
    if (!(isDeleted)) {
        Page.nav(JiraService).deleteRelease(releaseId)
    }
    
	if (requirementReleaseId == null)
		return
	
    Page.nav(JiraService).moveIssueToRelease(requirement.sourceId, requirementReleaseId)
}