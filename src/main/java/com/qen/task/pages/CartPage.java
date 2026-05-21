package com.qen.task.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage {

    WebDriver driver;

    private By addToCartButtons =
    By.xpath("//button[contains(text(),'Add to cart')]");

    private By cartBadge =
    By.className("shopping_cart_badge");

    public CartPage(WebDriver driver) {

        this.driver = driver;
    }

    public void addMultipleProducts() {

        List<WebElement> products =

        driver.findElements(addToCartButtons);

        for(WebElement product : products) {

            product.click();
        }
    }

    public String getCartCount() {

        return driver.findElement(cartBadge)
        .getText();
    }
}