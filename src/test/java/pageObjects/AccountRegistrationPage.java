package pageObjects;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AccountRegistrationPage extends BasePage {

    WebDriver driver;

    // Constructor
    public AccountRegistrationPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    // Locators
    By txtFirstname = By.xpath("//input[@id='input-firstname']");
    By txtLastname = By.xpath("//input[@id='input-lastname']");
    By txtEmail = By.xpath("//input[@id='input-email']");
    By txtTelephone = By.xpath("//input[@id='input-telephone']");
    By txtPassword = By.xpath("//input[@id='input-password']");
    By txtConfirmPassword = By.xpath("//input[@id='input-confirm']");
    By chkdPolicy = By.xpath("//input[@name='agree']");
    By btnContinue = By.xpath("//input[@value='Continue']");
    By msgConfirmation = By.xpath("//h1[normalize-space()='Your Account Has Been Created!']");

    // Action Methods

    public void setFirstName(String fname) {
        driver.findElement(txtFirstname).sendKeys(fname);
    }

    public void setLastName(String lname) {
        driver.findElement(txtLastname).sendKeys(lname);
    }

    public void setEmail(String email) {
        driver.findElement(txtEmail).sendKeys(email);
    }

    public void setTelephone(String tel) {
        driver.findElement(txtTelephone).sendKeys(tel);
    }

    public void setPassword(String pwd) {
        driver.findElement(txtPassword).sendKeys(pwd);
    }

    public void setConfirmPassword(String pwd) {
        driver.findElement(txtConfirmPassword).sendKeys(pwd);
    }

    public void setPrivacyPolicy() {
        driver.findElement(chkdPolicy).click();
    }

    public void clickContinue() {
        driver.findElement(btnContinue).click();
        // You can also try alternate methods if needed, like Actions or JavaScriptExecutor
    }

    public String getConfirmationMsg() {
        try {
            WebElement confirmationMsg = driver.findElement(msgConfirmation);
            return confirmationMsg.getText();
        } catch (Exception e) {
            return e.getMessage();
        }
    }
}
