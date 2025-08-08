package PageObjects

import org.openqa.selenium.WebElement
import org.openqa.selenium.support.FindBy
import org.testng.Assert
import utils.CommonUtils
import utils.WaitUtils

class SignUpPage {

    @FindBy(xpath="//*[text()='Create An Account']")
    private WebElement sign_up_page_heading

    @FindBy(xpath="//*[@placeholder='Enter email address']")
    private WebElement email_field

    @FindBy(xpath="//*[@placeholder='Enter password']")
    private WebElement password_field

    @FindBy(xpath="//*[contains(text(),'Create Account')]")
    private WebElement CreateAccount_btn

    @FindBy(xpath="//*[@role='alert']")
    private WebElement used_email_alert

    @FindBy(xpath="//*[contains(@class,'bi-x-circle-fill')]/following-sibling::*[text()='Password must contain 3 of the following types of characters: lower and upper case letters (a-z, A-Z), numbers and special characters (!@#\$%^&*)']")
    private WebElement invalid_password_criteria_validation

    @FindBy(xpath="//*[@class='bi bi-x-circle-fill validation-icon']/following-sibling::*[text()='Password must be at least 8 characters in length']")
     private WebElement invalid_password_length_validation
void verifySignUpPage(){
    boolean isDisplayed= false
    try{
        if(sign_up_page_heading.isDisplayed()){
            isDisplayed = true
        }
}
catch (Exception e ){
println(e.message)
}
    Assert.assertTrue(isDisplayed,"SignUp page is not displayed")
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

    void clickCreateAccount(){
        CommonUtils.scrollTOPageBottom()
        CreateAccount_btn.click()

    }

    void verifyInvalidEmailAlert(){
        boolean isDisplayed = false
        try {
            if(used_email_alert.getText()=="Error: We're sorry, but we can't create an account for that email address at this time. If you already have an account, you can login or retrieve your password here") {
                isDisplayed =true
            }
        }
        catch(Exception e){
            println(e.message)
        }
        Assert.assertTrue(isDisplayed,"Invalid email alert is not displayed on Sign up page")

    }

    void verifyInvalidPasswordCriteriaValidation(){
        boolean isDisplayed = false
        try {
            isDisplayed = invalid_password_criteria_validation.isDisplayed()
        }
        catch(Exception e){
            println(e.message)
        }
        Assert.assertTrue(isDisplayed,"Invalid password criteria validation is not displayed on sign up page")
    }

    void verifyInvalidPasswordLengthValidation(){
        boolean isDisplayed = false
        try {
            isDisplayed = invalid_password_length_validation.isDisplayed()
        }
        catch(Exception e){
            println(e.message)
        }
        Assert.assertTrue(isDisplayed,"Invalid Password length validation is not displayed")
    }


}
