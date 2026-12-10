package com.automation.listener;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.automation.base.BaseTest;
import com.automation.utils.ExtentManager;
import com.aventstack.extentreports.*;

public class TestFailureListener implements ITestListener {

    private static final ExtentReports extent = ExtentManager.getInstance();
    private static final ThreadLocal<ExtentTest> tlTest = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        String browser = result.getTestContext().getCurrentXmlTest().getParameter("browser");
        if (browser == null || browser.isBlank()) {
            browser = BaseTest.getBrowserName();
        }
        browser = browser.toUpperCase();

        ExtentTest test = extent.createTest(result.getMethod().getMethodName() + " [" + browser + "]")
                .assignCategory(browser);
        tlTest.set(test);
        System.out.println("[START] " + result.getName() + " | Thread: " + Thread.currentThread().getId());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        tlTest.get().log(Status.PASS, "Test passed successfully");
        tlTest.remove();
        System.out.println("[PASS]  " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getName() + "_" + Thread.currentThread().getId();
        System.err.println("[FAIL]  " + result.getName() + " -> Reason: " + result.getThrowable().getMessage());
        System.err.println("        Screenshot saved: target/screenshots/" + testName + ".png");
        System.err.println("        Trace ZIP saved : target/traces/" + testName + "-trace.zip");

        ExtentTest test = tlTest.get();
        test.fail(result.getThrowable());

        String base64Img = BaseTest.getBase64Screenshot();
        if (base64Img != null) {
            test.addScreenCaptureFromBase64String(base64Img, "Failure Screenshot");
            BaseTest.clearBase64Screenshot();
        }
        tlTest.remove();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        if (tlTest.get() != null) {
            tlTest.get().log(Status.SKIP, "Test skipped / retried: " + result.getThrowable());
            tlTest.remove();
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("=== Suite Finished | Passed: " + context.getPassedTests().size()
                + " | Failed: " + context.getFailedTests().size() + " ===");
        extent.flush();
    }
}
