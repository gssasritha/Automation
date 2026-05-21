package com.qen.task.reports;

import com.aventstack.extentreports.ExtentReports;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    static ExtentReports extent;

    public static ExtentReports getReport() {

        if(extent == null) {

            ExtentSparkReporter reporter =

            new ExtentSparkReporter(
            "test-output/ExtentReport.html");

            reporter.config()
            .setReportName(
            "Automation Report");

            reporter.config()
            .setDocumentTitle(
            "Selenium Framework Report");

            extent =
            new ExtentReports();

            extent.attachReporter(
            reporter);
        }

        return extent;
    }
}