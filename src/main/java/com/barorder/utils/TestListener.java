
package com.barorder.utils;

import io.qameta.allure.Attachment;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        saveFailureLog(result.getThrowable().getMessage());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        saveFailureLog("Test Skipped: " + result.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {}

    @Override
    public void onTestSuccess(ITestResult result) {}

    @Override
    public void onStart(ITestContext context) {}

    @Override
    public void onFinish(ITestContext context) {}

    @Attachment(value = "Failure Log", type = "text/plain")
    public String saveFailureLog(String message) {
        return message;
    }
}
