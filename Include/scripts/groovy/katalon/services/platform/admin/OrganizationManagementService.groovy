package katalon.services.platform.admin

import internal.GlobalVariable
import katalon.fw.lib.BaseService

public class OrganizationManagementService extends BaseService<OrganizationManagementService> {
	private String projectUrl = "$GlobalVariable.apiUrl/v1/projects/"

	public String getProjectId() {
		return parseResponseBodyToJsonObject().data.id
	}

	public OrganizationManagementService createProject(String accountId, Object body) {
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeader("x-account-id", accountId)
				.create(body, "${GlobalVariable.apiUrl}/v2/projects")
		return this
	}

	public OrganizationManagementService deleteProject(String projectId) {
		initRequestObject().setBearerAuthorizationHeader()
				.delete(projectUrl+projectId)
		return this
	}
}
