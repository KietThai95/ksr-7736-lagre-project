package katalon.fw.lib

import com.kms.katalon.core.testdata.TestData

import internal.GlobalVariable

public class TestCase {
	String tscId
	String tscName
	private List<TestCase> filteredTestCases = []

	public TestCase() {}
	
	public TestCase getTestCases() {
		TestData testData = GlobalVariable.manualTestDataFile
		int rowNumbers = testData.getRowNumbers()
		List<TestCase> testCases = []
	
		if (rowNumbers <= 0) {
			return this
		}
	
		(1..rowNumbers).each { rowNumber ->
			TestCase testCase = new TestCase().with {
				tscId = testData.getValue('tscId', rowNumber)
				tscName = testData.getValue('tscName', rowNumber)
				it
			}
			testCases.add(testCase)
		}
	
		filteredTestCases = testCases
	
		return this
	}

		
	public TestCase withTSCName(String tscName) {
		if (tscName == null || tscName.trim().isEmpty()) {
			throw new IllegalArgumentException("TSC name must not be null or empty")
		}
	
		filteredTestCases = filteredTestCases.findAll { testCase ->
			testCase.tscName == tscName
		}
	
		return this
	}
	
	public TestCase withTSCId(String tscId) {
		if (tscId == null || tscId.trim().isEmpty()) {
			throw new IllegalArgumentException("TSC ID must not be null or empty")
		}

		filteredTestCases = filteredTestCases.findAll { testCase ->
			testCase.tscId == tscId
		}

		return this
	}

	public TestCase getFirst() {
	    return filteredTestCases.first()
	}
}
