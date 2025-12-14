package bookwagonMain;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;

    @FindBy(id = "ctl00_lblUser")
    WebElement myAccount;

    @FindBy(id = "ctl00_phBody_SignIn_txtEmail")
    WebElement email;

    @FindBy(id = "ctl00_phBody_SignIn_txtPassword")
    WebElement password;

    @FindBy(id = "ctl00_phBody_SignIn_btnLogin")
    WebElement loginbutton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void openAccountLogin() {
        myAccount.click();
    }

    public void enterCredentials(String username, String pwd) {
        email.clear();
        email.sendKeys(username);
        password.clear();
        password.sendKeys(pwd);
    }

    public void clickLogin() {
        loginbutton.click();
    }
}
