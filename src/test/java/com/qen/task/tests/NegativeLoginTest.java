package com.qen.task.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qen.task.base.BaseTest;
import com.qen.task.pages.LoginPage;
import com.qen.task.utils.ExcelReader;
import com.qen.task.utils.ScreenshotUtils;

public class NegativeLoginTest extends BaseTest {

    @DataProvider(name = "invalidUsers")
    public Object[][] getData()
    throws Exception {

        return ExcelReader.getLoginData(
        "src/main/resources/testdata/testdata.xlsx",
        "Sheet1");
    }

    @Test(dataProvider = "invalidUsers")
    public void invalidLoginTest(
            String username,
            String password) {

        LoginPage lp =
        new LoginPage(driver);

        lp.login(username, password);

        ScreenshotUtils.captureScreenshot(
        driver,
        "NegativeLogin");

        String actualError =
        lp.getErrorMessage();

        String expectedError =
        "Epic sadface: Username and password do not match any user in this service";

        Assert.assertEquals(
        actualError,
        expectedError);
    }
}