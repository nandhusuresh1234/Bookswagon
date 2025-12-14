package bookswagonTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import bookswagonBase.BooksWagonBase;


public class CheckoutTest extends BooksWagonBase {

    @Test
    public void fillAddressAndSave() throws Exception {
        checkoutPage.fillShippingAddress();
        
        new WebDriverWait(driver, Duration.ofSeconds(10))
        .until(ExpectedConditions.visibilityOfElementLocated(
                By.id("ctl00_cpBody_ShoppingCart_lvCart_txtGiftMessage") 
        ));
        
        takeScreenshot();
      
    }
    
}
