package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegistrationPage {
    WebDriver driver;
    WebDriverWait wait;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @FindBy(className = "login")
    WebElement signInLink;

    @FindBy(id = "email_create")
    WebElement emailCreate;

    @FindBy(id = "SubmitCreate")
    WebElement createAccountBtn;

    // Sample fields - small subset for demo
    @FindBy(id = "customer_firstname")
    WebElement firstName;

    @FindBy(id = "customer_lastname")
    WebElement lastName;

    @FindBy(id = "passwd")
    WebElement password;

    @FindBy(id = "address1")
    WebElement address1;

    @FindBy(id = "city")
    WebElement city;

    @FindBy(id = "postcode")
    WebElement postcode;

    @FindBy(id = "phone_mobile")
    WebElement mobile;

    @FindBy(id = "submitAccount")
    WebElement registerBtn;

    public void goToRegistration() {
        signInLink.click();
    }

    public void startCreateAccount(String email) {
        wait.until(ExpectedConditions.visibilityOf(emailCreate));
        emailCreate.clear();
        emailCreate.sendKeys(email);
        createAccountBtn.click();
    }

    public void fillAccountForm(String fname, String lname, String pwd, String addr, String cty, String pcode, String mob) {
        wait.until(ExpectedConditions.visibilityOf(firstName));
        firstName.sendKeys(fname);
        lastName.sendKeys(lname);
        password.sendKeys(pwd);
        address1.sendKeys(addr);
        city.sendKeys(cty);
        postcode.sendKeys(pcode);
        mobile.sendKeys(mob);
    }

    public void submitRegistration() {
        registerBtn.click();
    }

    public boolean isRegistrationSuccessful() {
        try {
            return driver.getTitle().toLowerCase().contains("my account");
        } catch (Exception e) {
            return false;
        }
    }
}
