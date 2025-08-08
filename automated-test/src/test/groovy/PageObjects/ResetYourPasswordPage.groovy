package PageObjects

import org.openqa.selenium.WebElement
import org.openqa.selenium.support.FindBy
import org.testng.Assert
import utils.CommonUtils

class ResetYourPasswordPage {

    @FindBy(xpath="//*[text()='Reset Your Password']")
    private WebElement page_title

    @FindBy(id="Input_Email")
    private WebElement email_field

    @FindBy(xpath="//*[text()='Send reset instructions']")
    private WebElement Send_reset_instruction_btn




    void verifyResetYourPasswordPage(){
        boolean isDisplayed=false
        try{
            if (page_title.isDisplayed()){
                isDisplayed =true
            }
        }
        catch(Exception e){
          println(e.message)
        }
        Assert.assertTrue(isDisplayed,"Reset Your Password page is not displayed")
    }

    void enterEmail(String email){
        email_field.click()
        email_field.clear()
        email_field.sendKeys(email)
    }

    void clickSendResetInstruction(){
        CommonUtils.scrollTOPageBottom()
        Send_reset_instruction_btn.click()
    }
}
