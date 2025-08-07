#!/usr/bin/env groovy

/**
 * Script to generate a large number of test classes to stress test Katalon Studio compilation
 * This helps reproduce intermittent compilation issues by creating complex dependency chains
 */

import java.nio.file.Files
import java.nio.file.Paths
import java.nio.file.StandardOpenOption

class TestClassGenerator {
    
    static final String BASE_PATH = "Keywords/generated"
    static final String PACKAGE_PREFIX = "generated"
    
    // Configurable parameters (can be overridden by command line args)
    int TOTAL_CLASSES = 10000
    int CLASSES_PER_PACKAGE = 100
    int CROSS_DEP_CLASSES = 50
    int PROBLEMATIC_CLASSES = 100
    
    TestClassGenerator(String[] args = []) {
        if (args.length >= 1) TOTAL_CLASSES = args[0] as Integer
        if (args.length >= 2) CLASSES_PER_PACKAGE = args[1] as Integer
        if (args.length >= 3) CROSS_DEP_CLASSES = args[2] as Integer
        if (args.length >= 4) PROBLEMATIC_CLASSES = args[3] as Integer
        
        println "Configuration:"
        println "- Total Classes: ${TOTAL_CLASSES}"
        println "- Classes Per Package: ${CLASSES_PER_PACKAGE}"
        println "- Cross Dependency Classes: ${CROSS_DEP_CLASSES}"
        println "- Problematic Import Classes: ${PROBLEMATIC_CLASSES}"
        println ""
    }
    
    static void main(String[] args) {
        println "Starting generation of test classes..."
        
        def generator = new TestClassGenerator(args)
        generator.generateAllClasses()
        
        println "Generation complete! Created ${generator.TOTAL_CLASSES} classes in ${BASE_PATH}"
        println "You can now run your test suite to reproduce compilation issues."
    }
    
    void generateAllClasses() {
        def packagesNeeded = Math.ceil(TOTAL_CLASSES / CLASSES_PER_PACKAGE)
        
        for (int packageIndex = 0; packageIndex < packagesNeeded; packageIndex++) {
            generatePackage(packageIndex)
        }
        
        // Generate some cross-dependency classes
        generateCrossDependencyClasses()
        
        // Generate classes that import the original problematic classes
        generateProblematicImportClasses()
    }
    
    void generatePackage(int packageIndex) {
        def packageName = "${PACKAGE_PREFIX}.package${packageIndex}"
        def packagePath = "${BASE_PATH}/${packageName.replace('.', '/')}"
        
        // Create directory
        def dir = Paths.get(packagePath)
        Files.createDirectories(dir)
        
        def classesInThisPackage = Math.min(CLASSES_PER_PACKAGE, TOTAL_CLASSES - (packageIndex * CLASSES_PER_PACKAGE))
        
        for (int classIndex = 0; classIndex < classesInThisPackage; classIndex++) {
            generateClass(packageName, packagePath, classIndex, packageIndex)
        }
        
        println "Generated package ${packageName} with ${classesInThisPackage} classes"
    }
    
    void generateClass(String packageName, String packagePath, int classIndex, int packageIndex) {
        def className = "TestClass${packageIndex}_${classIndex}"
        def fileName = "${className}.groovy"
        def filePath = "${packagePath}/${fileName}"
        
        def imports = generateImports(packageIndex, classIndex)
        def classContent = generateClassContent(packageName, className, packageIndex, classIndex)
        
        def fullContent = """package ${packageName}

${imports}

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.util.KeywordUtil

/**
 * Generated test class ${className}
 * Package: ${packageName}
 * Used for stress testing Katalon compilation
 */
${classContent}
"""
        
        Files.write(Paths.get(filePath), fullContent.getBytes(), StandardOpenOption.CREATE)
    }
    
    String generateImports(int packageIndex, int classIndex) {
        def imports = []
        
        // Add some random imports to other generated packages
        if (packageIndex > 0) {
            def prevPackage = packageIndex - 1
            imports << "import ${PACKAGE_PREFIX}.package${prevPackage}.TestClass${prevPackage}_0"
        }
        
        // Occasionally import from different packages to create dependency chains
        if (classIndex % 10 == 0 && packageIndex > 1) {
            def randomPackage = Math.max(0, packageIndex - 2)
            imports << "import ${PACKAGE_PREFIX}.package${randomPackage}.TestClass${randomPackage}_5"
        }
        
        return imports.join('\n')
    }
    
