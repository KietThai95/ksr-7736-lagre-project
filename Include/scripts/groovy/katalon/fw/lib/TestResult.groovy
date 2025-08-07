package katalon.fw.lib

import com.kms.katalon.core.testdata.TestData

import internal.GlobalVariable

public class TestResult {
	String status
	String testResultName
	String testRunId
	String testResultId
	String errorMessage
	String attachments
	String failedAssertions
	String error
	String logs
	String skipped
	private List<TestResult> filteredTestResults = []

	public TestResult() {}

	public TestResult getTestResults() {
		TestData testData = GlobalVariable.testResultDataFile
		int rowNumbers = testData.getRowNumbers()
		List<TestResult> testResult = []

		if (rowNumbers <= 0) {
			return this
		}

		(1..rowNumbers).each({ rowNumber ->
			testResult.add(new TestResult().with {
				status = testData.getValue('Status', rowNumber)
				testResultName = testData.getValue('testResultName', rowNumber)
				testRunId = testData.getValue('testRunId', rowNumber)
				testResultId = testData.getValue('testResultId', rowNumber)
				errorMessage = testData.getValue('errorMessage', rowNumber)
				attachments = testData.getValue('attachments', rowNumber)
				failedAssertions = testData.getValue('failedAssertions', rowNumber)
				error = testData.getValue('error', rowNumber)
				logs = testData.getValue('logs', rowNumber)
				skipped = testData.getValue('Skipped', rowNumber)
				it
			})
		})

		filteredTestResults = testResult

		return this
	}

	public TestResult withName(String name) {
		filteredTestResults = filteredTestResults.findAll {
			it.testResultName == name
		}
		return this
	}

	public TestResult withStatus(String status) {
		filteredTestResults = filteredTestResults.findAll {
			it.status == status
		}
		return this
	}

	public TestResult withTestResultId(String testResultId) {
		filteredTestResults = filteredTestResults.findAll {
			it.testRunId == testRunId
		}
		return this
	}

	public TestResult getFirst() {
		TestResult testResult = filteredTestResults.first()
		return testResult
	}
}
