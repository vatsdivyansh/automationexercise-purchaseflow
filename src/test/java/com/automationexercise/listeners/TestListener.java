package com.automationexercise.listeners;

import com.automationexercise.base.BaseTest;
import com.automationexercise.utils.ScreenshotUtil;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener extends BaseTest implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        System.out.println("Test suite started: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("Test suite finished: " + context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        logInfo("Test started: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logPass("Test passed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();

        logFail("Test failed: " + testName);
        logFail("Failure reason: " + result.getThrowable().getMessage());

        String screenshotPath = ScreenshotUtil.captureScreenshot(testName);

        try {
            getTest().addScreenCaptureFromPath(screenshotPath);
            logInfo("Failure screenshot attached to Extent Report");
        } catch (Exception e) {
            logFail("Unable to attach screenshot to Extent Report: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        logSkip("Test skipped: " + result.getMethod().getMethodName());
    }
}