package com.automation.listener;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import com.automation.utils.ConfigReader;

public class RetryAnalyzer implements IRetryAnalyzer {
    private int retryCount = 0;
    //private static final int MAX_RETRY_COUNT = 1; // Re-runs a flaky failure once

    @Override
    public boolean retry(ITestResult result) {
    	int maxRetry = Integer.parseInt(ConfigReader.get("retryCount"));
        if (retryCount < maxRetry) {
            retryCount++;
            System.out.println("[RETRY] Re-running failed test: " + result.getName()
                    + " (Attempt " + retryCount + " of " + maxRetry + ")");
            return true;
        }
        return false;
    }
}
