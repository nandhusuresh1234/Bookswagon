package bookswagonTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import bookswagonBase.BooksWagonBase;
import excelutilities.Excelutils;

public class LoginTest extends BooksWagonBase {

    @Test
    public void loginWithExcelData() throws Exception {

        String x1 = "C:\\Users\\HP\\Desktop\\Bookswagon.xlsx";
        String sheet = "Sheet1";
        int rowCount = Excelutils.getRowCount(x1, sheet);

        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(10));

        for (int i = 1; i <= rowCount; i++) {
            String username = Excelutils.getCellValue(x1, sheet, i, 0);
            System.out.println("Username: "+username);
            String password = Excelutils.getCellValue(x1, sheet, i, 1);
            System.out.println("Password: "+password);
            try {
                shortWait.until(ExpectedConditions
                        .presenceOfElementLocated(By.id("ctl00_phBody_SignIn_txtEmail")));
            } catch (Exception e) {
                loginPage.openAccountLogin();
                shortWait.until(ExpectedConditions
                        .presenceOfElementLocated(By.id("ctl00_phBody_SignIn_txtEmail")));
            }

            loginPage.enterCredentials(username, password);
            loginPage.clickLogin();

            String expectedUrl = "https://www.bookswagon.com/myaccount.aspx";
            String actualUrl = driver.getCurrentUrl();
            if (actualUrl.equals(expectedUrl)) {
                System.out.println("Pass");
            } else {
                System.out.println("Fail");
            }
        }
    }
}
