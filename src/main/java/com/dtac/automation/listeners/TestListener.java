package com.dtac.automation.listeners;

import com.dtac.automation.base.BaseTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG Listener for enhanced test execution logging
 */
public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        System.out.println("\n================================================================================");
        System.out.println("TEST SUITE STARTED: " + context.getName());
        System.out.println("Total Tests: " + context.getAllTestMethods().length);
        System.out.println("================================================================================\n");
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("\n================================================================================");
        System.out.println("TEST SUITE COMPLETED: " + context.getName());
        System.out.println("Tests Passed: " + context.getPassedTests().size());
        System.out.println("Tests Failed: " + context.getFailedTests().size());
        System.out.println("Tests Skipped: " + context.getSkippedTests().size());
        System.out.println("================================================================================\n");
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("\n================================================================================");
        System.out.println("Starting Test: " + result.getMethod().getMethodName());
        System.out.println("Description: " + result.getMethod().getDescription());
        System.out.println("================================================================================\n");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        long duration = result.getEndMillis() - result.getStartMillis();
        System.out.println("\n--------------------------------------------------------------------------------");
        System.out.println("TEST PASSED: " + result.getMethod().getMethodName());
        System.out.println("Duration: " + duration + "ms");
        System.out.println("--------------------------------------------------------------------------------\n");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        long duration = result.getEndMillis() - result.getStartMillis();
        System.out.println("\n--------------------------------------------------------------------------------");
        System.out.println("TEST FAILED: " + result.getMethod().getMethodName());
        System.out.println("Duration: " + duration + "ms");
        System.out.println("Error: " + result.getThrowable().getMessage());
        System.out.println("--------------------------------------------------------------------------------\n");

        // Capture screenshot on failure
        Object testClass = result.getInstance();
        if (testClass instanceof BaseTest) {
            ((BaseTest) testClass).captureScreenshot(result.getMethod().getMethodName() + "_FAILED");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("\n--------------------------------------------------------------------------------");
        System.out.println("TEST SKIPPED: " + result.getMethod().getMethodName());
        System.out.println("Reason: " + result.getThrowable().getMessage());
        System.out.println("--------------------------------------------------------------------------------\n");
    }
}
