package HomePage;

import com.demoblaze.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class homepage_page {
    protected WebDriver driver;
    ConfigReader config = new ConfigReader();

    public homepage_page(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By samsungS6Btn = By.cssSelector("a[href='prod.html?idp_=1']");

    // Methods
    public void getHome() {
        driver.get(config.getBASEURL());
    }

    public void clickSamsungS6Btn(By samsungS6Btn) {
        driver.findElement(samsungS6Btn).click();
    }



}
