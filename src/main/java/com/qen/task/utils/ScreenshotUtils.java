package com.qen.task.utils;

import java.io.File;

import java.io.IOException;

import java.text.SimpleDateFormat;

import java.util.Date;

import org.apache.commons.io.FileUtils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.testng.Reporter;

public class ScreenshotUtils {

    public static void captureScreenshot(

            WebDriver driver,

            String screenshotName) {

        String timestamp =

        new SimpleDateFormat(
        "yyyyMMdd_HHmmss")
        .format(new Date());

        String screenshotPath =

        System.getProperty("user.dir")
        + "/screenshots/"
        + screenshotName
        + "_"
        + timestamp
        + ".png";

        File srcFile =

        ((TakesScreenshot) driver)
        .getScreenshotAs(
        OutputType.FILE);

        File destFile =
        new File(screenshotPath);

        try {

            FileUtils.copyFile(
            srcFile,
            destFile);

            System.out.println(
            "Screenshot saved at: "
            + screenshotPath);

            Reporter.log(

            "<br><b>Screenshot:</b><br>");

            Reporter.log(

            "<img src='file:///"
            + screenshotPath
            + "' height='300' width='500'/><br>");

        }

        catch(IOException e) {

            e.printStackTrace();
        }
    }
}