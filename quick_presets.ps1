#!/usr/bin/env powershell

# Quick preset configurations for different testing scenarios

Write-Host "🎯 Katalon Compilation Test Presets" -ForegroundColor Green
Write-Host "====================================" -ForegroundColor Green
Write-Host ""

Write-Host "Available presets:" -ForegroundColor Cyan
Write-Host "1. Small Test    - 500 classes, 10 test cases (Quick reproduction test)" -ForegroundColor White
Write-Host "2. Medium Test   - 2,000 classes, 25 test cases (Moderate stress)" -ForegroundColor White  
Write-Host "3. Large Test    - 5,000 classes, 50 test cases (High stress)" -ForegroundColor White
Write-Host "4. Extreme Test  - 10,000 classes, 100 test cases (Maximum stress)" -ForegroundColor White
Write-Host "5. Custom        - Specify your own numbers" -ForegroundColor White
Write-Host "6. Clean         - Remove all generated files" -ForegroundColor White
Write-Host ""

$choice = Read-Host "Select preset (1-6)"

switch ($choice) {
    "1" {
        Write-Host "🔧 Running Small Test preset..." -ForegroundColor Yellow
        .\generate_test_classes.ps1 -TotalClasses 500 -TestCases 10 -CrossDepClasses 10 -ProblematicClasses 20 -ClassesPerPackage 50
    }
    "2" {
        Write-Host "🔧 Running Medium Test preset..." -ForegroundColor Yellow
        .\generate_test_classes.ps1 -TotalClasses 2000 -TestCases 25 -CrossDepClasses 25 -ProblematicClasses 50 -ClassesPerPackage 80
    }
    "3" {
        Write-Host "🔧 Running Large Test preset..." -ForegroundColor Yellow
        .\generate_test_classes.ps1 -TotalClasses 5000 -TestCases 50 -CrossDepClasses 40 -ProblematicClasses 75 -ClassesPerPackage 100
    }
    "4" {
        Write-Host "🔧 Running Extreme Test preset..." -ForegroundColor Yellow
        .\generate_test_classes.ps1 -TotalClasses 10000 -TestCases 100 -CrossDepClasses 50 -ProblematicClasses 100 -ClassesPerPackage 100
    }
    "5" {
        Write-Host "🔧 Custom configuration..." -ForegroundColor Yellow
        $totalClasses = Read-Host "Total classes to generate (default: 1000)"
        $testCases = Read-Host "Number of test cases (default: 20)"
        $crossDep = Read-Host "Cross-dependency classes (default: 20)"
        $problematic = Read-Host "Problematic import classes (default: 30)"
        $perPackage = Read-Host "Classes per package (default: 50)"
        
        # Set defaults if empty
        if ([string]::IsNullOrWhiteSpace($totalClasses)) { $totalClasses = 1000 }
        if ([string]::IsNullOrWhiteSpace($testCases)) { $testCases = 20 }
        if ([string]::IsNullOrWhiteSpace($crossDep)) { $crossDep = 20 }
        if ([string]::IsNullOrWhiteSpace($problematic)) { $problematic = 30 }
        if ([string]::IsNullOrWhiteSpace($perPackage)) { $perPackage = 50 }
        
        .\generate_test_classes.ps1 -TotalClasses $totalClasses -TestCases $testCases -CrossDepClasses $crossDep -ProblematicClasses $problematic -ClassesPerPackage $perPackage
    }
    "6" {
        Write-Host "🧹 Cleaning generated files..." -ForegroundColor Yellow
        .\generate_test_classes.ps1 -Clean
    }
    default {
        Write-Host "❌ Invalid choice. Please run the script again and select 1-6." -ForegroundColor Red
    }
}

Write-Host ""
Write-Host "📖 Next Steps:" -ForegroundColor Cyan
Write-Host "1. Open Katalon Studio" -ForegroundColor White
Write-Host "2. Refresh the project (F5)" -ForegroundColor White
Write-Host "3. Go to Project > Clean" -ForegroundColor White
Write-Host "4. Immediately run 'RA - Smoke Test' suite" -ForegroundColor White
Write-Host "5. Monitor Console/Log Viewer for compilation errors" -ForegroundColor White
Write-Host ""
