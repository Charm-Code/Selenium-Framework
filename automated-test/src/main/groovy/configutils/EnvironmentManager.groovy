package configutils

import org.testng.Reporter

class EnvironmentManager {
    static String getBaseUrl() {

        switch (ConfigReader.get("environment")?.toLowerCase()) {
            case "development":
                return "https://nxtdev.monster.com"
               break
            case "pre-production":
                return "https://nxtpreprod.monster.com"
                break
            case "production":
                return "https://monster.com"
                break
            default:
                Reporter.log("Error in environment or Unsupported environment : "+ConfigReader.get("environemnt"), true)
                throw new RuntimeException("Unsupported environment: " + ConfigReader.get("environemnt"))
        }
    }

    static String getMailUserAgent(){
        switch (ConfigReader.get("environment")?.toLowerCase()) {
            case "development":
                return "https://platforms-mailuseragent-application.mwwnextappdev-us.monster-next.com/?apikey="
                break
            case "pre-production":
                return "https://platforms-mailuseragent-application.mwwnextapppreprod-us.monster-next.com/?apikey="
                break
            case "production":
                return "https://platforms-mailuseragent-application.mwwnextapppreprod-us.monster-next.com/?apikey="
                break
            default:
                Reporter.log("Error in environment or Unsupported environment : "+ConfigReader.get("environemnt"), true)
                throw new RuntimeException("Unsupported environment: " + ConfigReader.get("environemnt"))
        }
    }
}
