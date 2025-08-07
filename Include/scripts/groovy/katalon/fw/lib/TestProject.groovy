package katalon.fw.lib

import com.kms.katalon.core.testdata.TestData

import internal.GlobalVariable

public class TestProject {
	String id
	String name
	String projectId
	String projectName
	String profileId
	String profileName
	String testSuiteId
	String testSuiteName
	String tscConfigId
	String tscId
	String tscName
	String tscProfile
	String tscBrowserType
	String tscRunEnabled
	private List<TestProject> filteredTestProjects = []
	private List<TestProject> filteredProfiles = []
	private List<TestProject> filteredTestSuites = []
	private List<TestProject> filteredTSCs = []

	public TestProject() {}

	public TestProject getTestProjects() {
		TestData testData = GlobalVariable.testProjectDataFile
		int rowNumbers = testData.getRowNumbers()
		List<TestProject> testProjects = []

		if (rowNumbers <= 0) {
			return this
		}

		(1..rowNumbers).each({ rowNumber ->
			testProjects.add(new TestProject().with {
				id = testData.getValue('testProjectId', rowNumber)
				name = testData.getValue('testProjectName', rowNumber)
				projectId = testData.getValue('projectId', rowNumber)
				projectName = testData.getValue('projectName', rowNumber)
				profileId = testData.getValue('profileId', rowNumber)
				profileName = testData.getValue('profileName', rowNumber)
				testSuiteId = testData.getValue('testSuiteId', rowNumber)
				testSuiteName = testData.getValue('testSuiteName', rowNumber)
				tscConfigId = testData.getValue('tscConfigId', rowNumber)
				tscId = testData.getValue('tscId', rowNumber)
				tscName = testData.getValue('tscName', rowNumber)
				tscProfile = testData.getValue('tscProfile', rowNumber)
				tscBrowserType = testData.getValue('tscBrowserType', rowNumber)
				tscRunEnabled = testData.getValue('tscRunEnabled', rowNumber)
				it
			})
		})

		filteredTestProjects = testProjects

		return this
	}

	public TestProject inProject(def id) {
		filteredTestProjects = filteredTestProjects.findAll {
			it.projectId == String.valueOf(id)
		}
		return this
	}

	public TestProject inProjectName(String name) {
		filteredTestProjects = filteredTestProjects.findAll {
			it.projectName == name
		}
		return this
	}

	public TestProject withName(String name) {
		filteredTestProjects = filteredTestProjects.findAll {
			it.name == name
		}
		return this
	}

	public TestProject getFirst() {
		TestProject project = filteredTestProjects.first()
		project.filteredTestProjects = filteredTestProjects
		return project
	}

	public TestProject  findProfile() {
		filteredProfiles = filteredTestProjects
		return this
	}

	public TestProject  withProfileName(String value) {
		filteredProfiles = filteredProfiles.findAll {
			it.profileName == value
		}
		return this
	}

	public TestProject getFirstProfile() {
		return filteredProfiles.first()
	}

	public TestProject findTestSuite() {
		filteredTestSuites = filteredTestProjects
		return this
	}

	public TestProject withTestSuiteName(String value) {
		filteredTestSuites = filteredTestSuites.findAll {
			it.testSuiteName == value
		}
		return this
	}

	public TestProject getFirstTestSuite() {
		return filteredTestSuites.first()
	}

	public TestProject findTSC() {
		filteredTSCs = filteredTestProjects
		return this
	}

	public TestProject withTSCName(String value) {
		filteredTSCs = filteredTSCs.findAll {
			it.tscName == value
		}
		return this
	}

	public TestProject withTSCRunEnabled(def value) {
		filteredTSCs = filteredTSCs.findAll {
			Boolean.parseBoolean(it.tscRunEnabled) == Boolean.parseBoolean(String.valueOf(value))
		}
		return this
	}

	public List<TestProject> getTSC() {
		return filteredTSCs
	}
}
