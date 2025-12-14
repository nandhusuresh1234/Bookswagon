package bookwagonMain;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void sortByPriceLowToHigh() {
        Select sorting = new Select(driver.findElement(By.id("ddlSort")));
        sorting.selectByVisibleText("Price - Low to High");
        
    }

    public void selectAkbarBirbalBook() {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	wait.until(ExpectedConditions.presenceOfElementLocated(
    	        By.xpath("//a[contains(@href,'akbar-birbal')]")));
    	driver.findElement(By.xpath("//a[contains(@href,'akbar-birbal')]")).click();
        
    }

    public void addToCart() {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	wait.until(ExpectedConditions.presenceOfElementLocated(
    	        By.id("ctl00_phBody_ProductDetail_CartBoxWeb_divaction")));
        driver.findElement(By.id("btnAddtocart")).click();
    }
}
