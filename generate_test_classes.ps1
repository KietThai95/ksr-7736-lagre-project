# PowerShell script to generate test classes and stress test Katalon compilation
# Run this script from the project root directory

Write-Host "🚀 Katalon Compilation Stress Test Generator" -ForegroundColor Green
Write-Host "===========================================" -ForegroundColor Green

# Check if we're in the right directory
if (-not (Test-Path "katalon-gen3-qengineer-automation.prj")) {
    Write-Host "❌ Error: Please run this script from the Katalon project root directory" -ForegroundColor Red
    exit 1
}

# Function to run the Groovy generator
function Run-ClassGenerator {
    Write-Host "📦 Generating $TotalClasses test classes..." -ForegroundColor Yellow
    
    try {
        # Try to use Katalon's embedded Groovy first
        $katalonPath = Get-ChildItem -Path "C:\Program Files" -Filter "Katalon*" -Directory | Select-Object -First 1
        if ($katalonPath) {
            $groovyPath = Join-Path $katalonPath.FullName "configuration\resources\groovy\bin\groovy.exe"
            if (Test-Path $groovyPath) {
                & $groovyPath "generate_test_classes.groovy" $TotalClasses $ClassesPerPackage $CrossDepClasses $ProblematicClasses
            } else {
                # Fall back to system Groovy
                groovy generate_test_classes.groovy $TotalClasses $ClassesPerPackage $CrossDepClasses $ProblematicClasses
            }
        } else {
            # Fall back to system Groovy
            groovy generate_test_classes.groovy $TotalClasses $ClassesPerPackage $CrossDepClasses $ProblematicClasses
        }
        
        Write-Host "✅ Successfully generated test classes!" -ForegroundColor Green
    }
    catch {
        Write-Host "❌ Error running class generator: $($_.Exception.Message)" -ForegroundColor Red
        Write-Host "💡 Make sure Groovy is installed or use Katalon Studio's built-in Groovy" -ForegroundColor Yellow
    }
}

# Function to create additional problematic test cases
function Create-ProblematicTestCases {
    Write-Host "🔧 Creating $TestCases additional problematic test cases..." -ForegroundColor Yellow
    
    $testCasesDir = "Test Cases\Generated"
    New-Item -ItemType Directory -Path $testCasesDir -Force | Out-Null
    
    for ($i = 1; $i -le $TestCases; $i++) {
        $testCaseName = "Generated Stress Test $i"
        $testCaseDir = Join-Path $testCasesDir $testCaseName
        New-Item -ItemType Directory -Path $testCaseDir -Force | Out-Null
        
        # Create .tc file
        $tcContent = @"
<?xml version="1.0" encoding="UTF-8"?>
<TestCaseEntity>
   <description>Generated stress test case $i</description>
   <name>$testCaseName</name>
   <tag>generated,stress-test</tag>
   <comment></comment>
   <recordOption>OTHER</recordOption>
   <testCaseGuid>$(New-Guid)</testCaseGuid>
</TestCaseEntity>
"@
        
        Set-Content -Path (Join-Path $testCaseDir "$testCaseName.tc") -Value $tcContent
        
        # Create Script file
        $scriptContent = @"
import katalon.pages.platform.common.Filter
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.DashboardPage
import katalon.utilities.DateTimeUtility
import generated.package0.TestClass0_0
import generated.crossdeps.CrossDep0
import generated.problematic.ProblematicImport0

import com.kms.katalon.core.util.KeywordUtil

// Generated stress test case $i
KeywordUtil.logInfo("Executing generated stress test $i")

// Try to use various generated classes to stress compilation
try {
    def testClass = new generated.package0.TestClass0_0()
    testClass.performAction0()
    testClass.validateState0()
    
    def crossDep = new generated.crossdeps.CrossDep0()
    crossDep.getInfo0()
    
    def problematic = new generated.problematic.ProblematicImport0()
    problematic.getImportedClass0()
    
    KeywordUtil.logInfo("Stress test $i completed successfully")
} catch (Exception e) {
    KeywordUtil.markError("Stress test $i failed: " + e.message)
}
"@
        
        $scriptDir = Join-Path $testCaseDir "Scripts"
        New-Item -ItemType Directory -Path $scriptDir -Force | Out-Null
        Set-Content -Path (Join-Path $scriptDir "Script$(Get-Date -Format 'yyyyMMddHHmmss').groovy") -Value $scriptContent
    }
    
    Write-Host "✅ Created $TestCases additional test cases!" -ForegroundColor Green
}

