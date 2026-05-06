package stepDefinitions;

import base.BaseTest;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LoginPage;
import utils.ConfigReader;
import utils.ExtentManager;

public class LoginSteps extends BaseTest {
    LoginPage loginPage;

    @Given("user is on login page")
    public void user_is_on_login_page() {
        start();
        ExtentManager.createTest("Login Scenario");
        loginPage = new LoginPage(driver);
        loginPage.goToLogin();
        ExtentManager.info("Navigated to login page");
    }

    @When("user enters {string} and {string}")
    public void user_enters_and(String username, String password) {
        ExtentManager.info("Entering credentials: " + username);
        loginPage.login(username, password);
    }

    @Then("user should see the dashboard")
    public void user_should_see_the_dashboard() {
        try {
            boolean ok = loginPage.isLoginSuccessful();
            if (ok) ExtentManager.pass("Login successful");
            else ExtentManager.fail("Login failed");
            Assert.assertTrue(ok, "Login was not successful");
        } finally {
            stop();
        }
    }
}
