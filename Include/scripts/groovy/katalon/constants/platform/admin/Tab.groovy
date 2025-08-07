package katalon.constants.platform.admin

public class Tab {
	public static final ACCOUNT = "Account"
	public static final ORGANIZATION = "Organization"
	public static final ORG = "Org"
	public static final SYSTEM = "System"
	public static final SETTINGS = "Settings"
}

public class AccountSubTab {
	public static final GENEREAL = "General"
	public static final LICENSE_MANAGEMENT = "License Management"
	public static final LICENSE_UTILIZATION = "License Utilization"
}

public class OrganizationSubTab {
	public static final ORGANIZATION_MANAGEMENT = "Organization Management"
	public static final PORTFOLIO_MANAGEMENT = "Portfolio Management"
	public static final USER_MANAGEMENT = "User Management"
	public static final USER_MANAGEMENT_URL = "admin/organization/user-management"
}

public class SystemSubTab {
	public static final GENEREAL = "General"
	public static final PERMISSION = "Permission"
	public static final SYSTEM_CONFIGURATIONS = "Configurations"
	public static final SYSTEM_INTEGRATIONS = "Integrations"
}

public class ProjectSubTab {
	public static final GENEREAL = "General"
	public static final PROJECT_CONFIGURATIONS = "Configurations"
	public static final PROJECT_INTEGRATIONS = "Integrations"
	public static final PROJECT_MEMBER = "Members"
}

public class AdminUrl{
	public static final USER_PROFILE = "user-profile/project"
	public static final USER_SETTINGS = "user-settings/api-key"
	public static final USER_INTEGRATION = "user-settings/personal-integration"
	public static final PROJECT_MEMBER_URL = {String projectId -> "project/$projectId/admin/project/members"}
	public static final PROJECT_INTEGRATION_URL = {String projectId -> "project/$projectId/admin/project/integrations"}
	public static final PROJECT_GENERAL_URL = {String projectId -> "project/$projectId/admin/project/general"}
	public static final SYSTEM_URL = "admin/system/system-general"
	public static final SYSTEM_PERMISSION_URL = "admin/system/system-permission"
	public static final SYSTEM_INTEGRATION_URL = "admin/system/system-integration"
	public static final SYSTEM_CONFIGURATION_URL = "admin/system/configurations/ai-service"
	public static final ACCOUNT_URL = "admin/account/general"
	public static final LICNESE_MANAGEMENT_URL = "admin/account/license-management"
	public static final LICENSE_UTILIZATION_URL = "admin/account/license-utilization"
	public static final ORGANIZATION_URL = "admin/organization/organization-management"
	public static final USER_MANAGEMENT_URL = "admin/organization/user-management"
}
