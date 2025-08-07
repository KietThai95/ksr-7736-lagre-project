package katalon.utilities

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.util.KeywordUtil

/**
 * Utility class to ensure all custom keywords are properly loaded
 * Call this from Test Listeners to prevent compilation issues
 */
public class ProjectInitializer {
    
    
    static void preloadCustomClasses() {
        try {
            // Force loading of commonly used custom classes
            Class.forName('katalon.pages.platform.common.Filter')
            Class.forName('katalon.pages.platform.common.HomePage') 
            Class.forName('katalon.pages.platform.common.SignInPage')
            Class.forName('katalon.pages.platform.reports.DashboardPage')
            Class.forName('katalon.utilities.DateTimeUtility')
            
            KeywordUtil.logInfo("Custom classes preloaded successfully")
        } catch (ClassNotFoundException e) {
            KeywordUtil.logInfo("Some custom classes not found during preload: " + e.message)
        }
    }
}
