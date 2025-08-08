package base

import configutils.ConfigReader
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.WebDriver
import utils.WaitUtils
import webdriverfactory.WebDriverManager
import configutils.EnvironmentManager
import org.testng.annotations.AfterMethod
import org.testng.annotations.BeforeMethod

    class BaseTest extends WebDriverManager {

        @BeforeMethod (alwaysRun = true)
        void setup() {

            getDriver().manage().window().maximize()
            WaitUtils.setImplicitWait(ConfigReader.get("implicitWaitTime") as int)
            if (ConfigReader.get("injectHeaders")?.toBoolean()) {
             injectRequestHeader(getDriver())
            }
            getDriver().get(EnvironmentManager.getBaseUrl())

        }

        @AfterMethod (alwaysRun = true)
        void killSession(){
            getDriver().manage().deleteAllCookies()
            ((JavascriptExecutor) getDriver()).executeScript("caches.keys().then(function(names) { for (let name of names) caches.delete(name); })")
            quitDriver()

        }

    }

