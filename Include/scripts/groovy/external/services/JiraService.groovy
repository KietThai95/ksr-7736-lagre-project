package external.services

import external.enums.IssueTypeStrings
import external.enums.SprintStatusTypes
import external.models.EpicIssueFields
import external.models.IssueFields
import external.models.JiraCredential
import external.models.ReleaseFields
import external.models.SprintFields
import katalon.fw.lib.BaseService

public class JiraService extends BaseService<JiraService>{
	private JiraCredential jiraCredential = new JiraCredential()
	private String sprintUrl = "rest/agile/1.0/sprint"
	private String issueUrl = "rest/api/2/issue"
	private String deleteIssueUrl = "rest/api/3/issue"
	private String searchUrl = "rest/api/2/search"
	private String releaseUrl = "rest/api/3/version"
	private String moveIssueToReleaseUrl = "rest/api/3/issue"

	private String getUrl(String path) {
		return jiraCredential.url + path
	}

	public JiraService setJiraCredential(JiraCredential jiraCredential) {
		this.jiraCredential = jiraCredential
		return this
	}

	public JiraService createIssue(int jiraProjectId, int issuetypeId, String summary, String epic) {
		IssueFields issueFields = (issuetypeId == IssueTypes.EPIC.getValue())
				? new EpicIssueFields(["id": jiraProjectId], ["id": issuetypeId], summary, epic)
				: new IssueFields(["id": jiraProjectId], ["id": issuetypeId], summary)
		Object body = ["fields": issueFields]
		initRequestObject()
				.setBasicTokenAuthorizationHeader(jiraCredential.basicToken)
				.create(body, getUrl(issueUrl), null, 201)

		return this
	}

	public JiraService getIssue(String keyId) {
		initRequestObject()
				.setBasicTokenAuthorizationHeader(jiraCredential.basicToken)
				.get(getUrl(issueUrl + "/$keyId"))

		return this
	}

	public JiraService deleteIssue(String keyId) {
		initRequestObject()
				.setBasicTokenAuthorizationHeader(jiraCredential.basicToken)
				.delete(getUrl(deleteIssueUrl + "/$keyId"))

		return this
	}

	public JiraService createSprint(String name, int boardId = jiraCredential.boardId) {
		initRequestObject()
				.setBasicTokenAuthorizationHeader(jiraCredential.basicToken)
				.create(new SprintFields(name, boardId), getUrl(sprintUrl), null, 201)

		return this
	}

	public JiraService updateSprint(int sprintId, Object body) {
		initRequestObject()
				.setBasicTokenAuthorizationHeader(jiraCredential.basicToken)
				.create(body, getUrl(sprintUrl + "/${sprintId}"))

		return this
	}

	public JiraService deleteSprint(int sprintId) {
		initRequestObject()
				.setBasicTokenAuthorizationHeader(jiraCredential.basicToken)
				.delete(getUrl(sprintUrl + "/${sprintId}"))

		return this
	}

	public JiraService moveIssueToSprint(List<Integer> issueId, int sprintId) {
		def body = ["issues": issueId]

		initRequestObject()
				.setBasicTokenAuthorizationHeader(jiraCredential.basicToken)
				.create(body, getUrl(sprintUrl + "/${sprintId}/issue"), null, 204)

		return this
	}

	public def searchIssueByJQL(List<String> issueType = [
				IssueTypeStrings.TASK.getValue(),
				IssueTypeStrings.STORY.getValue()
			],
			List<String> sprintStatus = [
				SprintStatusTypes.FUTURE.toString()
			], int maxResults = 15, int startAt = 0) {

		if(sprintStatus == null || sprintStatus.isEmpty()) {
			sprintStatus = [
				SprintStatusTypes.FUTURE.toString(),
				SprintStatusTypes.ACTIVE.toString(),
				SprintStatusTypes.CLOSED.toString()
			]
		}

		if(issueType == null || issueType.isEmpty()) {
			throw new IllegalArgumentException("Issue types cannot be null or empty")
		}

		String statusCmd = String.join(",", sprintStatus.collect{ it ->
			(it == "active" ? "open" : it) + "Sprints()"
		})
		String projectKey = jiraCredential.projectKey
		String type = String.join(",", issueType)

		def body = [
			"jql": "project = '$projectKey' and sprint in $statusCmd and type in ($type) ORDER BY created DESC",
			"maxResults": maxResults,
			"startAt": startAt
		]

		initRequestObject()
				.setBasicTokenAuthorizationHeader(jiraCredential.basicToken)
				.create(body, getUrl(searchUrl))

		return parseResponseBodyToJsonObject().issues
	}
	
	public def searchIssueByJQLNotSprintStatus(List<String> issueType = [
				IssueTypeStrings.TASK.getValue(),
				IssueTypeStrings.STORY.getValue()
			],
			List<String> sprintStatus = [
				SprintStatusTypes.FUTURE.toString()
			], int maxResults = 15, int startAt = 0) {

		if(sprintStatus == null || sprintStatus.isEmpty()) {
			sprintStatus = [
				SprintStatusTypes.FUTURE.toString(),
				SprintStatusTypes.ACTIVE.toString(),
				SprintStatusTypes.CLOSED.toString()
			]
		}

		if(issueType == null || issueType.isEmpty()) {
			throw new IllegalArgumentException("Issue types cannot be null or empty")
		}

		String projectKey = jiraCredential.projectKey
		String type = String.join(",", issueType)

		def body = [
			"jql": "project = '$projectKey' and type in ($type) ORDER BY created DESC",
			"maxResults": maxResults,
			"startAt": startAt
		]

		initRequestObject()
				.setBasicTokenAuthorizationHeader(jiraCredential.basicToken)
				.create(body, getUrl(searchUrl))

		return parseResponseBodyToJsonObject().issues
	}
	
	

	public JiraService createRelease(String name, String description, String projectKey = jiraCredential.projectKey) {
		initRequestObject()
				.setBasicTokenAuthorizationHeader(jiraCredential.basicToken)
				.create(new ReleaseFields(name, projectKey, description), getUrl(releaseUrl), null, 201)

		return this
	}

	public JiraService updateRelease(String releaseId, Object body) {
		initRequestObject()
				.setBasicTokenAuthorizationHeader(jiraCredential.basicToken)
				.update(body, getUrl(releaseUrl + "/${releaseId}"))

		return this
	}

	public JiraService deleteRelease(String releaseId) {
		initRequestObject()
				.setBasicTokenAuthorizationHeader(jiraCredential.basicToken)
				.delete(getUrl(releaseUrl + "/${releaseId}"))

		return this
	}

	public JiraService moveIssueToRelease(String issueId, String releaseId) {
		def body = [
			"update": [
				"fixVersions": [
					[
						"set": [["id": "$releaseId"]]]
				]
			]
		]

		initRequestObject()
				.setBasicTokenAuthorizationHeader(jiraCredential.basicToken)
				.update(body, getUrl(moveIssueToReleaseUrl + "/${issueId}"), null, 204)

		return this
	}
}
