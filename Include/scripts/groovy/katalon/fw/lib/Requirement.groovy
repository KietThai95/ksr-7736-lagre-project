package katalon.fw.lib

import static com.kms.katalon.core.testdata.TestDataFactory.findTestData

import com.kms.katalon.core.testdata.TestData

import internal.GlobalVariable

public class Requirement {
    String reqId
    String reqName
    private List<Requirement> filteredRequirements = []

    public Requirement() {}
    
    public Requirement getRequirements() {
        TestData testData = GlobalVariable.manualTestDataFile
        int rowNumbers = testData.getRowNumbers()
        List<Requirement> requirements = []
    
        if (rowNumbers <= 0) {
            return this
        }
    
        (1..rowNumbers).each { rowNumber ->
            Requirement requirement = new Requirement().with {
                reqId = testData.getValue('reqId', rowNumber)
                reqName = testData.getValue('reqName', rowNumber)
                it
            }
            requirements.add(requirement)
        }
    
        filteredRequirements = requirements
    
        return this
    }

        
    public Requirement withReqName(String reqName) {
        if (reqName == null || reqName.trim().isEmpty()) {
            throw new IllegalArgumentException("Requirement name must not be null or empty")
        }
    
        filteredRequirements = filteredRequirements.findAll { requirement ->
            requirement.reqName == reqName
        }
    
        return this
    }
    
    public Requirement withReqId(String reqId) {
        if (reqId == null || reqId.trim().isEmpty()) {
            throw new IllegalArgumentException("Requirement ID must not be null or empty")
        }

        filteredRequirements = filteredRequirements.findAll { requirement ->
            requirement.reqId == reqId
        }

        return this
    }

    public Requirement getFirst() {
        return filteredRequirements.first()
    }
}