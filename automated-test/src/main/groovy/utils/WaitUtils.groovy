package utils

import base.BaseTest
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.FluentWait
import org.openqa.selenium.support.ui.WebDriverWait

import java.time.Duration
@SuppressWarnings("unused")
class WaitUtils extends BaseTest {


    static void setImplicitWait(int seconds) {
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds))
    }

    static void waitUntilPageLoaded(int timeout = 30) {
        new WebDriverWait(getDriver(), Duration.ofSeconds(timeout)).until {
            (getDriver() as JavascriptExecutor).executeScript("return document.readyState") == "complete"
        }
    }

    static void waitUntilElementVisible(WebElement element, int timeout ) {
        new WebDriverWait(getDriver(), Duration.ofSeconds(timeout))
                .until(ExpectedConditions.visibilityOf(element))
    }

    static void waitUntilElementClickable(WebElement element, int timeout ) {
        new WebDriverWait(getDriver(), Duration.ofSeconds(timeout))
                .until(ExpectedConditions.elementToBeClickable(element))
    }

    static void fluentWaitUntilElementVisible(WebElement element, int timeout , int polling = 1) {
        new FluentWait<>(getDriver())
                .withTimeout(Duration.ofSeconds(timeout))
                .pollingEvery(Duration.ofSeconds(polling))
                .ignoring(Exception)
                .until {
                    element.displayed
                }
    }

    static void waitPlease(int durationInSeconds){
       Thread.sleep(Duration.ofSeconds(durationInSeconds))
    }
}