    String generateClassContent(String packageName, String className, int packageIndex, int classIndex) {
        def baseClass = (classIndex % 3 == 0) ? "extends katalon.fw.lib.BasePage<${className}>" : ""
        
        return """public class ${className} ${baseClass} {
    
    private static final String CLASS_ID = "${className}_${packageIndex}_${classIndex}"
    private String instanceId = UUID.randomUUID().toString()
    
    
    public ${className} performAction${classIndex}() {
        KeywordUtil.logInfo("Executing action in ${className}")
        return this
    }
    
    
    public ${className} validateState${classIndex}() {
        KeywordUtil.logInfo("Validating state in ${className}")
        return this
    }
    
    
    public String getClassInfo() {
        return "Class: ${className}, Package: ${packageName}, ID: " + CLASS_ID
    }
    
    
    public void complexMethod${classIndex}() {
        def data = [:]
        data.put("className", "${className}")
        data.put("packageIndex", ${packageIndex})
        data.put("classIndex", ${classIndex})
        
        // Simulate some complex logic
        for (int i = 0; i < 10; i++) {
            data.put("iteration_" + i, "value_" + i)
        }
        
        KeywordUtil.logInfo("Complex method executed: " + data.toString())
    }
    
    public String toString() {
        return "${className}[" + instanceId + "]"
    }
}"""
    }
    
    void generateCrossDependencyClasses() {
        println "Generating ${CROSS_DEP_CLASSES} cross-dependency classes..."
        
        def packagePath = "${BASE_PATH}/crossdeps"
        Files.createDirectories(Paths.get(packagePath))
        
        // Create classes that depend on each other in circular ways
        for (int i = 0; i < CROSS_DEP_CLASSES; i++) {
            def className = "CrossDep${i}"
            def nextClass = "CrossDep${(i + 1) % CROSS_DEP_CLASSES}"
            def prevClass = "CrossDep${Math.max(0, i - 1)}"
            
            def content = """package generated.crossdeps

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.util.KeywordUtil

/**
 * Cross-dependency class ${className}
 * Creates complex dependency chains to stress compilation
 */
public class ${className} {
    
    
    public void useNext${i}() {
        KeywordUtil.logInfo("${className} using next class")
        // Reference to next class (commented to avoid compilation issues)
        // def next = new ${nextClass}()
    }
    
    
    public void usePrev${i}() {
        KeywordUtil.logInfo("${className} using previous class")
        // Reference to previous class (commented to avoid compilation issues)
        // def prev = new ${prevClass}()
    }
    
    
    public String getInfo${i}() {
        return "${className} - Complex dependency class ${i}"
    }
}
"""
            
            def filePath = "${packagePath}/${className}.groovy"
            Files.write(Paths.get(filePath), content.getBytes(), StandardOpenOption.CREATE)
        }
    }
    
    void generateProblematicImportClasses() {
        println "Generating ${PROBLEMATIC_CLASSES} classes that import original problematic classes..."
        
        def packagePath = "${BASE_PATH}/problematic"
        Files.createDirectories(Paths.get(packagePath))
        
        def problematicClasses = [
            'katalon.pages.platform.common.Filter',
            'katalon.pages.platform.common.HomePage',
            'katalon.pages.platform.common.SignInPage',
            'katalon.pages.platform.reports.DashboardPage',
            'katalon.utilities.DateTimeUtility'
        ]
        
        for (int i = 0; i < PROBLEMATIC_CLASSES; i++) {
            def className = "ProblematicImport${i}"
            def importClass = problematicClasses[i % problematicClasses.size()]
            def simpleClassName = importClass.split('\\.').last()
            
            def content = """package generated.problematic

import ${importClass}
import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.util.KeywordUtil

/**
 * Class that imports ${importClass}
 * This helps reproduce the original compilation issue
 */
public class ${className} {
    
    
    public void use${simpleClassName}${i}() {
        try {
            KeywordUtil.logInfo("${className} attempting to use ${simpleClassName}")
            // Actual usage would go here
            // def instance = new ${simpleClassName}()
        } catch (Exception e) {
            KeywordUtil.markError("Failed to use ${simpleClassName}: " + e.message)
        }
    }
    
    
    public String getImportedClass${i}() {
        return "${importClass}"
    }
    
    
    public void stressTest${i}() {
        for (int j = 0; j < 100; j++) {
            use${simpleClassName}${i}()
            Thread.sleep(1) // Small delay to simulate work
        }
    }
}
"""
            
            def filePath = "${packagePath}/${className}.groovy"
            Files.write(Paths.get(filePath), content.getBytes(), StandardOpenOption.CREATE)
        }
    }
}

// Run the generator
new TestClassGenerator().main(args)
