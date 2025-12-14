package bookswagonBase;

import java.io.File;
import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import bookwagonMain.CartPage;
import bookwagonMain.CheckoutPage;
import bookwagonMain.HomePage;
import bookwagonMain.LoginPage;
import bookwagonMain.ProductPage;



public class BooksWagonBase {

    public static WebDriver driver;

    public LoginPage loginPage;
    public HomePage homePage;
    public ProductPage productPage;
    public CartPage cartPage;
    public CheckoutPage checkoutPage;

    public static ExtentSparkReporter reporter;
    public static ExtentTest test;
    public static ExtentReports extent;

    @BeforeTest
    public void setup() {

        reporter = new ExtentSparkReporter("./Reports/BooksWagon_Report.html");
        reporter.config().setDocumentTitle("BooksWagon Report");
        reporter.config().setReportName("BooksWagon Project Report");
        reporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("hostname", "localhost");
        extent.setSystemInfo("OS", "Windows 11");
        extent.setSystemInfo("Tester name", "Nandhu Suresh");
        extent.setSystemInfo("Browser Name", "Chrome");

        driver = new ChromeDriver();
        driver.get("https://www.bookswagon.com/");
        driver.manage().window().maximize();
        WebDriverWait HomeWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement Searchbar = driver.findElement(By.id("inputbar"));
        HomeWait.until(ExpectedConditions.elementToBeClickable(Searchbar));
    }

    @BeforeMethod
    public void initPages(Method method) {
        
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);

        test = extent.createTest(method.getName());
        
        
    }

    public void takeScreenshot() throws Exception {
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, new File("./Screenshots/" + "Bill Report" + ".png"));
    }
   
 

    @AfterMethod
    public void afterMethod(ITestResult result) throws Exception {

        String testName = result.getName();

        if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, "Test case failed: " + testName);
            test.log(Status.FAIL, "Reason: " + result.getThrowable());
            

        } else if (result.getStatus() == ITestResult.SKIP) {
            test.log(Status.SKIP, "Test case skipped: " + testName);
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, "Test case passed: " + testName);
        }
        
        
        
    }

    @AfterTest
    public void tearDown() {
        extent.flush();
       
        driver.quit();
       
    }
    
}





