package PageObjects

import org.openqa.selenium.WebElement
import org.openqa.selenium.support.FindBy
import utils.CommonUtils
import utils.WaitUtils

class UploadResumePage {
    @FindBy(xpath="//*[@data-testid='file-drop-zone-input']")
    private WebElement upload_my_resume_btn

    @FindBy(xpath="//*[@data-testid='onboarding-use-this-document-button']")
    private WebElement upload_this_document_btn

    @FindBy(xpath="//*[@data-testid='work-authorization-true-option']")
    private WebElement work_authorization_yes_radio_btn

    @FindBy(xpath="//*[@data-testid='work-authorization-false-option']")
    private WebElement work_authorization_No_radio_btn

    @FindBy(xpath="//*[@data-testid='onboarding-submit-button']")
    private WebElement submit_btn

    @FindBy(xpath="//*[@data-testid='visibility-status-16000-option']")
    private WebElement visibility_status_visible

    @FindBy(xpath="//*[@data-testid='visibility-status-16001-option']")
    private WebElement visibility_status_private

    @FindBy(xpath="//*[@data-testid='visibility-status-16002-option']")
    private WebElement visibility_status_hidden

    @FindBy(xpath="//*[@data-testid='skip-button']")
    private WebElement skip_for_now_btn

    @FindBy(xpath = "//*[@data-testid='close-resume-step-iconbutton']")
    private WebElement resume_upload_close_btn

    void uploadResume(){
    upload_my_resume_btn.sendKeys(CommonUtils.getTestResourceAbsolutePath("resume/Accounting Project Coordinator_Dianne Houston.docx"))
        upload_this_document_btn.click()
}

    void clickWorkAuthorizationYes(){
        WaitUtils.waitUntilElementVisible(work_authorization_yes_radio_btn,15)
        work_authorization_yes_radio_btn.click()
    }

   void clickWorkAuthorizationNo(){
       WaitUtils.waitUntilElementVisible(work_authorization_No_radio_btn,30)
       work_authorization_No_radio_btn.click()
    }

   void addProfileInfo(){
       clickWorkAuthorizationNo()
       submit_btn.click()
   }

    void setVisibilityHidden(){
        WaitUtils.waitUntilElementVisible(visibility_status_hidden,30)
        visibility_status_hidden.click()
        submit_btn.click()
    }

    void setVisibilityPrivate(){
        WaitUtils.waitUntilElementVisible(visibility_status_private,30)
         visibility_status_private.click()
        submit_btn.click()
    }

    void SetVisibilityVisible(){
        WaitUtils.waitUntilElementVisible(visibility_status_visible,30)
       visibility_status_visible.click()
        submit_btn.click()
    }

    void skipJobPreference(){
        WaitUtils.waitUntilElementVisible(skip_for_now_btn,30)
        skip_for_now_btn.click()
    }

    void skipAlertPreference(){
        WaitUtils.waitUntilElementVisible(skip_for_now_btn,30)
        skip_for_now_btn.click()
    }

    void clickResumeUploadClose(){
        resume_upload_close_btn.click()
    }
}
