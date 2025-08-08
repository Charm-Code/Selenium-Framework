package testdata

import configutils.ConfigReader
@SuppressWarnings("unused")
class LoginUser {
    static String validCredential_username1
    static String validCredential_password1

    static String validCredential_username2
    static String validCredential_password2

    static String inCompleteUserName
    static String invalidUserName2
    static String invalidPassword1
    static String invalidPassword2
    static String unRegisteredUserName


    static {
        def env = ConfigReader.get("environment")?.toLowerCase()
        switch (env) {
            case "pre-production":
                validCredential_username1= "artemisQA1@ses.nxtpreprod.monster.com"
                validCredential_password1= "Test@123"

                validCredential_username2="artemisQA2@ses.nxtpreprod.monster.com"
                validCredential_password2="Test@123"

                inCompleteUserName="artemisQA1@"
                invalidPassword1="Test@123456"

                invalidUserName2="artemisQAa@ses.nxtpreprod.monster.com"
                invalidPassword2="QaPass123"

                break

            case "development":
                validCredential_username1 = "artemisDEV1@ses.nxtdev.monster.com"
                validCredential_password1 = "Test@123"

                validCredential_username2="artemisDEV2@ses.nxtdev.monster.com"
                validCredential_password2="Test@123"


                inCompleteUserName="artemisDev1@"
                invalidPassword1="Test@123456"

                invalidUserName2="artemisDEVa@ses.nxtdev.monster.com"
                invalidPassword2="QaPass123"
                break

            case "production":
                validCredential_username1 = "artemisPRD1@ses.nxtpreprod.monster.com"
                validCredential_password1 = "Test@123"

                validCredential_username2="artemisPRD2@ses.nxtpreprod.monster.com"
                validCredential_password2="Test@123"


                inCompleteUserName="artemisQA1@"
                invalidPassword1="Test@123456"

                invalidUserName2="artemisPRDa@ses.nxtpreprod.monster.com"
                invalidPassword2="QaPass123"
                break

            default:
                throw new RuntimeException("Cannot return data due to Unsupported environment: $env")

        }
    }
}


