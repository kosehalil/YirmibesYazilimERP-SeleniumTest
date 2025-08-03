package stepDefinitions;

import Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class LoginPageStepDefinitions {
    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    LoginPage loginPage = new LoginPage(driver);


    @Given("Admin at Login Page")
    public void adminAtLoginPage() {
        loginPage.adminLoginPage();
    }

    @When("Admin Write {string} for username field")
    public void adminWriteForUsernameField(String username) {
        loginPage.adminWriteUsername(username);
    }

    @When("Admin Write {string} for password field")
    public void adminWriteForPasswordField(String password) {
        loginPage.adminWritePassword(password);
    }

    @When("Admin Click Login Button")
    public void adminClickLoginButton() {
        loginPage.adminClickLoginButton();
    }

    @Then("Admin Check Succesfull Login")
    public void adminCheckSuccesfullLogin() {
        loginPage.chechSuccesfullLogin();
    }



}
