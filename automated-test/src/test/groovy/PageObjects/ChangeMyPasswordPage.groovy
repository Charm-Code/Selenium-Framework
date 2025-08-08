package PageObjects

import org.openqa.selenium.WebElement
import org.openqa.selenium.support.FindBy
import org.testng.Assert

class ChangeMyPasswordPage{

    @FindBy(xpath="//h1[text()='Change my password']")
    private WebElement page_title

    @FindBy(xpath="//*[@id='Input_OldPassword']")
    private WebElement Current_Password_field

    @FindBy(xpath = "//*[@id='Input_NewPassword']")
    private WebElement New_Password_field

    @FindBy(xpath = "//*[@id='Input_ConfirmPassword']")
    private WebElement Confirm_New_Password_field

    @FindBy(xpath="//*[@id='change-password-form']/*[@form='change-password-form' and @type='submit']")
    private WebElement primary_Save_Changes_btn

    @FindBy(xpath="//*[@class='bi bi-x-circle-fill validation-icon']/following-sibling::*[text()='Password must contain 3 of the following types of characters: lower and upper case letters (a-z, A-Z), numbers and special characters (!@#\$%^&*)']")
    private WebElement invalid_password_criteria_validation

    @FindBy(xpath="//*[@class='bi bi-x-circle-fill validation-icon']/following-sibling::*[text()='Password must be at least 8 characters in length']")
    private WebElement invalid_password_length_validation

    @FindBy(xpath="//*[@class='bi validation-icon bi-x-circle-fill']/following-sibling::*[text()='New password must be different from the current password']")
    private WebElement new_password_different_validation

    @FindBy(xpath="//*[@class='bi validation-icon bi-x-circle-fill']/following-sibling::*[text()='Passwords are matching']")
    private WebElement password_match_validation

    @FindBy(xpath=" //*[@id='Input_ConfirmPassword-error' and text()='The new password and confirmation password do not match']")
    private WebElement confirm_password_error_validation

    @FindBy(xpath=" //*[@id='lnkResetPassword' and text()='Reset your password']")
    private WebElement Reset_Your_Password_link






    void verifyChangeMyPasswordPage(){
        boolean isDisplayed= false
        try{
            isDisplayed=page_title.isDisplayed()
        }
        catch(Exception e ){
            println(e.message)
        }
        Assert.assertTrue(isDisplayed,"Change my password page is not displayed.")
    }

    void enterCurrentPassword(String currentPassword){
        Current_Password_field.click()
        Current_Password_field.clear()
        Current_Password_field.sendKeys(currentPassword)
            }

    void enterNewPassword(String newPassword){
        New_Password_field.click()
        New_Password_field.clear()
        New_Password_field.sendKeys(newPassword)
    }

    void enterConfirmNewPassword(String newPassword){
        Confirm_New_Password_field.click()
        Confirm_New_Password_field.clear()
        Confirm_New_Password_field.sendKeys(newPassword)
    }

    void clickPrimarySaveChanges(){
        primary_Save_Changes_btn.click()
    }

    void verifyIncorrectPasswordLengthValidation(){
        boolean isDisplayed= false
        try{
            isDisplayed=invalid_password_length_validation.isDisplayed()
        }
        catch(Exception e ){
            println(e.message)
        }
        Assert.assertTrue(isDisplayed,"Invalid password length validation error is not displayed on Change my password page.")
    }

    void verifyIncorrectPasswordCriteriaValidation(){
        boolean isDisplayed= false
        try{
            isDisplayed=invalid_password_criteria_validation.isDisplayed()
        }
        catch(Exception e ){
            println(e.message)
        }
        Assert.assertTrue(isDisplayed,"Invalid password criteria validation error is not displayed on Change my password page.")
    }

    void verifyNewPasswordSameValidation(){
        boolean isDisplayed= false
        try{
            isDisplayed=new_password_different_validation.isDisplayed()
        }
        catch(Exception e ){
            println(e.message)
        }
        Assert.assertTrue(isDisplayed,"New Password should be different from current password validation error is not displayed on Change my password page.")
    }

    void verifyConfirmPasswordMismatchError(){
        boolean isDisplayed= false
        try{
            isDisplayed=confirm_password_error_validation.isDisplayed()
        }
        catch(Exception e ){
            println(e.message)
        }
        Assert.assertTrue(isDisplayed,"The new password and Confirm password do not match validation error is not displayed on Change my password page.")
    }

    void verifyPasswordMismatchValidation(){
        boolean isDisplayed= false
        try{
            isDisplayed=password_match_validation.isDisplayed()
        }
        catch(Exception e ){
            println(e.message)
        }
        Assert.assertTrue(isDisplayed,"Passwords are matching validation error is not displayed on Change my password page.")
    }
void clickResetYourPasswordLink(){
    
}

}