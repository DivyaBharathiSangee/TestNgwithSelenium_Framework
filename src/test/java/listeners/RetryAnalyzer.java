package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
    int retryCount = 0;
    int maxRetry = 2;

    public boolean retry(ITestResult result) {
        return retryCount++ < maxRetry;
    }
}