package com.qen.task.tests;

import org.testng.Assert;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.qen.task.base.BaseTest;

import com.qen.task.listeners.TestListeners;

import com.qen.task.pages.LoginPage;

import com.qen.task.utils.ScreenshotUtils;

@Listeners(TestListeners.class)

public class LoginTest
extends BaseTest {

    @Test
    public void validLoginTest() {

        LoginPage lp =
        new LoginPage(driver);

        lp.login(
        "standard_user",
        "secret_sauce");

        ScreenshotUtils.captureScreenshot(
        driver,
        "ValidLogin");

        Assert.assertTrue(
        driver.getCurrentUrl()
        .contains("inventory"));
    }
}