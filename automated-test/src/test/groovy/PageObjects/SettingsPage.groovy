package PageObjects

import net.bytebuddy.asm.MemberSubstitution
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.FindBy

class SettingsPage {
    @FindBy(xpath="//*[@data-testid='profile-navigation-bar-ACCOUNT']")
    private WebElement Manage_Accounts_tab

    @FindBy(xpath ="//*[@data-testid='change-my-password-button']")
    private WebElement Change_Password_btn



    void clickManageAccounts(){
        Manage_Accounts_tab.click()
    }

    void clickChangePassword(){
        Change_Password_btn.click()
    }
}
