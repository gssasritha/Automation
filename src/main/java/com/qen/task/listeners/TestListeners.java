package com.qen.task.listeners;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import org.openqa.selenium.WebDriver;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import com.qen.task.reports.ExtentManager;

public class TestListeners
implements ITestListener {

    ExtentReports extent =
    ExtentManager.getReport();

    ExtentTest test;

    @Override
    public void onTestStart(
            ITestResult result) {

        test =
        extent.createTest(
        result.getName());
    }

    @Override
    public void onTestSuccess(
            ITestResult result) {

        test.pass(
        "Test Passed");

        attachScreenshot(result);
    }

    @Override
    public void onTestFailure(
            ITestResult result) {

        test.fail(
        result.getThrowable());

        attachScreenshot(result);
    }

    @Override
    public void onFinish(
            ITestContext context) {

        extent.flush();
    }

    public void attachScreenshot(
            ITestResult result) {

        try {

            WebDriver driver =

            (WebDriver) result
            .getTestContext()
            .getAttribute(
            "driver");

            TakesScreenshot ts =
            (TakesScreenshot) driver;

            File source =
            ts.getScreenshotAs(
            OutputType.FILE);

            String path =

            System.getProperty("user.dir")
            + "/test-output/screenshots/"
            + result.getName()
            + ".png";

            File destination =
            new File(path);

            destination
            .getParentFile()
            .mkdirs();

            FileUtils.copyFile(
            source,
            destination);

            test.addScreenCaptureFromPath(
            path);

        }

        catch(IOException e) {

            e.printStackTrace();
        }
    }
}