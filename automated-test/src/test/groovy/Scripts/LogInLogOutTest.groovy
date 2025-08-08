package Scripts

import PageFactory.PageInitializer
import configutils.Data_Provider
import configutils.RetryAnalyzer
import org.testng.annotations.Test
import utils.CommonUtils
import org.testng.annotations.Parameters;


class LogInLogOutTest extends PageInitializer  {


    @Test(description = "Verifying user can login and logout successfully with valid email and password",
            retryAnalyzer= RetryAnalyzer, dataProvider="firstValidLoginCredential", dataProviderClass = Data_Provider.class)

      void validCredentialLogInLogOut(String email, String password){
        homePage().clickLogIn()
        loginPage().verifyLoginPage()
        loginPage().enterEmail(email)
        loginPage().enterPassword(password)
        loginPage().clickLogIn()
        headerMenuPage().verifyDashboardTabSelected()
        headerMenuPage().clickProfileButton()
        myProfilePage().verifyEmailInContactInfo(email)
        headerMenuPage().clickLogout()
        homePage().verifyHomePage()

   }

    @Test(dataProvider = "invalidLoginCredentials",dataProviderClass = Data_Provider.class)
void invalidCredentialLogin(String validEmail, String inCompleteEmail,String invalidEmail, String validPassword, String invalidPassword){
        homePage().clickLogIn()
        loginPage().verifyLoginPage()
        loginPage().enterEmail(inCompleteEmail)
        loginPage().verifyInvalidEmailValidation()
        loginPage().enterEmail(invalidEmail)
        loginPage().enterPassword(validPassword)
        loginPage().clickLogIn()
        loginPage().verifyInvalidCredentialError()
        CommonUtils.refreshPage()
        loginPage().enterEmail(validEmail)
        loginPage().enterPassword(invalidPassword)
        loginPage().clickLogIn()
        loginPage().verifyInvalidCredentialError()

}

    }


