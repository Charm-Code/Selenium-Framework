package Scripts

import PageFactory.PageInitializer
import configutils.Data_Provider
import configutils.RetryAnalyzer
import org.openqa.selenium.interactions.Actions
import org.testng.annotations.Test
import utils.CommonUtils


class PasswordReset extends PageInitializer {

    @Test(description="Verify user can reset password successfully using valid and criteria matching new password",
    retryAnalyzer = RetryAnalyzer,dataProvider = "validPasswordReset", dataProviderClass = Data_Provider.class)
    void validPasswordReset(String email, String newPassword){
        homePage().clickLogIn()
        loginPage().clickForgotPassword()
        resetYourPasswordPage().verifyResetYourPasswordPage()
        resetYourPasswordPage().enterEmail(email)
        resetYourPasswordPage().clickSendResetInstruction()
        loginPage().verifyLoginPage()
        CommonUtils.getMailUserAgentInNewTab()
        mailUserAgentPage().clickPasswordResetLink(email)
        resetPasswordPage().verifyResetPasswordPage()
        resetPasswordPage().verifyUserEmailDisplayed(email)
        resetPasswordPage().enterPassword(newPassword)
        resetPasswordPage().enterConfirmPassword(newPassword)
        resetPasswordPage().clickResetPasswordButton()
        resetPasswordPage().verifyPasswordResetSuccessMessage()
        CommonUtils.switchToTab("Candidate Login - OneIAM")
        loginPage().enterEmail(email)
        loginPage().enterPassword(newPassword)
        loginPage().clickLogIn()
        headerMenuPage().closeWelcomePopUp()
        headerMenuPage().clickMyProfile()
        myProfilePage().verifyEmailInContactInfo(email)
        headerMenuPage().clickLogout()
        homePage().verifyHomePage()


    }
@Test(description = "Verify password cannot be done using invalid password",retryAnalyzer = RetryAnalyzer,
dataProvider = "invalidPasswordReset",dataProviderClass = Data_Provider.class)
    void invalidPasswordReset(String email, String invalidLengthPassword, String invalidCriteriaPassword, String validPassword1, String validPassword2){
    homePage().clickLogIn()
    loginPage().clickForgotPassword()
    resetYourPasswordPage().verifyResetYourPasswordPage()
    resetYourPasswordPage().enterEmail(email)
    resetYourPasswordPage().clickSendResetInstruction()
    CommonUtils.getMailUserAgentInNewTab()
    mailUserAgentPage().clickPasswordResetLink(email)
    resetPasswordPage().verifyResetPasswordPage()
    resetPasswordPage().enterPassword(invalidLengthPassword)
    resetPasswordPage().verifyIncorrectPasswordLengthValidation()
    resetPasswordPage().enterPassword(invalidCriteriaPassword)
    resetPasswordPage().verifyInvalidPasswordCriteriaValidation()
    resetPasswordPage().enterConfirmPassword(invalidCriteriaPassword)
    resetPasswordPage().verifyCorrectPasswordMatchingValidation()
    resetPasswordPage().clickResetPasswordButton()
    resetPasswordPage().verifyResetPasswordPage()
    resetPasswordPage().enterPassword(validPassword1)
    resetPasswordPage().enterConfirmPassword(validPassword2)
    resetPasswordPage().verifyIncorrectPasswordMatchingValidation()
    resetPasswordPage().clickResetPasswordButton()
    resetPasswordPage().verifyResetPasswordPage()
    resetPasswordPage().enterPassword(validPassword1)
    resetPasswordPage().enterConfirmPassword(validPassword1)
    resetPasswordPage().verifyCorrectPasswordLengthValidation()
    resetPasswordPage().verifyValidPasswordCriteriaValidation()
    resetPasswordPage().verifyCorrectPasswordMatchingValidation()
    }

