package utils

import base.BaseTest
import configutils.EnvironmentManager
import freemarker.core.JavaScriptCFormat
import org.apache.commons.io.FileUtils
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.OutputType
import org.openqa.selenium.TakesScreenshot
import org.openqa.selenium.WebElement
import org.openqa.selenium.WindowType
import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.support.ui.Select
import webdriverfactory.WebDriverManager

import java.util.random.RandomGenerator


@SuppressWarnings("unused")

class CommonUtils extends BaseTest {

    static void screenShot(String path) {
        try {
            // Get the WebDriver instance
            File screenshotFile = new File(path)
            def srcFile = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE)
            FileUtils.copyFile(srcFile, screenshotFile)


        }
        catch (Exception e) {
            println "Failed to capture screenshot: ${e.message}"

        }

    }

    static void cleanScreenShotDirectory(String path) {
        File screenshotDir = new File(path)

        if (screenshotDir.exists() && screenshotDir.isDirectory()) {
            screenshotDir.eachFile { file ->
                if (file.isFile()) {
                    file.delete()

                }
            }
        } else {
            println "Directory does not exist: ${path}"
        }
    }

    static void openNewTab() {
        getDriver().switchTo().newWindow(WindowType.TAB)
    }

static void scrollTOPageBottom(){
    ((JavascriptExecutor) getDriver()).executeScript("window.scrollTo(0, document.body.scrollHeight)")

}

    static void refreshPage(){
    getDriver().navigate().refresh()
        WaitUtils.waitUntilPageLoaded()
    }


    static void scrollToElement(WebElement element) {
    Actions action = new Actions(getDriver())
        action.moveToElement(element)
    }

    static void scrollIntoView(WebElement element){
        JavascriptExecutor executor = (JavascriptExecutor)getDriver()
        executor.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element)

    }

    static void jsClick(WebElement element) {
        JavascriptExecutor jsExecutor = (JavascriptExecutor) getDriver()
        // Execute JavaScript to click on the element
        jsExecutor.executeScript("arguments[0].click();", element)
    }

    static void dragAndDrop() {

    }

    static void getMailUserAgentInNewTab() {
        openNewTab()
        getDriver().get(EnvironmentManager.getMailUserAgent())
        WaitUtils.waitUntilPageLoaded()
    }

    static void switchToAnotherTab() {
        String parent = getDriver().getWindowHandle();
        Set<String> s = getDriver().getWindowHandles();
        Iterator<String> I1 = s.iterator();
        while (I1.hasNext()) {
            String child_window = I1.next();
            if (parent != child_window) {
                getDriver().switchTo().window(child_window);
            }
        }
    }

    static void closeCurrentTab(){
        getDriver().close()
    }
    static void switchToTab(String pageTitle){
        String parent = getDriver().getWindowHandle();
        Set<String> s = getDriver().getWindowHandles();
        Iterator<String> I1 = s.iterator();
        while (I1.hasNext()) {
            String child_window = I1.next();
            if (parent != child_window  ) {
                getDriver().switchTo().window(child_window)
                if(getDriver().getTitle()==pageTitle){
                    break
                }

            }
        }
    }
/**
 * Resolves the absolute path of a file located in test resources (e.g., under src/test/resources).
 *
 * @param resourcePath Path relative to the test resources folder (e.g., "resume/resume.pdf")
 * @return Absolute path to the file on disk
 * @throws RuntimeException if the file cannot be found
 */
    static String getTestResourceAbsolutePath(String resourcePath) {
        def resource = FileUtils.class.classLoader.getResource(resourcePath)
        if (resource == null) {
            throw new RuntimeException("File not found in test resources: $resourcePath")
        }
        return new File(resource.toURI()).absolutePath
    }

    static String generateRandomNumber(int numberOfDigits) {
        Random rnd = new Random()
        StringBuilder sb = new StringBuilder(numberOfDigits)

        for (int i = 0; i < numberOfDigits; i++) {
            int digit = rnd.nextInt(10) // generates 0 to 9
            if (i == 0 && numberOfDigits > 0) {
                while (digit == 0) {
                    digit = rnd.nextInt(10) // avoid leading zero
                }
            }
            sb.append(digit)
        }

        return sb.toString()
    }

    static  void selectElementByValue(WebElement element, String value){
        Select select = new Select(element)
        select.selectByValue(value)

    }

    }
