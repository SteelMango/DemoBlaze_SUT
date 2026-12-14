package com.demoblaze.pages;

import com.demoblaze.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Alert;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class homepage_page {
    protected WebDriver driver;
    ConfigReader config = new ConfigReader();

    public homepage_page(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By samsungS6Btn = By.cssSelector("a[href='prod.html?idp_=1']");
    By addToCart = By.linkText("Add to cart");
    By cartSamsungS6Txt = By.xpath("//td[text()='Samsung galaxy s6']");
    By cart = By.id("cartur");

    // Methods
    public void getHome() {
        driver.get(config.getBASEURL());
    }

    public void clickSamsungS6Btn() {
        waitForItemToLoad(samsungS6Btn);
        driver.findElement(samsungS6Btn).click();
    }

    public void clickAddToCart () {
        waitForItemToLoad(addToCart);
        driver.findElement(addToCart).click();
    }

    public void waitForItemToLoad (By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(d -> d.findElement(locator));
    }

    public void alertItemAddedToCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String text = alert.getText();

        assertEquals("Product added", text);
        alert.accept();
    }

    public void goToCart() {
        driver.findElement(cart).click();
    }

    public void isSamsungS6InCart() {
        waitForItemToLoad(cartSamsungS6Txt);
        driver.findElement(cartSamsungS6Txt);
    }



}
