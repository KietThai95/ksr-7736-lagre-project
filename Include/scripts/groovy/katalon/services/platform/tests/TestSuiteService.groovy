package katalon.services.platform.tests

import internal.GlobalVariable
import katalon.fw.lib.BaseService

public class TestSuiteService extends BaseService<TestSuiteService>{
	String testSuiteManagementUrl = GlobalVariable.katalonApiUrl + "/v2/tm/repositories/test-entities?publishStrategy=NORMAL"

	private Object setTestSuiteManagementBody(Long testProjectId, String actionType, Object data) {
		def body = [
			[
				"testProjectId": testProjectId,
				"testEntities": [
					[
						"action": actionType,
						"resource": "TEST_SUITE",
						"data": data
					]
				]
			]
		]

		return body
	}

	public TestSuiteService createTestSuite(Long testProjectId, Object testSuiteBody) {
		def body = setTestSuiteManagementBody(testProjectId, "CREATE", testSuiteBody)
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.create(body, testSuiteManagementUrl)
		return this
	}

	public TestSuiteService deleteTestSuite(Long testProjectId, Object testSuiteId) {
		def body = setTestSuiteManagementBody(testProjectId, "DELETE", ["id": testSuiteId])
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.create(body, testSuiteManagementUrl)
		return this
	}

	public TestSuiteService duplicateTestSuite(Long testProjectId, Object testSuiteBody) {
		def body = setTestSuiteManagementBody(testProjectId, "DUPLICATE", testSuiteBody)
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.create(body, testSuiteManagementUrl)
		return this
	}

	public TestSuiteService renameTestSuite(Long testProjectId, Object testSuiteBody) {
		def body = setTestSuiteManagementBody(testProjectId, "RENAME", testSuiteBody)
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.create(body, testSuiteManagementUrl)
		return this
	}
}
