package bookwagonMain;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void openCart() {
        driver.findElement(By.id("ctl00_lblTotalCartItems")).click();
    }

    public void clickBuyNow() {
        driver.findElement(By.id("ctl00_phBody_BookCart_lvCart_imgPayment")).click();
    }
}
