package PageObjects

import org.openqa.selenium.WebElement
import org.openqa.selenium.support.FindBy
import org.testng.Assert

class MyProfilePage {

    @FindBy(xpath="//*[@data-testid='profile-contact-detail-email']")
    private WebElement contact_information_email


    void verifyEmailInContactInfo(String email){
        Assert.assertEquals(contact_information_email.getText(),email,"Email in contact information on My Profile page is not as expected.")
    }
}
