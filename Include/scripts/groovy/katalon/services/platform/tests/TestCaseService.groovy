package katalon.services.platform.tests
import internal.GlobalVariable
import katalon.fw.lib.BaseService

public class TestCaseService extends BaseService<TestCaseService>{
	String createTestCaseUrl = GlobalVariable.testOpsApiUrl + "/api/v1/test-cases/create"
	String testCaseManagementUrl = GlobalVariable.katalonApiUrl + "/v2/tm/repositories/test-entities?publishStrategy=NORMAL"
	String getLinkedTestCaseUrl = GlobalVariable.katalonApiUrl + "/v2/tm/test-cases/%s/linked-test-cases"
	String testCaseDetailUrl = GlobalVariable.katalonApiUrl + "/v2/tm/test-cases/%s"
	String linkRequirementUrl = GlobalVariable.katalonApiUrl + "/v2/tm/test-cases/%s/link-requirements?requirementIds=%s"
	String unlinkRequirementUrl = GlobalVariable.katalonApiUrl + "/v2/tm/test-cases/%s/unlink-requirements?requirementIds=%s"

	public TestCaseService create(Object body) {
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.create(body, createTestCaseUrl)
		return this
	}

	private Object setTestCaseManagementBody(Long testProjectId, String actionType, Object data) {
		def body = [
			[
				"testProjectId": testProjectId,
				"testEntities": [
					[
						"action": actionType,
						"resource": "TEST_CASE",
						"data": data
					]
				]
			]
		]

		return body
	}

	public TestCaseService duplicateTestCase(Long testProjectId, Object testCaseBody) {
		def body = setTestCaseManagementBody(testProjectId, "DUPLICATE", testCaseBody)
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.update(body, testCaseManagementUrl)
		return this
	}

	public TestCaseService moveTestCase(Long testProjectId, Object testCaseBody) {
		def body = setTestCaseManagementBody(testProjectId, "MOVE", testCaseBody)
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.update(body, testCaseManagementUrl)
		return this
	}

	public TestCaseService renameTestCase(Long testProjectId, Object testCaseBody) {
		def body = setTestCaseManagementBody(testProjectId, "RENAME", testCaseBody)
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.create(body, testCaseManagementUrl)
		return this
	}

	public TestCaseService deleteTestCase(Long testProjectId, Object testCaseId) {
		def body = setTestCaseManagementBody(testProjectId, "DELETE", ["id": testCaseId])
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.create(body, testCaseManagementUrl)
		return this
	}

	public TestCaseService createTestCase(Long testProjectId, Object testCaseBody, Object linkedTestCaseId = null) {
		if(linkedTestCaseId != null)
			testCaseBody.putAt("linkedTestCaseId", linkedTestCaseId)

		def body = setTestCaseManagementBody(testProjectId, "CREATE", testCaseBody)
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.create(body, testCaseManagementUrl)
		return this
	}

	public TestCaseService getLinkedTestCase(Object testCaseId) {
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.get(String.format(getLinkedTestCaseUrl, testCaseId))
		return this
	}

	public TestCaseService getTestCaseDetail(testCaseId) {
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.get(String.format(testCaseDetailUrl, testCaseId))
		return this
	}

	public TestCaseService updateDescription(Long testProjectId, Object testCaseBody) {
		def body = setTestCaseManagementBody(testProjectId, "UPDATE_DESCRIPTION", testCaseBody)
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.create(body, testCaseManagementUrl)
		return this
	}

	public TestCaseService updatePrecondition(Long testProjectId, Object testCaseBody) {
		def body = setTestCaseManagementBody(testProjectId, "UPDATE_PRECONDITION", testCaseBody)
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.create(body, testCaseManagementUrl)
		return this
	}

	public TestCaseService updateStatus(Long testProjectId, Object testCaseBody) {
		def body = setTestCaseManagementBody(testProjectId, "UPDATE_STATUS", testCaseBody)
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.create(body, testCaseManagementUrl)
		return this
	}

	public TestCaseService linkRequirement(Long testCaseId, Long requirementId) {
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.create(null, String.format(linkRequirementUrl, testCaseId, requirementId), null, 204)
		return this
	}

	public TestCaseService unlinkRequirement(Long testCaseId, Long requirementId) {
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.create(null, String.format(unlinkRequirementUrl, testCaseId, requirementId), null, 204)
		return this
	}
}