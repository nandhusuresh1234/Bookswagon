package bookwagonMain;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void openFictionBestsellers() {
        WebElement select = driver.findElement(By.xpath("//a[contains(@class,'dropdown-toggle')][normalize-space()='Fiction']"));
        Actions act = new Actions(driver);
        act.moveToElement(select).pause(500).perform();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement bestseller = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//dd[@role='list']//a[@class='dropdown-item subcat'][normalize-space()='Fiction Bestsellers']")));
        bestseller.click();
    }

}
