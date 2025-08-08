package PageObjects

import org.openqa.selenium.WebElement
import org.openqa.selenium.support.FindBy
import org.testng.Assert
import utils.WaitUtils

class ResetPasswordPage {

    @FindBy(xpath="//*[text()='Reset Password']")
    private WebElement page_title

    @FindBy(xpath="//*[@placeholder='Enter new password']")
    private WebElement password_field

    @FindBy(xpath="//*[@placeholder='Confirm new password']")
    private WebElement confirm_password_field

    @FindBy(xpath="//*[contains(@class,'bi-check-circle-fill')]/following-sibling::*[text()='Password must be at least 8 characters in length']")
    private WebElement correct_password_length_validation

    @FindBy(xpath="//*[contains(@class,'bi-x-circle-fill')]/following-sibling::*[text()='Password must be at least 8 characters in length']")
    private WebElement incorrect_password_length_validation

    @FindBy(xpath="//*[contains(@class,'bi-check-circle-fill')]/following-sibling::*[text()='Password must contain 3 of the following types of characters: lower and upper case letters (a-z, A-Z), numbers and special characters (!@#\$%^&*)']")
    private WebElement valid_password_criteria_validation

    @FindBy(xpath="//*[contains(@class,'bi-x-circle-fill')]/following-sibling::*[text()='Password must contain 3 of the following types of characters: lower and upper case letters (a-z, A-Z), numbers and special characters (!@#\$%^&*)']")
    private WebElement invalid_password_criteria_validation

    @FindBy(xpath="//*[contains(@class,'bi-check-circle-fill')]/following-sibling::*[text()='Passwords are matching']")
    private WebElement correct_passwords_matching_validation

    @FindBy(xpath="//*[contains(@class,'bi-x-circle-fill')]/following-sibling::*[text()='Passwords are matching']")
    private WebElement incorrect_passwords_matching_validation

    @FindBy(xpath="//*[@type='submit' and text()='Reset Password']")
    private WebElement Reset_Password_btn

    @FindBy(xpath="//*[contains(@class,'bi-check-circle')]/following-sibling::*[text()='Your password has been reset successfully.']")
    private WebElement password_reset_success_msg

    @FindBy(xpath="//h1[text()='Reset Password']/following-sibling::p")
    private WebElement user_email_display

    void verifyResetPasswordPage(){
        boolean  isDisplayed= false
        try{
            isDisplayed = page_title.isDisplayed()
        }
        catch (Exception e ){
            println(e.message)
        }
        Assert.assertTrue(isDisplayed,"Reset Password page is not displayed")
    }

    void enterPassword(String password){
        password_field.click()
        password_field.clear()
        password_field.sendKeys(password)
    }

    void enterConfirmPassword(String password){
        confirm_password_field.click()
        confirm_password_field.clear()
        confirm_password_field.sendKeys(password)
    }

    void clickResetPasswordButton(){
        Reset_Password_btn.click()
    }

    void verifyCorrectPasswordLengthValidation(){
       boolean isDisplayed = false
        try {
         isDisplayed = correct_password_length_validation.isDisplayed()
        }
        catch(Exception e){
            println(e.message)
        }
        Assert.assertTrue(isDisplayed,"Correct password length validation is not displayed ")
    }

    void verifyIncorrectPasswordLengthValidation(){
        boolean isDisplayed = false
        try {
            isDisplayed = incorrect_password_length_validation.isDisplayed()
        }
        catch(Exception e){
            println(e.message)
        }
        Assert.assertTrue(isDisplayed,"Incorrect password length validation is not displayed ")
    }

    void verifyValidPasswordCriteriaValidation(){
        boolean isDisplayed = false
        try {
            isDisplayed = valid_password_criteria_validation.isDisplayed()
        }
        catch(Exception e){
            println(e.message)
        }
        Assert.assertTrue(isDisplayed,"Valid password criteria validation is not displayed ")
    }

    void verifyInvalidPasswordCriteriaValidation(){
        boolean isDisplayed = false
        try {
            isDisplayed = invalid_password_criteria_validation.isDisplayed()
        }
        catch(Exception e){
            println(e.message)
        }
        Assert.assertTrue(isDisplayed,"Invalid password criteria validation is not displayed on password reset page")
    }

    void verifyCorrectPasswordMatchingValidation(){
        boolean isDisplayed = false
        try {
            isDisplayed = correct_passwords_matching_validation.isDisplayed()
        }
        catch(Exception e){
            println(e.message)
        }
        Assert.assertTrue(isDisplayed,"Correct password matching validation is not displayed ")
    }

    void verifyIncorrectPasswordMatchingValidation(){
        boolean isDisplayed = false
        try {
            isDisplayed = incorrect_passwords_matching_validation.isDisplayed()
        }
        catch(Exception e){
            println(e.message)
        }
        Assert.assertTrue(isDisplayed,"Incorrect password matching validation is not displayed ")
    }

    void verifyPasswordResetSuccessMessage(){
        boolean isDisplayed = false
        try {
            isDisplayed = password_reset_success_msg.isDisplayed()
        }
        catch(Exception e){
            println(e.message)
        }
        Assert.assertTrue(isDisplayed,"Password reset success message is not displayed")
    }

    void verifyUserEmailDisplayed(String email){
        boolean isDisplayed = false
        String email_final =email.toLowerCase()
        try {
           if(user_email_display.getText() == "Enter a new password for " + email_final){
               isDisplayed =true

           }
        }
        catch(Exception e){
            println(e.message)
        }
        Assert.assertTrue(isDisplayed,"User email is not displayed correctly on password reset page")

    }
}

