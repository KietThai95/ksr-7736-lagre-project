package katalon.services.platform.tests
import internal.GlobalVariable
import katalon.fw.lib.BaseService

public class TestFolderService extends BaseService<TestFolderService>{
	static String testFolderManagementUrl = GlobalVariable.katalonApiUrl + "/v2/tm/repositories/test-entities?publishStrategy=NORMAL"

	public TestFolderService create(Object body) {
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.create(body, testFolderManagementUrl)
		return this
	}

	private Object setTestFolderManagementBody(Long testProjectId, String actionType, Object data) {
		def body = [
			[
				"testProjectId": testProjectId,
				"testEntities": [
					[
						"action": actionType,
						"resource": "TEST_FOLDER",
						"data": data
					]
				]
			]
		]

		return body
	}

	public TestFolderService createTestFolder(Long testProjectId, Object testFolderObject) {
		def body = setTestFolderManagementBody(testProjectId, "CREATE", testFolderObject)
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.create(body, testFolderManagementUrl)
		return this
	}

	public TestFolderService deleteTestFolder(Long testProjectId, Object testFolderId) {
		def body = setTestFolderManagementBody(testProjectId, "DELETE", ["id": testFolderId])
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.create(body, testFolderManagementUrl)
		return this
	}

	public TestFolderService renameTestFolder(Long testProjectId, Object testFolderBody) {
		def body = setTestFolderManagementBody(testProjectId, "RENAME", testFolderBody)
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.create(body, testFolderManagementUrl)
		return this
	}

	public TestFolderService moveTestFolder(Long testProjectId, Object testFolderBody) {
		def body = setTestFolderManagementBody(testProjectId, "MOVE", testFolderBody)
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.create(body, testFolderManagementUrl)
		return this
	}
}