package katalon.services.common

import internal.GlobalVariable
import katalon.fw.lib.BaseService
import katalon.models.platform.common.BodySearch
import katalon.models.platform.common.ConditionSearch
import katalon.models.platform.common.Pagination

public class SearchService extends BaseService<SearchService> {
	static String searchUrl = GlobalVariable.publicDomainUrl + "/api/v1/search"

	public SearchService search (Object body) {
		initRequestObject()
				.setBearerAuthorizationHeader()
				.create(body, searchUrl)
		return this
	}

	public SearchService searchTestCaseByName(String name, long projectId) {
		search(new BodySearch('TestCase',
				[
					new ConditionSearch('name', 'contains', name),
					new ConditionSearch('Project.id', '=', projectId)
				],
				new Pagination(0, 15, ["id,desc"])))
		return this
	}

	public SearchService searchTestCaseByName(String name, long testProjectId, long projectId) {
		search(new BodySearch('TestCase',
				[
					new ConditionSearch('name', 'contains', name),
					new ConditionSearch('TestProject.id', '=', testProjectId),
					new ConditionSearch('Project.id', '=', projectId)
				],
				new Pagination(0, 15, ["id,desc"])))
		return this
	}

	public SearchService searchTestCaseByType(String type, long testProjectId, long projectId) {
		search(new BodySearch('TestCase',
				[
					new ConditionSearch('testType', '=', type),
					new ConditionSearch('TestProject.id', '=', testProjectId),
					new ConditionSearch('Project.id', '=', projectId)
				],
				new Pagination(0, 15, ["id,desc"])))
		return this
	}

	public SearchService searchTestProjectByName(String name, long projectId) {
		search(new BodySearch('TestProject',
				[
					new ConditionSearch('name', 'contains', name),
					new ConditionSearch('Project.id', '=', projectId)
				],
				new Pagination(0, 15, ["id,desc"])))
		return this
	}

	public SearchService searchTestSuiteByName(String name, long testProjectId, long projectId) {
		search(new BodySearch('TestSuite',
				[
					new ConditionSearch('name', 'contains', name),
					new ConditionSearch('TestProject.id', '=', testProjectId),
					new ConditionSearch('Project.id', '=', projectId)
				],
				new Pagination(0, 15, [
					"ExecutionStatistics.startTime, desc NULLS LAST"
				])))
		return this
	}

	public SearchService searchTestFolderByName(String name, long testProjectId, long projectId) {
		search(new BodySearch('TestFolder',
				[
					new ConditionSearch('name', 'contains', name),
					new ConditionSearch('TestProject.id', '=', testProjectId),
					new ConditionSearch('Project.id', '=', projectId)
				],
				new Pagination(0, 15, ["id,desc"])))
		return this
	}

	public SearchService searchTestFolderInsideFolder(long folderId, long testProjectId, long projectId) {
		search(new BodySearch('TestFolder',
				[
					new ConditionSearch('TestFolder.id', '=', folderId),
					new ConditionSearch('TestProject.id', '=', testProjectId),
					new ConditionSearch('Project.id', '=', projectId)
				],
				new Pagination(0, 15, ["id,desc"])))
		return this
	}

	public SearchService searchExecution(long projectId) {
		search(new BodySearch('Execution',
				[
					new ConditionSearch('Project.id', '=', projectId)
				],
				new Pagination(0, 15, ["id,desc"])))
		return this
	}

	public SearchService searchExecutionTestResult(long projectId) {
		search(new BodySearch('ExecutionTestResult',
				[
					new ConditionSearch('Project.id', '=', projectId)
				],
				new Pagination(0, 15, ["id,desc"])))
		return this
	}

	public SearchService searchExecutionTestResultById(long testResultId, long projectId) {
		search(new BodySearch('ExecutionTestResult',
				[
					new ConditionSearch('id', '=', testResultId),
					new ConditionSearch('Project.id', '=', projectId)
				],
				new Pagination(0, 15, ["id,desc"])))
		return this
	}

	public SearchService searchProjectById(long id) {
		search(new BodySearch('Project',
				[
					new ConditionSearch('id', '=', id)
				],
				new Pagination(0, 15, ["id,desc"])))
		return this
	}

	public SearchService searchExecutionProfileByTestProjectId(long testProjectId, long projectId) {
		search(new BodySearch('ExecutionProfile',
				[
					new ConditionSearch('Project.id', '=', projectId),
					new ConditionSearch('TestProject.id', '=', testProjectId)
				],
				new Pagination(0, 15, ["id,desc"])))
		return this
	}
}
