class AppConfig {

    static String appName;
    static String version;
    static int maxSessions;

    // Static Block
    static {
        appName = "Student Management System";
        version = "2.0";
        maxSessions = 100;

        System.out.println("Application Configuration Initialized");
    }

    // Display Configuration Details
    static void displayConfig() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Sessions: " + maxSessions);
    }

    // Check Supported Version
    static boolean isVersionSupported(String checkVersion) {
        return version.equals(checkVersion);
    }
}

public class ApplicationConfiguration {

    public static void main(String[] args) {

        // Display configuration
        AppConfig.displayConfig();

        System.out.println();

        // Check version
        String checkVersion = "2.0";

        if (AppConfig.isVersionSupported(checkVersion)) {
            System.out.println("Version " + checkVersion + " is supported.");
        } else {
            System.out.println("Version " + checkVersion + " is not supported.");
        }
    }
}