package Day01;

public class AutomationVariables {
    public static void main(String args[]){

        // ============================================
        // PRIMITIVE TYPES — stored directly in memory
        // ============================================

        // int - use for timeout values, retry counts, port numbers etc
        int timeout = 30;
        int maxRetry = 3;
        int browserPort = 4444;

        // boolean — use for headless mode, flags, feature toggles
        boolean headless = true;
        boolean takeScreenshot = true;
        boolean parallelExecution = false;

        // double — use for polling intervals, wait times, precision values
        double pollingInterval = 0.5;

        // long — use for timestamps, durations, large counts, phone numbers, large IDs
        long testRunID = 1234567890L;

        // ============================================
        // REFERENCE TYPES — stored as object reference
        // ============================================

        // String — use for URLs, browser names, credentials, locators, file paths, user credentials, test data

        String baseURL = "https://example.com";
        String browserName = "chrome";
        String username = "testuser";
        String password = "password123";

        // null — String can be null, primitives CANNOT
        String authToken = null;

        // ============================================
        // CONSTANTS — values that never change
        // static final = belongs to class, never changes
        // ============================================
        // NOTE: constants go at class level, not inside main
        // We declare them here for learning visibility only


        final int MaxTimeout = 60;
        final String AppName = "MyAutomationFramework";

        // ============================================
        // PRINTING
        // ============================================

        System.out.println("Browser Name: " + browserName);
        System.out.println("Base URL: " + baseURL);
        System.out.printf("Timeout: %d seconds, Headless: %b%n", timeout, headless);

        // safe null check before printing authToken
        if(authToken!=null){
            System.out.println("Token length " + authToken.length());
        }else {
            System.out.println("No Token - login required first");
        }


    }
}
