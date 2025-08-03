package stepDefinitions;

import Pages.DashboardDefinitionsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardDefinitionsStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardDefinitionsPage dashboardDefinitionsPage = new DashboardDefinitionsPage(driver);


    @When("Admin Click Definitions Page")
    public void adminClickDefinitionsPage() {
        dashboardDefinitionsPage.definitionsPage();
    }

    @When("Admin Click Fixed Parameters Page")
    public void adminClickFixedParametersPage() {
        dashboardDefinitionsPage.fixedParametersPage();
    }

    @Then("Check the Two Saved Button")
    public void checkTheTwoSavedButton() throws InterruptedException {
        dashboardDefinitionsPage.trySaveButtons();
    }

}