    @Test(description="Verify user can change password through Settings using valid current and new password and verify all validation errors are displayed",
    dataProvider = "validPasswordChange", dataProviderClass = Data_Provider.class )
    void validCredentialPasswordChange(String email,String password, String newPassword){
        homePage().clickSignUp()
        signUpPage().verifySignUpPage()
        signUpPage().enterEmail(email)
        signUpPage().enterPassword(password)
        signUpPage().clickCreateAccount()
        CommonUtils.getMailUserAgentInNewTab()
        String verificationCode = mailUserAgentPage().fetchVerificationCode(email)
        CommonUtils.switchToTab("Confirm Your Email | Monster.com")
        confirmEmailPage().enterVerificationCode(verificationCode)
        confirmEmailPage().clickConfirmMyEmail()
        uploadResumePage().clickResumeUploadClose()
        headerMenuPage().clickFindJobs()
        headerMenuPage().clickSettings()
        settingsPage().clickManageAccounts()
        settingsPage().clickChangePassword()
        changeMyPasswordPage().verifyChangeMyPasswordPage()
        changeMyPasswordPage().enterCurrentPassword(password)
        changeMyPasswordPage().enterNewPassword(newPassword)
        changeMyPasswordPage().enterConfirmNewPassword(newPassword)
        changeMyPasswordPage().clickPrimarySaveChanges()
        headerMenuPage().clickLogout()
        homePage().verifyHomePage()
        homePage().clickLogIn()
        loginPage().enterEmail(email)
        loginPage().enterPassword(newPassword)
        loginPage().clickLogIn()
        uploadResumePage().clickResumeUploadClose()
        headerMenuPage().clickLogout()
        homePage().verifyHomePage()


    }

    @Test(description="Verify user cannot change password using invalid current password or invalid new password",
            dataProvider = "invalidPasswordChange", dataProviderClass = Data_Provider.class)
    void invalidCredentialPasswordChange(String email, String password, String invalidCurrentPassword,String validNewPassword, String invalidNewPassword){
        homePage().clickSignUp()
        signUpPage().verifySignUpPage()
        signUpPage().enterEmail(email)
        signUpPage().enterPassword(password)
        signUpPage().clickCreateAccount()
        CommonUtils.getMailUserAgentInNewTab()
        String verificationCode = mailUserAgentPage().fetchVerificationCode(email)
        CommonUtils.switchToTab("Confirm Your Email | Monster.com")
        confirmEmailPage().enterVerificationCode(verificationCode)
        confirmEmailPage().clickConfirmMyEmail()
        uploadResumePage().clickResumeUploadClose()
        headerMenuPage().clickFindJobs()
        headerMenuPage().clickSettings()
        settingsPage().clickManageAccounts()
        settingsPage().clickChangePassword()
        changeMyPasswordPage().verifyChangeMyPasswordPage()
        changeMyPasswordPage().enterCurrentPassword(password)
        changeMyPasswordPage().enterNewPassword(invalidNewPassword)
        changeMyPasswordPage().verifyIncorrectPasswordLengthValidation()
        changeMyPasswordPage().verifyIncorrectPasswordCriteriaValidation()
        changeMyPasswordPage().enterNewPassword(password)
        changeMyPasswordPage().verifyNewPasswordSameValidation()
        changeMyPasswordPage().enterConfirmNewPassword(invalidNewPassword)
        changeMyPasswordPage().verifyConfirmPasswordMismatchError()
        changeMyPasswordPage().verifyPasswordMismatchValidation()
        changeMyPasswordPage().enterCurrentPassword(invalidCurrentPassword)
        changeMyPasswordPage().enterNewPassword(validNewPassword)
        changeMyPasswordPage().enterConfirmNewPassword(validNewPassword)
        changeMyPasswordPage()clickPrimarySaveChanges()
        changeMyPasswordPage().verifyChangeMyPasswordPage()
        changeMyPasswordPage().enterCurrentPassword(password)
        changeMyPasswordPage().enterCurrentPassword(password)
        changeMyPasswordPage().enterNewPassword(password)
        changeMyPasswordPage().enterConfirmNewPassword(password)
        changeMyPasswordPage().clickPrimarySaveChanges()
        changeMyPasswordPage().verifyChangeMyPasswordPage()

    }


}
