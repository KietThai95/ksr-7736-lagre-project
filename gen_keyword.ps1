param(
    [int]$ClassCount = 10000,
    [string]$ProjectPath = (Get-Location).Path
)

Write-Host "Generating $ClassCount Java/Groovy classes for Katalon project..." -ForegroundColor Green

# Define base packages and their purposes - organized under Keywords folder
$packages = @{
    "Keywords\katalon\automation\core" = "Core automation keywords"
    "Keywords\katalon\automation\web" = "Web automation utilities" 
    "Keywords\katalon\automation\mobile" = "Mobile automation helpers"
    "Keywords\katalon\automation\api" = "API testing utilities"
    "Keywords\katalon\business\financial" = "Financial business logic"
    "Keywords\katalon\business\healthcare" = "Healthcare domain logic"
    "Keywords\katalon\business\ecommerce" = "E-commerce workflows"
    "Keywords\katalon\business\manufacturing" = "Manufacturing processes"
    "Keywords\katalon\database\repositories" = "Database repositories"
    "Keywords\katalon\database\entities" = "Database entity models"
    "Keywords\katalon\database\migrations" = "Database migration scripts"
    "Keywords\katalon\utilities\validation" = "Validation utilities"
    "Keywords\katalon\utilities\reporting" = "Reporting utilities"
    "Keywords\katalon\utilities\configuration" = "Configuration management"
    "Keywords\katalon\utilities\security" = "Security utilities"
    "Keywords\katalon\utilities\performance" = "Performance testing utilities"
    "Keywords\external\integration\systems" = "External system integration"
    "Keywords\external\integration\messaging" = "Message queue integration"
    "Keywords\external\integration\fileprocessing" = "File processing utilities"
    "Keywords\external\services\user" = "User management services"
    "Keywords\external\services\product" = "Product management services"
    "Keywords\external\services\order" = "Order processing services"
    "Keywords\external\services\inventory" = "Inventory management"
    "Keywords\external\services\notification" = "Notification services"
    "Keywords\katalon\components\ui" = "UI component handlers"
    "Keywords\katalon\components\forms" = "Form handling components"
    "Keywords\katalon\components\navigation" = "Navigation components"
    "Keywords\katalon\workflows\approval" = "Approval workflow handlers"
    "Keywords\katalon\workflows\deployment" = "Deployment workflows"
    "Keywords\katalon\workflows\testing" = "Testing workflow utilities"
}