# Function to create a stress test suite
function Create-StressTestSuite {
    Write-Host "📋 Creating stress test suite..." -ForegroundColor Yellow
    
    $testSuitesDir = "Test Suites\Generated"
    New-Item -ItemType Directory -Path $testSuitesDir -Force | Out-Null
    
    $testSuiteContent = @"
<?xml version="1.0" encoding="UTF-8"?>
<TestSuiteEntity>
   <description>Compilation stress test suite with generated classes</description>
   <name>Compilation Stress Test</name>
   <tag>stress-test,compilation</tag>
   <isRerun>false</isRerun>
   <mailRecipient></mailRecipient>
   <numberOfRerun>1</numberOfRerun>
   <pageLoadTimeout>30</pageLoadTimeout>
   <pageLoadTimeoutDefault>true</pageLoadTimeoutDefault>
   <rerunFailedTestCasesOnly>false</rerunFailedTestCasesOnly>
   <rerunImmediately>true</rerunImmediately>
   <testSuiteGuid>$(New-Guid)</testSuiteGuid>
"@
    
    # Add test case links for generated tests
    $testCasesToInclude = [Math]::Min(20, $TestCases)
    for ($i = 1; $i -le $testCasesToInclude; $i++) {
        $testSuiteContent += @"
   <testCaseLink>
      <guid>$(New-Guid)</guid>
      <isReuseDriver>false</isReuseDriver>
      <isRun>true</isRun>
      <testCaseId>Test Cases/Generated/Generated Stress Test $i</testCaseId>
      <usingDataBindingAtTestSuiteLevel>false</usingDataBindingAtTestSuiteLevel>
   </testCaseLink>
"@
    }
    
    $testSuiteContent += @"
</TestSuiteEntity>
"@
    
    Set-Content -Path (Join-Path $testSuitesDir "Compilation Stress Test.ts") -Value $testSuiteContent
    
    Write-Host "✅ Created compilation stress test suite!" -ForegroundColor Green
}

# Function to clean generated files
function Clean-GeneratedFiles {
    Write-Host "🧹 Cleaning previously generated files..." -ForegroundColor Yellow
    
    if (Test-Path "Keywords\generated") {
        Remove-Item "Keywords\generated" -Recurse -Force
        Write-Host "  Removed Keywords\generated" -ForegroundColor Gray
    }
    
    if (Test-Path "Test Cases\Generated") {
        Remove-Item "Test Cases\Generated" -Recurse -Force
        Write-Host "  Removed Test Cases\Generated" -ForegroundColor Gray
    }
    
    if (Test-Path "Test Suites\Generated") {
        Remove-Item "Test Suites\Generated" -Recurse -Force
        Write-Host "  Removed Test Suites\Generated" -ForegroundColor Gray
    }
    
    if (Test-Path "bin") {
        Remove-Item "bin" -Recurse -Force
        Write-Host "  Removed bin directory" -ForegroundColor Gray
    }
    
    Write-Host "✅ Cleanup completed!" -ForegroundColor Green
}

