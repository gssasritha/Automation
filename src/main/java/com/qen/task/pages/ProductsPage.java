package com.qen.task.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {

    WebDriver driver;

    private By productsTitle = By.className("title");

    private By addToCartBtn = By.id("add-to-cart-sauce-labs-backpack");

    private By cartIcon = By.className("shopping_cart_link");

    public ProductsPage(WebDriver driver) {

        this.driver = driver;
    }

    public String getProductsPageTitle() {

        return driver.findElement(productsTitle).getText();
    }

    public void clickAddToCart() {

        driver.findElement(addToCartBtn).click();
    }

    public void clickCartIcon() {

        driver.findElement(cartIcon).click();
    }
}