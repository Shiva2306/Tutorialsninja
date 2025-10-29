package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePage {

    WebDriver driver;

    // Constructor
    public HomePage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    // Locators
    By lnkMyAccount = By.xpath("//span[normalize-space()='My Account']");
    By lnkRegister = By.xpath("//a[normalize-space()='Register']");
    By linkLogin = By.linkText("Login");

    // Action Methods
    public void clickMyAccount() {
        driver.findElement(lnkMyAccount).click();
    }

    public void clickRegister() {
        driver.findElement(lnkRegister).click();
    }

    public void clickLogin() {
        driver.findElement(linkLogin).click();
    }
}
