package Scripts

import PageFactory.PageInitializer

import configutils.Data_Provider
import configutils.RetryAnalyzer
import org.testng.annotations.Test
import utils.CommonUtils



class SignUpTest extends PageInitializer {

   @Test(description ="Verify new can signup and complete profile successfully",retryAnalyzer = RetryAnalyzer,
          dataProvider = "ValidSignUpCredential",dataProviderClass = Data_Provider.class)
     void validCredentialsSignUp(String email, String password){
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
        uploadResumePage().uploadResume()
        uploadResumePage().addProfileInfo()
        uploadResumePage().setVisibilityHidden()
        uploadResumePage().skipJobPreference()
        uploadResumePage().skipAlertPreference()
        headerMenuPage().clickFindJobs()
        headerMenuPage().clickMyProfile()
        myProfilePage().verifyEmailInContactInfo(email)
        headerMenuPage().clickLogout()

    }

   @Test(description ="Verify new email account cannot be created using email already in use",
   dataProvider = "invalidSignUpCredential",dataProviderClass = Data_Provider.class)
   void invalidCredentialsSignUp(String usedEmail, String validPassword,String invalidPassword){
      homePage().clickSignUp()
      signUpPage().verifySignUpPage()
      signUpPage().enterEmail(usedEmail)
      signUpPage().enterPassword(invalidPassword)
      signUpPage().verifyInvalidPasswordCriteriaValidation()
      signUpPage().verifyInvalidPasswordLengthValidation()
      signUpPage().enterPassword(validPassword)
      signUpPage().clickCreateAccount()
      signUpPage().verifyInvalidEmailAlert()

   }


}
