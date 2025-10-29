package pageObjects;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    WebDriver driver;

    // Constructor
    public LoginPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    // Locators
    By txtEmailAddress = By.xpath("//input[@id='input-email']");
    By txtPassword = By.xpath("//input[@id='input-password']");
    By btnLogin = By.xpath("//input[@value='Login']");

    // Action Methods
    public void setEmail(String email) {
        driver.findElement(txtEmailAddress).sendKeys(email);
    }

    public void setPassword(String pwd) {
        driver.findElement(txtPassword).sendKeys(pwd);
    }

    public void clickLogin() {
        driver.findElement(btnLogin).click();
    }
}
