package stepDefinitions;

import org.testng.Assert;
import base.BaseClass;
import io.cucumber.java.en.*;
import pages.LoginPage;

public class LoginSteps {
    LoginPage loginPage;

    @Given("user is on the SauceDemo login page")
    public void user_is_on_the_sauce_demo_login_page() {
        loginPage = new LoginPage(BaseClass.driver);
    }

    @When("user enters username {string} and password {string}")
    public void user_enters_username_and_password(String user, String pass) {
        loginPage.enterCredentials(user, pass);
    }

    @When("user clicks on the login button")
    public void user_clicks_on_the_login_button() {
        loginPage.clickLogin();
    }

    @Then("user should be redirected to the {string} page")
    public void user_should_be_redirected_to_the_page(String expectedTitle) {
        Assert.assertEquals(loginPage.getPageTitle(), expectedTitle);
    }

    @Then("an error message containing {string} should be displayed")
    public void an_error_message_containing_should_be_displayed(String expectedError) {
        Assert.assertTrue(loginPage.getErrorMessage().contains(expectedError));
    }
}