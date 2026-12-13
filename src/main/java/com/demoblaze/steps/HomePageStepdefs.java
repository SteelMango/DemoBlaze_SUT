package com.demoblaze.steps;

import com.demoblaze.utils.ConfigReader;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Alert;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

// TODO: Refactor code so it works with PAGES file
public class HomePageStepdefs {
    private final ConfigReader config = new ConfigReader();
    private WebDriver driver = new ChromeDriver();
    private Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(2));

    private void waits(int seconds) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }

    @Given("I am on the DemoBlaze home page")
    public void iAmOnTheDemoBlazeHomePage() {
        driver.get(config.getBASEURL());
        System.out.println(driver.getTitle());
    }

    @When("I click the Samsung Galaxy S six")
    public void iClickTheSamsungGalaxyS() {
        waits(10);
        driver.findElement(By.cssSelector("a[href='prod.html?idp_=1']")).click();
    }

    @And("Press Add to Cart")
    public void pressAddToCart() {
        waits(10);
        driver.findElement(By.linkText("Add to cart")).click();
    }

    @Then("I should see the product was added to the cart")
    public void iShouldSeeTheProductWasAddedToTheCart() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String text = alert.getText();

        assertEquals("Product added", text);
        alert.accept();

    }

    @And("If I go to cart")
    public void ifIGoToCart() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @Then("I should see the Samsung in the cart")
    public void iShouldSeeTheSamsungInTheCart() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }
}
