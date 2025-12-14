package bookwagonMain;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void fillShippingAddress() {
    	
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	wait.until(ExpectedConditions.presenceOfElementLocated(
    	        By.id("ctl00_cpBody_txtNewRecipientName")));

        driver.findElement(By.id("ctl00_cpBody_txtNewRecipientName")).sendKeys("Nandhu Suresh");
        driver.findElement(By.id("ctl00_cpBody_txtNewCompanyName")).sendKeys("Company ABC");
        driver.findElement(By.id("ctl00_cpBody_txtNewAddress")).sendKeys("Kerala");
        driver.findElement(By.id("ctl00_cpBody_txtNewLandmark")).sendKeys("kottayam");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

        Select country = new Select(driver.findElement(By.id("ctl00_cpBody_ddlNewCountry")));
        country.selectByVisibleText("India");

        Select state = new Select(driver.findElement(By.id("ctl00_cpBody_ddlNewState")));
        state.selectByVisibleText("Kerala");

        WebDriverWait citywait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement cityDrop = driver.findElement(By.id("ctl00_cpBody_ddlNewCities"));
        citywait.until(ExpectedConditions.elementToBeClickable(cityDrop));

        Select city = new Select(cityDrop);
        city.selectByVisibleText("Kottayam");

        driver.findElement(By.id("ctl00_cpBody_txtNewPincode")).sendKeys("686000");
        driver.findElement(By.id("ctl00_cpBody_txtNewMobile")).sendKeys("7412589647");
        driver.findElement(By.id("ctl00_cpBody_imgSaveNew")).click();
    }
}
