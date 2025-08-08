package PageFactory


import PageObjects.*
import base.BaseTest
import org.openqa.selenium.support.PageFactory

class PageInitializer extends BaseTest {


    static HomePage homePage() {
        return PageFactory.initElements(getDriver(), HomePage.class)
    }

    static LoginPage loginPage() {
        return PageFactory.initElements(getDriver(), LoginPage.class)
    }

    static HeaderMenuPage headerMenuPage() {
        return PageFactory.initElements(getDriver(), HeaderMenuPage.class)
    }

    static MyProfilePage myProfilePage() {
        return PageFactory.initElements(getDriver(), MyProfilePage.class)
    }

    static SignUpPage signUpPage() {
        return PageFactory.initElements(getDriver(), SignUpPage.class)
    }

    static MailUserAgentPage mailUserAgentPage() {
        return PageFactory.initElements(getDriver(), MailUserAgentPage.class)
    }

    static ConfirmEmailPage confirmEmailPage() {
        return PageFactory.initElements(getDriver(), ConfirmEmailPage.class)
    }

    static UploadResumePage uploadResumePage() {
        return PageFactory.initElements(getDriver(), UploadResumePage.class)
    }

    static ResetYourPasswordPage resetYourPasswordPage() {
        return PageFactory.initElements(getDriver(), ResetYourPasswordPage.class)
    }

    static ResetPasswordPage resetPasswordPage() {
        return PageFactory.initElements(getDriver(), ResetPasswordPage.class)
    }

    static SettingsPage settingsPage() {
        return PageFactory.initElements(getDriver(), SettingsPage.class)

    }

    static ChangeMyPasswordPage changeMyPasswordPage() {
        return PageFactory.initElements(getDriver(), ChangeMyPasswordPage.class)

    }

}