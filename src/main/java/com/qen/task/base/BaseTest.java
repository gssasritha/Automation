package com.qen.task.base;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.testng.Reporter;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setup() {

        ChromeOptions options =
        new ChromeOptions();

        options.addArguments(
        "--disable-notifications");

        options.addArguments(
        "--disable-popup-blocking");

        options.setExperimentalOption(
        "excludeSwitches",
        new String[]{"enable-automation"});

        options.setExperimentalOption(
        "prefs",

        Map.of(

        "credentials_enable_service",
        false,

        "profile.password_manager_enabled",
        false
        ));

        driver =
        new ChromeDriver(options);

        driver.manage().window()
        .maximize();

        driver.manage().timeouts()
        .implicitlyWait(
        Duration.ofSeconds(10));

        driver.get(
        "https://www.saucedemo.com/");

        Reporter.getCurrentTestResult()
        .getTestContext()
        .setAttribute(
        "driver",
        driver);
    }

    @AfterMethod
    public void tearDown() {

        if(driver != null) {

            driver.quit();
        }
    }
}