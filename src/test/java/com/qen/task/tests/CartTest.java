package com.qen.task.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.qen.task.pages.CartPage;
import com.qen.task.base.BaseTest;
import com.qen.task.pages.LoginPage;
import com.qen.task.utils.ScreenshotUtils;

public class CartTest extends BaseTest {

    @Test
    public void addMultipleProductsTest() {

        LoginPage lp =new LoginPage(driver);

        lp.login("standard_user","secret_sauce");

        CartPage cart =
        new CartPage(driver);

        cart.addMultipleProducts();

        ScreenshotUtils.captureScreenshot(driver,"MultipleProductsAdded");

        String actualCount =cart.getCartCount();

        Assert.assertEquals(actualCount,"6");
    }
}