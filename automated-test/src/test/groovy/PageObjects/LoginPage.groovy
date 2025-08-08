package PageObjects

import utils.CommonUtils
import utils.WaitUtils
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.FindBy
import org.testng.Assert

class LoginPage  {
    @FindBy(xpath="//*[@placeholder='Enter email address']")
    private WebElement email_field

    @FindBy(xpath="//*[@placeholder='Enter password']")
    private WebElement password_field

    @FindBy(xpath="//*[text()='Log In']")
    private WebElement login_btn

    @FindBy(xpath="//*[text()='Please Log In']")
    private WebElement login_page_heading

    @FindBy(id="forgot-password")
    private WebElement Forgot_Password_link

    @FindBy(xpath="//*[@id='Input_Email-error' and text()='Please enter a valid email address']")
    private WebElement invalid_email_error

    @FindBy(xpath="//*[@role='alert']")
    private WebElement invalid_credential_error


     void verifyLoginPage(){
        boolean isDisplayed= false
         try{
            if(login_page_heading.isDisplayed()){
                isDisplayed =true;
            }
        }
        catch(Exception e){
            print(e.message)
        }
        Assert.assertTrue(isDisplayed,"Login page is not displayed")
    }

     void enterEmail(String email){
        email_field.click()
        email_field.clear()
        email_field.sendKeys(email)

    }

     void enterPassword(String password){
        password_field.click()
        password_field.clear()
        password_field.sendKeys(password)
    }

     void clickLogIn(){
        login_btn.click()
    }

    void clickForgotPassword(){
        CommonUtils.scrollTOPageBottom()
        Forgot_Password_link.click()
    }

    void verifyInvalidCredentialError(){
        boolean isDisplayed = false
        println(invalid_credential_error.getText())
        try {
            if(invalid_credential_error.getText()=="Error: Invalid username or password"){
               isDisplayed=true
            }
        }
        catch(Exception e){
            println(e.message)
        }
        Assert.assertTrue(isDisplayed, "Invalid credential error is not displayed on login page")
    }

    void verifyInvalidEmailValidation(){
        boolean isDisplayed= false
        try{
            isDisplayed = invalid_email_error.isDisplayed()
        }
        catch(Exception e){
            println(e.message)
        }
        Assert.assertTrue(isDisplayed,"Invalid email validation is not displayed on login page")
    }

}





