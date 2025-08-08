package configutils

import org.testng.IRetryAnalyzer
import org.testng.ITestResult

class RetryAnalyzer implements IRetryAnalyzer {

        private int retryCount = 0
        private static final int maxRetryCount = ConfigReader.get("retryCount") as int

        @Override
        boolean retry(ITestResult result) {
            if (retryCount < maxRetryCount) {
                retryCount++
                return true
            }
            return false
        }
    }