# Function to generate realistic class content
function Generate-GroovyClass {
    param(
        [string]$ClassName,
        [string]$Package,
        [string]$Purpose,
        [int]$Index
    )
    
    $packageDeclaration = $Package -replace "Keywords\\", "" -replace "\\", "."
    
    $content = @"
package $packageDeclaration

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.logging.KeywordLogger
import groovy.json.JsonBuilder
import groovy.json.JsonSlurper
import java.util.concurrent.ThreadLocalRandom
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/**
 * $Purpose - Generated class for performance testing
 * Class: $ClassName
 * Generated: `$(Get-Date -Format "yyyy-MM-dd HH:mm:ss")`
 * Index: $Index
 */
public class $ClassName {
    
    private static final String CLASS_NAME = "$ClassName"
    private static final String PACKAGE_NAME = "$packageDeclaration"
    private static final int CLASS_INDEX = $Index
    private KeywordLogger logger = new KeywordLogger()
    
    // Static configuration properties
    private static final Map<String, Object> CONFIG = [
        timeout: 30000,
        retryCount: 3,
        enableLogging: true,
        debugMode: false,
        version: "1.0.$Index"
    ]
    
    // Instance variables for state management
    private String instanceId
    private Map<String, Object> context
    private List<String> executionLog
    private boolean initialized = false
    
    /**
     * Default constructor
     */
    public $ClassName() {
        this.instanceId = UUID.randomUUID().toString()
        this.context = new HashMap<>()
        this.executionLog = new ArrayList<>()
        initialize()
    }
    
    /**
     * Initialize the class with default settings
     */
    @Keyword
    def initialize() {
        if (!initialized) {
            logger.logInfo("Initializing `$CLASS_NAME instance: `$instanceId")
            loadConfiguration()
            setupContext()
            validateEnvironment()
            initialized = true
            logExecution("Initialization completed for `$CLASS_NAME")
        }
    }
    
    /**
     * Load configuration settings
     */
    private void loadConfiguration() {
        try {
            context.putAll(CONFIG)
            context.put("initTime", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
            context.put("classIndex", CLASS_INDEX)
        } catch (Exception e) {
            logger.logError("Failed to load configuration for `$CLASS_NAME: `${e.message}")
        }
    }
    
    /**
     * Setup execution context
     */
    private void setupContext() {
        context.put("executionId", "EXE_" + System.currentTimeMillis())
        context.put("threadId", Thread.currentThread().getId())
        context.put("sessionId", "SES_" + instanceId.substring(0, 8))
    }
    
    /**
     * Validate environment requirements
     */
    @Keyword
    def validateEnvironment() {
        boolean isValid = true
        List<String> validationErrors = []
        
        // Check system properties
        if (System.getProperty("java.version") == null) {
            validationErrors.add("Java version not detected")
            isValid = false
        }
        
        // Check memory availability
        long freeMemory = Runtime.getRuntime().freeMemory()
        if (freeMemory < 1024 * 1024) { // Less than 1MB
            validationErrors.add("Low memory available: " + freeMemory + " bytes")
        }
        
        if (!isValid) {
            throw new RuntimeException("Environment validation failed: " + validationErrors.join(", "))
        }
        
        logExecution("Environment validation passed for `$CLASS_NAME")
        return isValid
    }
    
    /**
     * Execute primary business logic
     */
    @Keyword
    def executeBusinessLogic(Map<String, Object> parameters = [:]) {
        logger.logInfo("Executing business logic for `$CLASS_NAME with parameters: `${parameters}")
        
        try {
            validateParameters(parameters)
            
            def result = processBusinessRules(parameters)
            result = applyTransformations(result)
            result = validateResults(result)
            
            logExecution("Business logic execution completed successfully")
            return result
            
        } catch (Exception e) {
            logger.logError("Business logic execution failed in `$CLASS_NAME: `${e.message}")
            throw e
        }
    }
    
    /**
     * Validate input parameters
     */
    private void validateParameters(Map<String, Object> parameters) {
        if (parameters == null) {
            throw new IllegalArgumentException("Parameters cannot be null")
        }
        
        // Add specific validation rules based on class purpose
        parameters.each { key, value ->
            if (value == null) {
                logger.logWarning("Parameter '`$key' is null in `$CLASS_NAME")
            }
        }
    }
    
    /**
     * Process business rules specific to this class
     */
    private Map<String, Object> processBusinessRules(Map<String, Object> parameters) {
        Map<String, Object> result = new HashMap<>()
        
        // Simulate complex business logic
        result.put("processedAt", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
        result.put("processedBy", CLASS_NAME)
        result.put("inputCount", parameters.size())
        result.put("randomValue", ThreadLocalRandom.current().nextInt(1, 1000))
        
        // Add class-specific processing based on package
        if (PACKAGE_NAME.contains("database")) {
            result.put("recordsProcessed", ThreadLocalRandom.current().nextInt(1, 100))
            result.put("queryExecutionTime", ThreadLocalRandom.current().nextInt(10, 500))
        } else if (PACKAGE_NAME.contains("web")) {
            result.put("elementsFound", ThreadLocalRandom.current().nextInt(1, 20))
            result.put("pageLoadTime", ThreadLocalRandom.current().nextInt(500, 3000))
        } else if (PACKAGE_NAME.contains("api")) {
            result.put("responseTime", ThreadLocalRandom.current().nextInt(100, 2000))
            result.put("statusCode", 200)
        }
        
        parameters.each { key, value ->
            result.put("processed_" + key, value)
        }
        
        return result
    }
    
    /**
     * Apply data transformations
     */
    private Map<String, Object> applyTransformations(Map<String, Object> data) {
        data.put("transformed", true)
        data.put("transformationTime", System.currentTimeMillis())
        
        // Apply specific transformations based on data type
        data.each { key, value ->
            if (value instanceof String && value.length() > 100) {
                data.put(key, value.substring(0, 100) + "...")
            }
        }
        
        return data
    }
    
    /**
     * Validate processing results
     */
    private Map<String, Object> validateResults(Map<String, Object> results) {
        if (results.isEmpty()) {
            throw new RuntimeException("Processing resulted in empty data set")
        }
        
        results.put("validated", true)
        results.put("validationTime", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
        
        return results
    }
    
    /**
     * Perform data manipulation operations
     */
    @Keyword
    def performDataOperations(List<Map<String, Object>> dataSet) {
        logger.logInfo("Performing data operations on `${dataSet.size()} records")
        
        List<Map<String, Object>> processedData = []
        
        dataSet.eachWithIndex { record, index ->
            try {
                Map<String, Object> processedRecord = new HashMap<>(record)
                processedRecord.put("index", index)
                processedRecord.put("processedBy", CLASS_NAME)
                processedRecord.put("timestamp", System.currentTimeMillis())
                
                // Add some computed fields
                processedRecord.put("hash", record.hashCode())
                processedRecord.put("size", record.size())
                
                processedData.add(processedRecord)
                
            } catch (Exception e) {
                logger.logError("Failed to process record at index `$index: `${e.message}")
            }
        }
        
        logExecution("Processed `${processedData.size()} out of `${dataSet.size()} records")
        return processedData
    }
    
    /**
     * Generate test data for this class
     */
    @Keyword
    def generateTestData(int count = 10) {
        logger.logInfo("Generating `$count test data records for `$CLASS_NAME")
        
        List<Map<String, Object>> testData = []
        
        for (int i = 0; i < count; i++) {
            Map<String, Object> record = [
                id: "TEST_" + i + "_" + CLASS_INDEX,
                name: CLASS_NAME + "_TestData_" + i,
                value: ThreadLocalRandom.current().nextInt(1, 1000),
                timestamp: LocalDateTime.now().minusSeconds(i).format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
                active: ThreadLocalRandom.current().nextBoolean(),
                category: PACKAGE_NAME.split('\\.').last(),
                metadata: [
                    generatedBy: CLASS_NAME,
                    index: i,
                    random: UUID.randomUUID().toString()
                ]
            ]
            testData.add(record)
        }
        
        logExecution("Generated `${testData.size()} test data records")
        return testData
    }
    
    /**
     * Execute cleanup operations
     */
    @Keyword
    def cleanup() {
        logger.logInfo("Performing cleanup for `$CLASS_NAME instance: `$instanceId")
        
        try {
            // Clear context
            context.clear()
            
            // Log final state
            logExecution("Cleanup completed for `$CLASS_NAME")
            
            // Clear execution log
            executionLog.clear()
            
            initialized = false
            
        } catch (Exception e) {
            logger.logError("Cleanup failed for `$CLASS_NAME: `${e.message}")
        }
    }
    
    /**
     * Get class information
     */
    @Keyword
    def getClassInfo() {
        return [
            className: CLASS_NAME,
            packageName: PACKAGE_NAME,
            index: CLASS_INDEX,
            instanceId: instanceId,
            initialized: initialized,
            contextSize: context.size(),
            logSize: executionLog.size(),
            purpose: "$Purpose"
        ]
    }
    
    /**
     * Log execution events
     */
    private void logExecution(String message) {
        String logEntry = "`${LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)} - `$message"
        executionLog.add(logEntry)
        logger.logDebug(logEntry)
    }
    
    /**
     * Get execution log
     */
    @Keyword
    def getExecutionLog() {
        return new ArrayList<>(executionLog)
    }
}
"@
    
    return $content
}

# Create directory structure and generate classes
$classesGenerated = 0
$totalClasses = $ClassCount

foreach ($packageEntry in $packages.GetEnumerator()) {
    $packagePath = Join-Path $ProjectPath $packageEntry.Key
    $packagePurpose = $packageEntry.Value
    
    # Calculate number of classes for this package
    $classesPerPackage = [math]::Max(1, [math]::Floor($totalClasses / $packages.Count))
    if ($classesGenerated + $classesPerPackage -gt $totalClasses) {
        $classesPerPackage = $totalClasses - $classesGenerated
    }
    
    Write-Host "Creating package: $($packageEntry.Key) with $classesPerPackage classes" -ForegroundColor Yellow
    
    # Create directory if it doesn't exist
    if (!(Test-Path $packagePath)) {
        New-Item -ItemType Directory -Path $packagePath -Force | Out-Null
    }
    
    # Generate classes for this package
    for ($i = 0; $i -lt $classesPerPackage; $i++) {
        $classIndex = $classesGenerated + $i + 1
        $className = "Generated${classIndex}Class"
        
        # Add some variation to class names based on purpose
        $purposePrefix = switch -Regex ($packagePurpose) {
            "automation" { "Auto" }
            "business" { "Business" }
            "database" { "Data" }
            "utilities" { "Util" }
            "integration" { "Integration" }
            "services" { "Service" }
            "components" { "Component" }
            "workflows" { "Workflow" }
            default { "Generated" }
        }
        
        $className = "${purposePrefix}${classIndex}Keyword"
        
        $filePath = Join-Path $packagePath "${className}.groovy"
        
        # Generate class content
        $classContent = Generate-GroovyClass -ClassName $className -Package $packageEntry.Key -Purpose $packagePurpose -Index $classIndex
        
        # Write to file
        $classContent | Out-File -FilePath $filePath -Encoding UTF8
        
        if ($classIndex % 100 -eq 0) {
            Write-Host "Generated $classIndex classes..." -ForegroundColor Cyan
        }
    }
    
    $classesGenerated += $classesPerPackage
    
    if ($classesGenerated -ge $totalClasses) {
        break
    }
}

Write-Host "Successfully generated $classesGenerated Java/Groovy classes!" -ForegroundColor Green
Write-Host "Classes are organized across $($packages.Count) packages" -ForegroundColor Green
Write-Host "Total files created: $classesGenerated" -ForegroundColor Green

# Generate a summary report
$summaryPath = Join-Path $ProjectPath "ClassGenerationSummary.txt"
$summary = @"
Class Generation Summary
========================
Generated on: $(Get-Date -Format "yyyy-MM-dd HH:mm:ss")
Total classes generated: $classesGenerated
Target class count: $ClassCount
Packages created: $($packages.Count)

Package Distribution:
"@

foreach ($packageEntry in $packages.GetEnumerator()) {
    $summary += "`n- $($packageEntry.Key): $($packageEntry.Value)"
}

$summary += @"

Files are organized in the following structure:
- Keywords\katalon\automation\* - Katalon automation-related classes
- Keywords\katalon\business\* - Business logic classes  
- Keywords\katalon\database\* - Database-related classes
- Keywords\katalon\utilities\* - Utility classes
- Keywords\katalon\components\* - UI Component classes
- Keywords\katalon\workflows\* - Workflow classes
- Keywords\external\integration\* - External system integration classes
- Keywords\external\services\* - External service classes

Each class contains:
- Package declaration following Katalon conventions
- Import statements for Katalon core libraries
- Class documentation
- Multiple methods with @Keyword annotations
- Proper Katalon logging using KeywordLogger
- Error handling
- Business logic simulation
- Test data generation
- Cleanup methods
"@

$summary | Out-File -FilePath $summaryPath -Encoding UTF8

Write-Host "Summary report saved to: $summaryPath" -ForegroundColor Magenta