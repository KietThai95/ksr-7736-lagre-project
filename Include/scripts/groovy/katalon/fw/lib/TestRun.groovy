package katalon.fw.lib

import com.kms.katalon.core.testdata.TestData

import internal.GlobalVariable

public class TestRun {
	String status
	String type
	String testRunName
	String testRunId
	String testResultId
	String total
	String passed
	String failed
	String error
	String incomplete
	String skipped
	String profile
	String repository
	String testEnvironments
	String assertions
	String projectName
	private List<TestRun> filteredTestRuns = []

	public TestRun() {}

	public TestRun getTestRuns() {
		TestData testData = GlobalVariable.testRunDataFile
		int rowNumbers = testData.getRowNumbers()
		List<TestRun> testRuns = []

		if (rowNumbers <= 0) {
			return this
		}

		(1..rowNumbers).each({ rowNumber ->
			testRuns.add(new TestRun().with {
				status = testData.getValue('Status', rowNumber)
				type = testData.getValue('Type', rowNumber)
				testRunName = testData.getValue('testRunName', rowNumber)
				testRunId = testData.getValue('testRunId', rowNumber)
				testResultId = testData.getValue('testResultId', rowNumber)
				total = testData.getValue('Total', rowNumber)
				passed = testData.getValue('Passed', rowNumber)
				failed = testData.getValue('Failed', rowNumber)
				error = testData.getValue('Error', rowNumber)
				incomplete = testData.getValue('Incomplete', rowNumber)
				skipped = testData.getValue('Skipped', rowNumber)
				profile = testData.getValue('profile', rowNumber)
				repository = testData.getValue('repository', rowNumber)
				testEnvironments = testData.getValue('testEnvironments', rowNumber)
				assertions = testData.getValue('assertions', rowNumber)
				projectName = testData.getValue('projectName', rowNumber)
				it
			})
		})

		filteredTestRuns = testRuns

		return this
	}

	public TestRun withName(String name) {
		filteredTestRuns = filteredTestRuns.findAll {
			it.testRunName == name
		}
		return this
	}

	public TestRun withStatus(String status) {
		filteredTestRuns = filteredTestRuns.findAll {
			it.status == status
		}
		return this
	}

	public TestRun withTestRunId(String testRunId) {
		filteredTestRuns = filteredTestRuns.findAll {
			it.testRunId == testRunId
		}
		return this
	}

	public TestRun getFirst() {
		TestRun testrun = filteredTestRuns.first()
		return testrun
	}
}
