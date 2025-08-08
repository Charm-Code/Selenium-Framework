package PageObjects

import org.openqa.selenium.WebElement
import org.openqa.selenium.support.FindBy
import utils.CommonUtils
import utils.WaitUtils

class ConfirmEmailPage {

    @FindBy(id="verificationCode")
    private WebElement verification_code_field

    @FindBy(xpath="//*[text()='Confirm My Email']")
    private WebElement confirm_my_email_btn


void enterVerificationCode(String verificationCode) {
    CommonUtils.scrollTOPageBottom()
    verification_code_field.click()
    verification_code_field.clear()
    verification_code_field.sendKeys(verificationCode)
}
void clickConfirmMyEmail(){
confirm_my_email_btn.click()
    WaitUtils.waitUntilPageLoaded()
    }
}