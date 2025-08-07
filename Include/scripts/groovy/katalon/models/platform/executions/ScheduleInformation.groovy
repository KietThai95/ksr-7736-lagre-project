package katalon.models.platform.executions

import java.time.ZoneOffset
import java.time.ZonedDateTime

import com.kms.katalon.core.util.KeywordUtil

import katalon.enums.platform.executions.ExecutionRunType

public class ScheduleInformation {
	String configType = "MULTIPLE_TEST_SUITE"
	List<Configurations> configurations
	Scheduler scheduler
	Long repositoryId
	Long releaseId
	Long profileId
	String name
	String katalonCommand
	String genericCommand
	String testRunType
	List<String> testSuiteRunConfigurations
	Object visualTestingConfiguration

	public ScheduleInformation(String name, long repositoryId, Long testSuiteId, long profileId, String testRunType = ExecutionRunType.DESKTOP_BROWSER.toString(), List<Configurations> configurations = [new Configurations()], long releaseId = 0) {
		def lstOfExecutionRunType = ExecutionRunType.values().toArrayString()
		if(!(lstOfExecutionRunType.contains(testRunType))) {
			KeywordUtil.markFailedAndStop("$testRunType is not in ${lstOfExecutionRunType.toString()}")
		}

		this.configurations = configurations
		this.scheduler = new Scheduler(ZonedDateTime.now().plusHours(5).withZoneSameInstant(ZoneOffset.UTC).toString())
		this.name = name
		this.repositoryId = repositoryId
		if(releaseId > 0) {
			this.releaseId = releaseId
		}
		this.profileId = profileId
		this.testSuiteRunConfigurations = [
			[
				"testSuiteId": testSuiteId
			]
		]
		this.visualTestingConfiguration = [
			"enabled": false
		]
		this.katalonCommand = ""
		this.genericCommand = ""
		this.testRunType = testRunType
	}
}
