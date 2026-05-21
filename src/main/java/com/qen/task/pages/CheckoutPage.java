//package com.qen.task.pages;
//
//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//
//import org.openqa.selenium.WebElement;
//
//import org.openqa.selenium.support.ui.ExpectedConditions;
//
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class CheckoutPage {
//
//    WebDriver driver;
//
//    WebDriverWait wait;
//
//    By addToCartBtn =
//    By.id("add-to-cart-sauce-labs-backpack");
//
//    By cartIcon =
//    By.className("shopping_cart_link");
//
//    By checkoutBtn =
//    By.id("checkout");
//
//    By firstName =
//    By.id("first-name");
//
//    By lastName =
//    By.id("last-name");
//
//    By postalCode =
//    By.id("postal-code");
//
//    By continueBtn =
//    By.id("continue");
//
//    By finishBtn =
//    By.id("finish");
//
//    By successMsg =
//    By.className("complete-header");
//
//    public CheckoutPage(
//            WebDriver driver) {
//
//        this.driver = driver;
//
//        wait =
//        new WebDriverWait(
//        driver,
//        Duration.ofSeconds(20));
//    }
//
//    public void addProductToCart() {
//
//        wait.until(
//
//        ExpectedConditions
//        .elementToBeClickable(
//        addToCartBtn))
//
//        .click();
//    }
//
//    public void openCart() {
//
//        wait.until(
//
//        ExpectedConditions
//        .elementToBeClickable(
//        cartIcon))
//
//        .click();
//    }
//
//    public void clickCheckout() {
//
//        wait.until(
//
//        ExpectedConditions
//        .elementToBeClickable(
//        checkoutBtn))
//
//        .click();
//    }
//
//    public void enterFirstName(
//            String fname) {
//
//        wait.until(
//
//        ExpectedConditions
//        .visibilityOfElementLocated(
//        firstName))
//
//        .sendKeys(fname);
//    }
//
//    public void enterLastName(
//            String lname) {
//
//        wait.until(
//
//        ExpectedConditions
//        .visibilityOfElementLocated(
//        lastName))
//
//        .sendKeys(lname);
//    }
//
//    public void enterPostalCode(
//            String code) {
//
//        wait.until(
//
//        ExpectedConditions
//        .visibilityOfElementLocated(
//        postalCode))
//
//        .sendKeys(code);
//    }
//
//    public void clickContinue() {
//
//        wait.until(
//
//        ExpectedConditions
//        .elementToBeClickable(
//        continueBtn))
//
//        .click();
//    }
//
//    public void clickFinish() {
//
//        wait.until(
//
//        ExpectedConditions
//        .elementToBeClickable(
//        finishBtn))
//
//        .click();
//    }
//
//    public String getSuccessMessage() {
//
//        WebElement msg =
//
//        wait.until(
//
//        ExpectedConditions
//        .visibilityOfElementLocated(
//        successMsg));
//
//        return msg.getText();
//    }
//}