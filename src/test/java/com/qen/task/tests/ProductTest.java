package com.qen.task.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qen.task.base.BaseTest;
import com.qen.task.pages.LoginPage;
import com.qen.task.pages.ProductsPage;
import com.qen.task.utils.ScreenshotUtils;

public class ProductTest extends BaseTest {

    @Test
    public void addProductToCartTest() {

        LoginPage lp =
        new LoginPage(driver);

        lp.login(
        "standard_user",
        "secret_sauce");

        ProductsPage pp =
        new ProductsPage(driver);

        Assert.assertEquals(
        pp.getProductsPageTitle(),
        "Products");

        pp.clickAddToCart();

        ScreenshotUtils.captureScreenshot(
        driver,
        "ProductAdded");

        pp.clickCartIcon();
    }
}