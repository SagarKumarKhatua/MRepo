package stepDefinitions;

import base.BaseTest;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.RegistrationPage;
import utils.ExtentManager;

import java.util.List;
import java.util.Map;

public class RegistrationSteps extends BaseTest {
    RegistrationPage regPage;

    @Given("user is on the registration page")
    public void user_is_on_the_registration_page() {
        start();
        ExtentManager.createTest("Registration Scenario");
        regPage = new RegistrationPage(driver);
        regPage.goToRegistration();
        ExtentManager.info("On registration page");
    }

    @When("user enters registration details")
    public void user_enters_registration_details(DataTable table) {
        List<Map<String, String>> rows = table.asMaps(String.class, String.class);
        Map<String, String> data = rows.get(0);
        String email = data.getOrDefault("email", "auto_" + System.currentTimeMillis() + "@test.com");
        regPage.startCreateAccount(email);
        // wait/flow to fill form (demo uses provided columns)
        regPage.fillAccountForm(
                data.getOrDefault("firstname","Test"),
                data.getOrDefault("lastname","User"),
                data.getOrDefault("password","Test@123"),
                data.getOrDefault("address","India"),
                data.getOrDefault("city","City"),
                data.getOrDefault("postcode","12345"),
                data.getOrDefault("mobile","9876543210")
        );
        ExtentManager.info("Filled registration form for: " + data.get("firstname"));
    }

    @And("clicks on register button")
    public void clicks_on_register_button() {
        regPage.submitRegistration();
    }

    @Then("registration should be successful")
    public void registration_should_be_successful() {
        try {
            boolean ok = regPage.isRegistrationSuccessful();
            if (ok) ExtentManager.pass("Registration successful");
            else ExtentManager.fail("Registration failed");
            Assert.assertTrue(ok, "Registration failed");
        } finally {
            stop();
        }
    }
}
