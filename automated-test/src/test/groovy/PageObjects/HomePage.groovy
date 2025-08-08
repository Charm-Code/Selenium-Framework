package PageObjects

import org.openqa.selenium.WebElement
import org.openqa.selenium.support.FindBy
import org.testng.Assert


@SuppressWarnings("unused")
class HomePage {

    @FindBy(xpath = "//*[text()='Log in']")
    private WebElement Login_btn

    @FindBy(xpath = "//*[text()='Sign up']")
    private WebElement Signup_btn

    @FindBy(xpath = "//*[text()='Upload Resume']")
    private WebElement Upload_Resume_header_menu

    @FindBy(xpath = "//*[text()='Career Advice']")
    private WebElement Career_Advice_header_menu

    @FindBy(xpath = "//*[text()='Salary Tools']")
    private WebElement Salary_Tools_header_menu

    @FindBy(xpath = "//*[text()='Find Jobs']")
    private WebElement Find_Jobs_header_menu

    @FindBy(xpath = "//*[text()='Resume Help']")
    private WebElement Resume_Help_header_menu


     void clickLogIn() {
        Login_btn.click()

    }

     void clickSignUp() {
        Signup_btn.click()
    }

     void clickUploadResume() {
        Upload_Resume_header_menu.click()
    }

     void clickSalaryTools() {
        Salary_Tools_header_menu.click()
    }

     void clickResumeHelp() {
        Resume_Help_header_menu.click()
    }

     void clickCareerAdvice() {
        Career_Advice_header_menu.click()
    }

     void clickFindJobs() {
        Find_Jobs_header_menu.click()
    }

    void verifyHomePage(){
        Assert.assertTrue(Login_btn.isDisplayed(),"Not redirected to homepage")
        Assert.assertTrue(Signup_btn.isDisplayed(),"Not redirected to homepage")
    }

}