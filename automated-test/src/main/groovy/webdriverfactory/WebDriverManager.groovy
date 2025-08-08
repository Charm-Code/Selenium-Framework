package webdriverfactory

import configutils.ConfigReader
import org.openqa.selenium.WebDriver
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions
import org.openqa.selenium.devtools.Command
import org.openqa.selenium.edge.EdgeDriver
import org.openqa.selenium.edge.EdgeOptions
import org.openqa.selenium.firefox.FirefoxDriver
import org.openqa.selenium.firefox.FirefoxOptions
import org.testng.Reporter
import org.openqa.selenium.devtools.DevTools
import org.openqa.selenium.devtools.HasDevTools


class WebDriverManager {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>()

     static WebDriver getDriver() {

        if (driver.get() == null) {

            switch (ConfigReader.get("browser")?.toLowerCase()) {
                case "chrome":
                    io.github.bonigarcia.wdm.WebDriverManager.chromedriver().setup()
                    ChromeOptions chromeOptions = new ChromeOptions()
                    configureChromeOptions(chromeOptions)
                    driver.set(new ChromeDriver(chromeOptions))
                    break

                case "firefox":
                    io.github.bonigarcia.wdm.WebDriverManager.firefoxdriver().setup()
                    FirefoxOptions firefoxOptions = new FirefoxOptions()
                    configureFirefoxOptions(firefoxOptions)
                    driver.set(new FirefoxDriver(firefoxOptions))
                    break

                case "edge":
                    io.github.bonigarcia.wdm.WebDriverManager.edgedriver().setup()
                    EdgeOptions edgeOptions = new EdgeOptions()
                    configureEdgeOptions(edgeOptions)
                    driver.set(new EdgeDriver(edgeOptions))
                    break

                default:
                    Reporter.log("Error in browser or Unsupported browser : " + ConfigReader.get("browser"), true)
                    throw new IllegalArgumentException("Browser not supported: "+ ConfigReader.get("browser"))
            }
        }

        return driver.get()
    }

    private static void configureChromeOptions(ChromeOptions options) {
        options.addArguments("--disable-popup-blocking")
        options.addArguments("--disable-notifications")
        options.addArguments("--remote-allow-origins=*")
        if (ConfigReader.isHeadless()) {
            options.addArguments("--headless=new")
        }
    }

    private static void configureFirefoxOptions(FirefoxOptions options) {
        options.addPreference("dom.webnotifications.enabled", false)
        options.addPreference("dom.popup_maximum", 0)
        if (ConfigReader.isHeadless()) {
            options.addArguments("--headless")
        }
    }

    private static void configureEdgeOptions(EdgeOptions options) {
        options.addArguments("--disable-popup-blocking")
        options.addArguments("--disable-notifications")
        options.addArguments("--remote-allow-origins=*")
        if (ConfigReader.isHeadless()) {
            options.addArguments("--headless=new")
        }
    }

    static void quitDriver() {
        Reporter.log("[DriverManager] quitDriver called", true)
        if (driver.get() != null) {
            driver.get().quit()
            driver.remove()
        }
    }

    static void  injectRequestHeader(WebDriver webDriver) {
        if (ConfigReader.get("injectHeaders")?.toBoolean()) {
            String headerRequestName = ConfigReader.get("headerName")
            String headerRequestValue = ConfigReader.get("headerValue")

            if (!headerRequestName?.trim() || !headerRequestValue?.trim()) {
                throw new RuntimeException(
                        "'injectHeaders' is true but 'headerName or headerValue' is missing or blank in config.properties"
                )
            }

            if (webDriver instanceof HasDevTools) {
                DevTools devTools = (webDriver as HasDevTools).getDevTools()
                devTools.createSession()

                Map<String, Object> headers = [:]
                headers.put(headerRequestName, headerRequestValue)

                Map<String, Object> headersParam = [:]
                headersParam.put("headers", headers)

                Command enableNetworkCommand = new Command("Network.enable", Collections.emptyMap())
                devTools.send(enableNetworkCommand)

                Command setExtraHeadersCommand = new Command("Network.setExtraHTTPHeaders", headersParam)
                devTools.send(setExtraHeadersCommand)
                println "Injected Header-Name : ${headerRequestName} with Value : ${headerRequestValue}"

            } else {
                throw new UnsupportedOperationException(
                        "Driver does not support DevTools: ${webDriver.getClass().getSimpleName()}"
                )
            }
        }
    }

    }

