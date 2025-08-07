package katalon.services.platform.executions

import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObjectProperty

import internal.GlobalVariable
import katalon.enums.platform.executions.TestRunStatus
import katalon.enums.platform.executions.TestRunType
import katalon.fw.lib.BaseService
import katalon.models.platform.executions.ScheduleInformation

public class SchedulesService extends BaseService<SchedulesService>{
	private String testRunUrl = GlobalVariable.katalonApiUrl + "/v2/schedules/test-runs"
	private String scheduleUrl = GlobalVariable.katalonApiUrl + "/v2/schedules"
	private String defaultExecutor = ""

	public SchedulesService getTestRuns(String startTime, String endTime, String testType = TestRunType.ALL.getValue(), String status = TestRunStatus.ALL.getValue(), String executor = defaultExecutor) {
		List<TestObjectProperty> params = new ArrayList<TestObjectProperty>()
		params.add(new TestObjectProperty("startTime", ConditionType.EQUALS, startTime))
		params.add(new TestObjectProperty("endTime", ConditionType.EQUALS, endTime))
		if(status.compareTo(TestRunStatus.ALL.getValue()) != 0)
			params.add(new TestObjectProperty("status", ConditionType.EQUALS, status))
		if(testType.compareTo(TestRunType.ALL.getValue()) != 0)
			params.add(new TestObjectProperty("testType", ConditionType.EQUALS, testType))
		if(executor.compareTo(defaultExecutor) != 0)
			params.add(new TestObjectProperty("executor", ConditionType.EQUALS, executor))
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.get(testRunUrl, null, params)
	}

	public SchedulesService createVisualSchedule(String name, Long testProjectId, long testSuiteId, long profileId, String startTime = "") {
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.create(new ScheduleInformation(name, testProjectId, testSuiteId, profileId), testRunUrl)
	}
}