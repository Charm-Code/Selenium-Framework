package PageObjects

import org.openqa.selenium.ElementClickInterceptedException
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.FindBy
import org.testng.Assert
import utils.WaitUtils

@SuppressWarnings("unused")
class HeaderMenuPage {

    @FindBy(xpath="//*[text()='Find Jobs' and @tabindex='0']")
    private WebElement FindJobs

    @FindBy(xpath = "//*[@aria-label='Dashboard']")
    private WebElement DashBoard

    @FindBy(xpath = "//*[@aria-label='My Profile']")
    private WebElement MyProfile

    @FindBy(xpath = "//*[@aria-label='My Goals']")
    private WebElement MyGoals

    @FindBy(xpath = "//*[@aria-label='Job Alerts']")
    private WebElement JobAlerts

    @FindBy(xpath = "//*[@aria-label='Recommended Jobs']")
    private WebElement RecommendedJobs

    @FindBy(xpath = "//*[@aria-label='Settings']")
    private WebElement Settings

    @FindBy(xpath = "//*[contains(@class, 'Nav') and @aria-label='Job Tracker']")
    private WebElement JobTracker

    @FindBy(xpath = "//*[@data-testid='icon-button-icon']")
    private WebElement welcome_pop_up_close_btn

    @FindBy(xpath = "//*[@title='Log Out']/*[name()='svg']")
    private WebElement logout_btn

    @FindBy(xpath="//*[@data-testid='profile-link']/*[local-name()='svg']")
    private WebElement Profile_btn

    void clickFindJobs() {
        try {
         welcome_pop_up_close_btn.click()
        FindJobs.click()
    }
    catch(Exception e){

        FindJobs.click()
        e.message
    }

    }

    void clickMyProfile() {
        MyProfile.click()
    }

    void clickProfileButton(){
        Profile_btn.click()
    }

    void clickDashboard() {
        DashBoard.click()
    }

    void clickMyGoals() {
        MyGoals.click()
    }

    void clickJobAlerts() {
        JobAlerts.click()
    }

    void clickRecommendedJobs() {
        RecommendedJobs.click()
    }

    void clickJobTracker() {
        JobTracker.click()
    }

    void clickSettings(){
        try{
            welcome_pop_up_close_btn.click()
            Settings.click()
        }

        catch(ElementClickInterceptedException e){
            Settings.click()
            println(e.message)
        }
    }



    void clickLogout() {
        logout_btn.click()
        WaitUtils.waitUntilPageLoaded()
    }

    void verifyDashboardTabSelected() {
        boolean isSelected = false
        if (DashBoard.getDomAttribute("aria-selected") == ("true")) {
            isSelected =true
        }
        Assert.assertTrue(isSelected,"Dashboard menu tab is not selected")
    }
}