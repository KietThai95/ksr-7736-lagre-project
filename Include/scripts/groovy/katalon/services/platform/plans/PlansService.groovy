package katalon.services.platform.plans

import java.util.stream.Collectors

import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObjectProperty

import internal.GlobalVariable
import katalon.fw.lib.BaseService

public class PlansService extends BaseService<PlansService>{
	String requirementUrl = GlobalVariable.katalonApiUrl + "/v2/tm/requirements"
	String sprintUrl = GlobalVariable.katalonApiUrl + "/v2/tm/sprints"
	String releaseUrl = GlobalVariable.katalonApiUrl + "/v2/tm/releases"
	String defectUrl = GlobalVariable.katalonApiUrl + "/v2/tm/defects"

	public PlansService getRequirements() {
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.get(requirementUrl)
		return this
	}

	public PlansService getRequirementsOfSprint(String sprintId) {
		List<TestObjectProperty> params = new ArrayList<>()
		params.add(new TestObjectProperty('sprintId', ConditionType.EQUALS, sprintId))
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.get(requirementUrl, null, params)
		return this
	}

	public PlansService getRequirementsOfRelease(String releaseId) {
		List<TestObjectProperty> params = new ArrayList<>()
		params.add(new TestObjectProperty('releaseId', ConditionType.EQUALS, releaseId))
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.get(requirementUrl, null, params)
		return this
	}

	public def filterBySummary(String summary) {
		return (parseResponseBodyToJsonObject() as List<Object>)
				.stream()
				.filter({ def it ->
					it.summary.contains(summary)
				}).collect(Collectors.toList())
	}

	public PlansService getSprints() {
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.get(sprintUrl)
		return this
	}

	public PlansService getReleases() {
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.get(releaseUrl)
		return this
	}

	public PlansService getDefectsOfJira() {
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.get(defectUrl)
		return this
	}

	public def filterByName(String name) {
		return ((parseResponseBodyToJsonObject()) as List<Object>)
				.stream()
				.filter({ def it ->
					it.name.contains(name)
				}).collect(Collectors.toList())
	}
}
