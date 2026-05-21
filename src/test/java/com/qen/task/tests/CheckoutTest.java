//package com.qen.task.tests;
//
//import org.testng.Assert;
//
//import org.testng.annotations.Test;
//
//import com.qen.task.base.BaseTest;
//
//import com.qen.task.pages.CheckoutPage;
//
//import com.qen.task.pages.LoginPage;
//
//public class CheckoutTest
//extends BaseTest {
//
//    @Test
//
//    public void completeCheckoutTest()
//    throws Exception {
//
//        LoginPage lp =
//
//        new LoginPage(driver);
//
//        lp.login(
//
//        "standard_user",
//
//        "secret_sauce");
//
//        Thread.sleep(2000);
//
//        CheckoutPage cp =
//
//        new CheckoutPage(driver);
//
//        cp.addProductToCart();
//
//        Thread.sleep(2000);
//
//        cp.openCart();
//
//        Thread.sleep(2000);
//
//        cp.clickCheckout();
//
//        Thread.sleep(2000);
//
//        cp.enterFirstName(
//        "Gayathri");
//
//        cp.enterLastName(
//        "Pulakamnam");
//
//        cp.enterPostalCode(
//        "520001");
//
//        Thread.sleep(2000);
//
//        cp.clickContinue();
//
//        Thread.sleep(4000);
//
//        cp.clickFinish();
//
//        Thread.sleep(4000);
//
//        String actualMessage =
//
//        cp.getSuccessMessage();
//
//        String expectedMessage =
//
//        "Thank you for your order!";
//
//        Assert.assertEquals(
//
//        actualMessage,
//
//        expectedMessage);
//    }
//}