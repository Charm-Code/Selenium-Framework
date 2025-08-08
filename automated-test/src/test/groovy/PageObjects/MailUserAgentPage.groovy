package PageObjects
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.FindBy
import org.openqa.selenium.support.ui.Select
import utils.CommonUtils
import utils.WaitUtils



class MailUserAgentPage {

    enum MailUserAgentSubfolder{
        Received ,
        Sent
    }

    @FindBy(id = "email")
    private WebElement email_field

    @FindBy(xpath="//*[text()='Search for emails']")
    private WebElement Search_for_emails_btn

    @FindBy(xpath="//tr[@scope='row'][1]/td[4]/a")
    private WebElement first_row_View_btn

    @FindBy(xpath="/html/body/div/div[1]/div/div/table/tbody/tr/td/table/tbody/tr/td/table/tbody/tr[3]/td/table/tbody/tr/td/table/tbody/tr/td/table/tbody/tr[3]/td/p/strong/span")
    private WebElement verification_code

    @FindBy(xpath = "//*[contains(@href,'https://identity.nxtpreprod.monster.com/oneiam/Account/ResetPassword?')]")
    private WebElement password_reset_link

    @FindBy(xpath="//*[@id='folder']")
    private WebElement subfolder_dropdown

   String received_option_value = "RECEIVED"
    String sent_option_value = "SENT"


    void enterEmail(String email){
        email_field.click()
        email_field.clear()
        email_field.sendKeys(email)
    }

    void selectSubfolder(MailUserAgentSubfolder mailUserAgentSubfolder){

        if(mailUserAgentSubfolder == MailUserAgentSubfolder.Sent){
            CommonUtils.selectElementByValue(subfolder_dropdown,sent_option_value)
        }
        else if(mailUserAgentSubfolder==MailUserAgentSubfolder.Received){
            CommonUtils.selectElementByValue(subfolder_dropdown,received_option_value)
        }

    }

    void clickView(){
        first_row_View_btn.click()
    }

  String fetchVerificationCode(String email){
      enterEmail(email)
      selectSubfolder(MailUserAgentSubfolder.Received)
      WaitUtils.waitPlease(10)
      Search_for_emails_btn.click()
      try {
          first_row_View_btn.click()
      }
      catch (Exception e){
          println(e.message)
          WaitUtils.waitUntilElementVisible(first_row_View_btn,10)
          first_row_View_btn.click()
      }
      CommonUtils.switchToTab("Mail User Agent")
      String verificationCode = verification_code.getText().trim()
      return verificationCode

  }

void clickPasswordResetLink(String email){
    enterEmail(email)
    selectSubfolder(MailUserAgentSubfolder.Received)
    Search_for_emails_btn.click()
    try {
        first_row_View_btn.click()
    }
    catch (Exception e){
        println(e.message)
        WaitUtils.waitUntilElementVisible(first_row_View_btn,10)
        first_row_View_btn.click()
    }
    CommonUtils.switchToTab("Mail User Agent")
    CommonUtils.jsClick(password_reset_link)

}

void getValue(){
    Select select = new Select(subfolder_dropdown)
    List<WebElement> options = select.getOptions()
    for (WebElement option : options) {
        System.out.println(option.getDomAttribute("value"));
    }

}




}
