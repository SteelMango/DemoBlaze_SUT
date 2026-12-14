package com.demoblaze.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Given;

import com.demoblaze.pages.homepage_page;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ActualHomePageStepdefs {
    private WebDriver driver = new ChromeDriver();
    homepage_page home = new homepage_page(driver);

    @Given("On the DemoBlaze home page")
    public void on_the_demo_blaze_home_page() {
        home.getHome();
    }

    @When("Click the Samsung Galaxy S six")
    public void click_the_samsung_galaxy_s_six() {
        home.clickSamsungS6Btn();
    }

    @When("Add to Cart")
    public void add_to_cart() {
       home.clickAddToCart();
    }

    @Then("product was added to the cart")
    public void product_was_added_to_the_cart() {
        home.alertItemAddedToCart();
    }

    @Then("Go to cart")
    public void go_to_cart() {
        home.goToCart();
        System.out.println("This is a defect");
    }
    @Then("Samsung Galaxy S six should be in the cart")
    public void samsung_galaxy_s_six_should_be_in_the_cart() {
        home.isSamsungS6InCart();
    }
}
