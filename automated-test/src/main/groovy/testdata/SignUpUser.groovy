package testdata

import configutils.ConfigReader
import utils.CommonUtils
import utils.DateAndTimeUtils

class SignUpUser {

    static String validUserName
    static String validPassword

    static String usedUserName_userName
    static String usedUserName_password

    static String invalidPassword_username
    static String invalidPassword_password

    static  {
        switch (ConfigReader.get("environment")?.toLowerCase()) {
            case "pre-production":
                validUserName= "${DateAndTimeUtils.getTimeMillis()}@ses.nxtpreprod.monster.com"
                validPassword="Test@123"

                usedUserName_userName="artemisQA1@ses.nxtpreprod.monster.com"
                usedUserName_password="Test@123"

                invalidPassword_password="test123"

                break

            case "development":
                validUserName= "${DateAndTimeUtils.getTimeMillis()}@ses.nxtdev.monster.com"
                validPassword="Test@123"

                usedUserName_userName="artemisDEV1@ses.nxtdev.monster.com"
                usedUserName_password="Test@123"

                invalidPassword_password="Test123"
                break
            case "production":
                validUserName= "${DateAndTimeUtils.getTimeMillis()}@ses.nxtpreprod.monster.com"
                validPassword="Test@123"

                usedUserName_userName="artemisPRD1@ses.nxtpreprod.monster.com"
                usedUserName_password="Test@123"

                invalidPassword_password="Test123"
                 break
            default: throw new RuntimeException("cannot return SingUpUser because of unsupported environment")
        }
    }
}
