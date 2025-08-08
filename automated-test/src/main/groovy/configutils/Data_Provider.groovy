package configutils


import testdata.LoginUser
import testdata.ResetAndChangePassword
import testdata.SignUpUser
import org.testng.annotations.DataProvider

class Data_Provider {
    @DataProvider(name="firstValidLoginCredential")
    static Object[][] firstValidLoginCredential() {
        return [
                [LoginUser.validCredential_username1, LoginUser.validCredential_password1]
        ] as Object[][]
    }

    @DataProvider(name="secondValidLoginCredential")
    static Object[][] secondValidLoginCredential() {
        return [
                [LoginUser.validCredential_username2, LoginUser.validCredential_password2]
        ] as Object[][]
    }

    @DataProvider(name="invalidLoginCredentials")
    static Object[][] invalidLoginCredentials(){
        return [
                [LoginUser.validCredential_username1, LoginUser.inCompleteUserName,LoginUser.invalidUserName2,LoginUser.validCredential_password1,LoginUser.invalidPassword1]
        ] as Object[][]
    }

    @DataProvider(name="invalidPasswordLoginCredential")
    static Object[][] invalidPasswordLoginCredential(){
        return [
                [LoginUser.invalidPassword_username, LoginUser.invalidPassword_password]
        ] as Object[][]
    }



    @DataProvider(name="ValidSignUpCredential")
    static Object[][] ValidSignUpCredential(){
        return [
                [SignUpUser.validUserName, SignUpUser.validPassword]
        ] as Object[][]

    }
    @DataProvider(name="invalidSignUpCredential")
    static Object[][] invalidSignUpCredential(){
        return [
                [SignUpUser.usedUserName_userName, SignUpUser.usedUserName_password,SignUpUser.invalidPassword_password]
        ] as Object[][]

    }
    @DataProvider(name="invalidPasswordSignUPCredentials")
    static Object[][] invalidPasswordCredentials(){
        return [
                [SignUpUser.invalidPassword_username, SignUpUser.invalidPassword_password]
        ] as Object[][]

    }
    @DataProvider(name="validPasswordReset")
    static Object[][] validPasswordReset(){
        return [
                [ResetAndChangePassword.passwordReset_validUserName1, ResetAndChangePassword.passwordReset_validNewPassword1]
        ] as Object[][]
    }

    @DataProvider(name="invalidPasswordReset")
    static Object[][] invalidPasswordReset(){

        return [
                [ ResetAndChangePassword.passwordReset_validUserName1,ResetAndChangePassword.passwordReset_invalidLengthNewPassword ,
                  ResetAndChangePassword.passwordReset_invalidCriteriaNewPassword,ResetAndChangePassword.passwordReset_validNewPassword1, ResetAndChangePassword.passwordReset_validNewPassword2 ]
        ] as Object[][]
    }

    @DataProvider(name="validPasswordChange")
    static Object[][] validPasswordChange(){
        return [
                [ SignUpUser.validUserName, SignUpUser.validPassword,ResetAndChangePassword.passwordReset_validNewPassword1,
                  ]
        ] as Object[][]
    }

    @DataProvider(name="invalidPasswordChange")
    static Object[][] invalidPasswordChange(){
        return [
                [ SignUpUser.validUserName, SignUpUser.validPassword,ResetAndChangePassword.passwordReset_validPassword,
                        ResetAndChangePassword.passwordReset_validNewPassword1,ResetAndChangePassword.passwordReset_invalidLengthCriteriaPassword
                ]
        ] as Object[][]
    }

}
