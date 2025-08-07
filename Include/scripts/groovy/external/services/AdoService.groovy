package external.services

import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW

import external.enums.WorkItemTypes
import external.models.AdoCredential
import katalon.fw.lib.BaseService

public class AdoService extends BaseService<AdoService>{
	private AdoCredential adoCredential = new AdoCredential()

	public AdoService setAdoCredential(AdoCredential adoCredential) {
		this.adoCredential = adoCredential
		return this
	}

	public String addApiVersionUrl(String url) {
		return url + "?api-version=${adoCredential.apiVersion}"
	}

	public def searchWorkItemsByQuery(List<String> workItemTypes = [WorkItemTypes.BUG.getValue()], int maxResult = 10) {
		if(workItemTypes == null || workItemTypes.isEmpty()) {
			throw new IllegalArgumentException("Work item types cannot be null or empty")
		}

		if(maxResult <= 0) {
			throw new IllegalArgumentException("maxResult must be greater than 0")
		}

		String type = workItemTypes.join(",")
		String projectName = URLDecoder.decode(adoCredential.project)
		String query = "Select [System.Id] From WorkItems where [System.WorkItemType] in ('$type') and [System.TeamProject]='$projectName'"
		return initRequestObject()
				.setBasicAuthorizationHeader(adoCredential.email, adoCredential.apiKey)
				.create(["query": query],
				addApiVersionUrl("$adoCredential.url/$adoCredential.project/$adoCredential.teamName/_apis/wit/wiql") + "&\$top=$maxResult")
				.parseResponseBodyToJsonObject().workItems
	}

	public AdoService deleteWorkItem(String id) {
		initRequestObject()
				.setBasicAuthorizationHeader(adoCredential.email, adoCredential.apiKey)
				.delete(addApiVersionUrl("$adoCredential.url/$adoCredential.project/_apis/wit/workitems/$id"), null, 200)

		return this
	}

	public AdoService getWorkItem(String id) {
		initRequestObject()
				.setBasicAuthorizationHeader(adoCredential.email, adoCredential.apiKey)
				.get(addApiVersionUrl("$adoCredential.url/$adoCredential.project/_apis/wit/workitems/$id"))

		return this
	}

	public AdoService getSprintList() {
		initRequestObject()
				.setBasicAuthorizationHeader(adoCredential.email, adoCredential.apiKey)
				.get(addApiVersionUrl("$adoCredential.url/$adoCredential.project/$adoCredential.teamName/_apis/work/teamsettings/iterations"))

		return this
	}

	public AdoService createSprint(String name, startDate, endDate) {
		Object body = [
			"name": "sprintName ${startDate}",
			"attributes": [
				"startDate" : "${startDate}T00:00:00Z",
				"finishDate": "${endDate}T00:00:00Z"
			]
		]
		initRequestObject()
				.setBasicAuthorizationHeader(adoCredential.email, adoCredential.apiKey)
				.create(body, addApiVersionUrl("$adoCredential.url/$adoCredential.project/$adoCredential.teamName/_apis/wit/classificationnodes/iterations"))
		return this
	}
}