# Function to display instructions
function Show-Instructions {
    Write-Host ""
    Write-Host "📖 Instructions for Reproducing Compilation Issues:" -ForegroundColor Cyan
    Write-Host "=================================================" -ForegroundColor Cyan
    Write-Host ""
    Write-Host "Usage Examples:" -ForegroundColor White
    Write-Host "  .\generate_test_classes.ps1                              # Default: 10,000 classes, 50 test cases" -ForegroundColor Gray
    Write-Host "  .\generate_test_classes.ps1 -TotalClasses 5000           # Generate 5,000 classes" -ForegroundColor Gray
    Write-Host "  .\generate_test_classes.ps1 -TestCases 25                # Generate 25 test cases" -ForegroundColor Gray
    Write-Host "  .\generate_test_classes.ps1 -TotalClasses 1000 -TestCases 10  # Small test run" -ForegroundColor Gray
    Write-Host "  .\generate_test_classes.ps1 -Clean                       # Clean up generated files" -ForegroundColor Gray
    Write-Host ""
    Write-Host "Parameters:" -ForegroundColor White
    Write-Host "  -TotalClasses: Number of keyword classes to generate (default: 10000)" -ForegroundColor Gray
    Write-Host "  -TestCases: Number of test cases to generate (default: 50)" -ForegroundColor Gray
    Write-Host "  -CrossDepClasses: Number of cross-dependency classes (default: 50)" -ForegroundColor Gray
    Write-Host "  -ProblematicClasses: Number of problematic import classes (default: 100)" -ForegroundColor Gray
    Write-Host "  -ClassesPerPackage: Classes per package (default: 100)" -ForegroundColor Gray
    Write-Host ""
    Write-Host "1. Open Katalon Studio and import this project" -ForegroundColor White
    Write-Host "2. Go to Project > Clean to clear any cached compilation" -ForegroundColor White
    Write-Host "3. Try running the 'RA - Smoke Test' suite immediately after cleaning" -ForegroundColor White
    Write-Host "4. Try running the 'Compilation Stress Test' suite" -ForegroundColor White
    Write-Host "5. Run multiple test suites in parallel" -ForegroundColor White
    Write-Host "6. Monitor for compilation errors in the Console/Log Viewer" -ForegroundColor White
    Write-Host ""
    Write-Host "🎯 Ways to increase chances of reproducing the issue:" -ForegroundColor Yellow
    Write-Host "- Run tests immediately after Project > Clean" -ForegroundColor Gray
    Write-Host "- Run tests while system is under memory pressure" -ForegroundColor Gray
    Write-Host "- Run multiple test suites simultaneously" -ForegroundColor Gray
    Write-Host "- Close and reopen Katalon Studio between runs" -ForegroundColor Gray
    Write-Host "- Import project into fresh Katalon installation" -ForegroundColor Gray
    Write-Host ""
    Write-Host "🔧 To clean up generated files, run:" -ForegroundColor Green
    Write-Host "    .\generate_test_classes.ps1 -Clean" -ForegroundColor Gray
    Write-Host ""
}

# Main execution
param(
    [switch]$Clean,
    [switch]$Help,
    [int]$TotalClasses = 10000,
    [int]$TestCases = 50,
    [int]$CrossDepClasses = 50,
    [int]$ProblematicClasses = 100,
    [int]$ClassesPerPackage = 100
)

if ($Help) {
    Show-Instructions
    exit 0
}

if ($Clean) {
    Clean-GeneratedFiles
    exit 0
}

Write-Host ""
Write-Host "This script will generate $TotalClasses classes and $TestCases test cases to stress test Katalon compilation"
Write-Host "This may take several minutes and will use significant disk space."
Write-Host ""
$continue = Read-Host "Do you want to continue? (y/N)"

if ($continue -ne "y" -and $continue -ne "Y") {
    Write-Host "Operation cancelled." -ForegroundColor Yellow
    exit 0
}

# Clean any existing generated files first
Clean-GeneratedFiles

# Run the generation process
$stopwatch = [System.Diagnostics.Stopwatch]::StartNew()

Run-ClassGenerator
Create-ProblematicTestCases  
Create-StressTestSuite

$stopwatch.Stop()

Write-Host ""
Write-Host "🎉 Generation completed in $($stopwatch.Elapsed.TotalSeconds.ToString('F1')) seconds!" -ForegroundColor Green
Write-Host ""

# Show file count
$generatedFiles = Get-ChildItem -Path "Keywords\generated" -Recurse -File | Measure-Object
Write-Host "📊 Generated $($generatedFiles.Count) keyword files" -ForegroundColor Cyan

Show-Instructions
