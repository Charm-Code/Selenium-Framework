package listenersandreporters

import com.aventstack.extentreports.ExtentReports
import com.aventstack.extentreports.ExtentTest
import com.aventstack.extentreports.reporter.ExtentSparkReporter
import com.aventstack.extentreports.reporter.configuration.Theme
import configutils.ConfigReader
import org.openqa.selenium.remote.RemoteWebDriver
import org.testng.IConfigurationListener
import org.testng.ITestContext
import org.testng.ITestListener
import org.testng.ITestResult
import org.testng.Reporter
import utils.CommonUtils
import webdriverfactory.WebDriverManager

class CustomListeners implements ITestListener, IConfigurationListener {


    private ExtentReports extentReports
    private ExtentSparkReporter sparkReporter
    private ThreadLocal<ExtentTest> extentTestThreadLocal = new ThreadLocal<>()

    private static String getMethodSignature(ITestResult result) {
        def className = result.testClass.name
        def methodName = result.method.getMethodName()
        def params = result.parameters?.collect { it?.toString() }?.join(", ") ?: ""
        return "${className}.${methodName}(${params})"
    }
    @Override
    void onStart(ITestContext context) {
        Reporter.log("Suite Started: ${context.name}", true)
        Reporter.log("Environment : ${ConfigReader.get("environment")}, Browser : ${ConfigReader.get("browser")}",true)
        // Initialize the Spark Reporter
        String reportPath = "test-output/extentreport/ExtentReport.html"
        sparkReporter = new ExtentSparkReporter(reportPath)
        extentReports = new ExtentReports()
        extentReports.attachReporter(sparkReporter)
        sparkReporter.config().setTheme(Theme.DARK)
        sparkReporter.config().setDocumentTitle("oneIam-automated-test")
        sparkReporter.config().setReportName("oneIam release test")
        extentReports.setSystemInfo("OS", System.getProperty("os.name"))
        extentReports.setSystemInfo("OS Version", System.getProperty("os.version"))
        extentReports.setSystemInfo("Java Version", System.getProperty("java.version"))
        extentReports.setSystemInfo("Environment", ConfigReader.get("environment"))
        extentReports.setSystemInfo("Browser", ConfigReader.get("browser"))
        extentReports.setSystemInfo("Browser Version", ((RemoteWebDriver) WebDriverManager.getDriver()).getCapabilities().getBrowserVersion().toString())
        if(ConfigReader.get("injectHeaders").toBoolean()){
        extentReports.setSystemInfo("Request Header Name",ConfigReader.get("headerName"))
        extentReports.setSystemInfo("Request Header Value",ConfigReader.get("headerValue"))
        }
        else{
            extentReports.setSystemInfo("Request Header Name","None")
            extentReports.setSystemInfo("Request Header Value","None")
        }
        extentReports.setSystemInfo("Selenium Version", "4.20.x")  // Update version as per pom.xml
        extentReports.setSystemInfo("TestNG Version", "7.11.0")  // Update version as per pom.xml
        extentReports.setSystemInfo("Team","Artemis")

    }

    @Override
    void onTestStart(ITestResult result) {
        Reporter.log("Test Started: ${getMethodSignature(result)}", true)
        ExtentTest test = extentReports.createTest(result.getMethod().getMethodName())
        extentTestThreadLocal.set(test)
        test.info(" ${result.getTestClass().getRealClass().getSimpleName()}.${result.getMethod().getMethodName()} started. Parameters : ${result.parameters?.collect { it?.toString() }?.join(", ") ?: ""}")

    }


    @Override
    void onTestSuccess(ITestResult result) {
        Reporter.log("Test Passed: ${getMethodSignature(result)}", true)
        ExtentTest test = extentTestThreadLocal.get()
        test.pass("${result.getTestClass().getRealClass().getSimpleName()}.${result.getMethod().getMethodName()} Test Passed")

    }

    @Override
    void onTestFailure(ITestResult result) {
        Reporter.log("Test Failed: ${getMethodSignature(result)}", true)
        if (result.throwable) {
            Reporter.log("Exception: ${result.throwable.message}", true)
        }

        ExtentTest test = extentTestThreadLocal.get()
        if(test == null){
            test = extentReports.createTest(result.getMethod().getMethodName())
            extentTestThreadLocal.set(test)
        }
        CommonUtils.screenShot("test-output/screenshots/${result.getTestClass().getRealClass().getSimpleName()}.${result.getMethod().getMethodName()}.png")
        test.fail("${result.getTestClass().getRealClass().getSimpleName()}.${result.getMethod().getMethodName()} failed due to: ${result.getThrowable().getMessage()}")
        test.addScreenCaptureFromPath("../screenshots/${result.getTestClass().getRealClass().getSimpleName()}.${result.getMethod().getMethodName()}.png")

    }

    @Override
    void onTestSkipped(ITestResult result) {
        Reporter.log("Test Skipped: ${getMethodSignature(result)}", true)
        ExtentTest test = extentTestThreadLocal.get()
        test.skip("${result.getTestClass().getRealClass().getSimpleName()}.${result.getMethod().getMethodName()} Test Skipped")
    }



    @Override
    void onFinish(ITestContext context) {
        Reporter.log("Suite Finished: ${context.name}", true)
        extentReports.flush()

    }

    @Override
    void onConfigurationFailure(ITestResult result){
        Reporter.log("Test Skipped due to configuration failure: ${getMethodSignature(result)}", true)
        if (result.throwable) {
            Reporter.log("Exception: ${result.throwable.message}", true)
        }

    }
}
