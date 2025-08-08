package testdata

import configutils.ConfigReader
import utils.CommonUtils

class ResetAndChangePassword {
    static  String passwordReset_validUserName1
    static  String passwordReset_validNewPassword1

    static String passwordReset_invalidLengthNewPassword
    static String passwordReset_invalidCriteriaNewPassword
    static String passwordReset_validNewPassword2
    static String passwordReset_invalidLengthCriteriaPassword
    static String passwordReset_validPassword

    static {
        def env = ConfigReader.get("environment")?.toLowerCase()
        switch (env) {
            case "pre-production":
                passwordReset_validUserName1 = "artemispreprod3@ses.nxtpreprod.monster.com"
                passwordReset_validNewPassword1="Test@${CommonUtils.generateRandomNumber(4)}"
                passwordReset_invalidLengthNewPassword="Test@12"
                passwordReset_invalidCriteriaNewPassword="test1234"
                passwordReset_invalidLengthCriteriaPassword = "test123"
                passwordReset_validPassword ="Test@123"
                passwordReset_validNewPassword2="Test@${CommonUtils.generateRandomNumber(4)}"
               break

            case "development":
                passwordReset_validUserName1 = ""
                passwordReset_validNewPassword1="Test@${CommonUtils.generateRandomNumber(4)}"
                passwordReset_invalidLengthNewPassword="Test@12"
                passwordReset_invalidCriteriaNewPassword="test1234"
                passwordReset_invalidLengthCriteriaPassword = "test123"
                passwordReset_validPassword ="Test@123"
                passwordReset_validNewPassword2="Test@${CommonUtils.generateRandomNumber(4)}"
                break

            case "production":
                passwordReset_validUserName1 = ""
                passwordReset_validNewPassword1="Test@${CommonUtils.generateRandomNumber(4)}"
                passwordReset_invalidLengthNewPassword="Test@12"
                passwordReset_invalidCriteriaNewPassword="test1234"
                passwordReset_invalidLengthCriteriaPassword = "test123"
                passwordReset_validPassword ="Test@123"
                passwordReset_validNewPassword2="Test@${CommonUtils.generateRandomNumber(4)}"
                break

            default:
                throw new RuntimeException("Cannot return data due to Unsupported environment: $env")

        }
    }
}
