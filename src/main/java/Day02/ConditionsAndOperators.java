package Day02;

public class ConditionsAndOperators {

    public static void main(String[] args) {

        // ============================================
        // IF / ELSE IF / ELSE — basic decision logic
        // ============================================

        int statusCode = 200;

        if(statusCode == 200){
            System.out.println("API Success -  Proceed with Test");
        } else if (statusCode == 401){
            System.out.println("Unauthorised - check Auth Token");
        }else if (statusCode == 404){
            System.out.println("Not found - check endpoint URL");
        }else if (statusCode == 500){
            System.out.println("Server Error - raise with dev team");
        }else {
            System.out.println("Unexpected Status: " + statusCode);
        }


        // ============================================
        // LOGICAL OPERATORS in automation
        // ============================================

        boolean isLoggedIn = true;
        boolean hasAdminRole = false;
        boolean isHeadless = true;
        boolean isCIEnvironment = true;

        // AND && — both must be true
        if(isLoggedIn && hasAdminRole){
            System.out.println("Can Access Admin");
        }else {
            System.out.println("Access Denied - need Login and Admin Role");
        }

        // OR || — at least one must be true
        if (isHeadless || isCIEnvironment) {
            System.out.println("Running in non-visual mode");
        }

        // NOT != — flip the boolean
        if(!hasAdminRole){
            System.out.println("User is not Admin - skip admin tests");
        }

        // ============================================
        // TERNARY OPERATOR — one-line if/else
        // Format: condition ? valueIfTrue : valueIfFalse
        // Use for simple assignments only — not complex logic
        // ============================================


        String environment = "staging";
        String baseURL = environment.equals("prod")
                ? "https://app.automationtesting.com"
                : "https://staging.automationtesting.com";

        System.out.println("Running tests on: " + baseURL);

        // ============================================
        // SWITCH — best for multiple fixed values
        // Like browser names, environments, test types
        // ============================================

        String browser = "firefox";

        switch (browser.toLowerCase()){
            case "chrome":
                System.out.println("launching ChromeDriver");
                break;
            case "firefox":
                System.out.println("launching firefoxDriver");
                break;
            case "edge":
                System.out.println("launching EdgeDriver");
                break;
            default:
                System.out.println("Unknown Browser: " + browser +
                        " - defaulting to Chrome");
                break;
        }

        // ============================================
        // MODERN SWITCH (Java 14+) — arrow syntax
        // Cleaner, no break needed, no fall-through
        // ============================================


        String testType = "smoke";

        String suiteToRun = switch (testType.toLowerCase()){
            case "smoke"        -> "testng.smoke.xml";
            case "sanity"       -> "testng.sanity.xml";
            case "regression"   -> "testng.regression.xml";
            default             -> "testng.full.xml";
        };


        // ============================================
        // NULL SAFETY — always check before using
        // Most common cause of NullPointerException
        // ============================================

        String authToken = null;

        // WRONG — this will throw NullPointerException
        //  if(authToken.equals("Bearer 123")){}


        if(authToken != null && authToken.equals("Bearer 123")){
            System.out.println("Valid Token");
        } else{
            System.out.println("Token missing - login required");
        }

        // Even cleaner — use null check with isEmpty
        if(authToken != null && !authToken.isEmpty()){
            System.out.println("Token present: " + authToken);
        }else {
            System.out.println("No Token found");
        }


    }
}
