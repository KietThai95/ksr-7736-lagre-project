package katalon.fw.lib

import static com.kms.katalon.core.testdata.TestDataFactory.findTestData

import java.util.stream.Collectors

import com.kms.katalon.core.testdata.TestData

public class TestDataReader {
	private List<Map<String,Object>> filteredTestDataReader = []

	public TestDataReader() {
	}

	public TestDataReader getTestDataReader(String filePath) {
		TestData testData = findTestData(filePath)
		int rowNumbers = testData.getRowNumbers()
		List<Map<String, Object>> testDataReaders = []
		if (rowNumbers > 0) {
			(1..rowNumbers).each({ rowNumber ->
				testDataReaders.add(new HashMap<String, Object>(){ {
								List<String> columnNames = testData.getColumnNames()
								for (name in columnNames) {
									String value = testData.getValue(name, rowNumber)
									boolean isBoolean = value.toLowerCase().compareTo("true") == 0 | value.toLowerCase().compareTo("false") == 0
									put(name, isBoolean ? value.toBoolean() : value)
								}
							}
						})
			})
		}

		filteredTestDataReader = testDataReaders

		return this
	}

	public TestDataReader withConditionEqual(Map<String, Object> condition) {
		condition.each({ key, value -> filteredTestDataReader = filteredTestDataReader.findAll({it.get(key).equals(value)})})
		return this
	}

	public TestDataReader withConditionNotEqual(Map<String, Object> condition) {
		condition.each({ key, value -> filteredTestDataReader = filteredTestDataReader.findAll({!it.get(key).equals(value)})})
		return this
	}

	public List<Object> getPropertyValue(String key, boolean removeBlank = false) {
		List<Object> values = filteredTestDataReader
				.stream()
				.map({it -> it.getAt(key)})
				.filter({it -> removeBlank? !it.equals("") : true})
				.collect(Collectors.toList())

		return values
	}
	
	public List<Map<String,Object>> getAll() {
		return filteredTestDataReader
	}
}