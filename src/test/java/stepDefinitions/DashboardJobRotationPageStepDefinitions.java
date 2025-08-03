package stepDefinitions;

import Pages.DashboardJobRotationPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardJobRotationPageStepDefinitions {
    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardJobRotationPage dashboardJobRotationPage = new DashboardJobRotationPage(driver);


    @When("Admin Click Job Rotation Page")
    public void adminClickJobRotationPage() {
        dashboardJobRotationPage.jobRotationPage();
    }


    @When("Admin Click Job Type Definition")
    public void adminClickJobTypeDefinition() {
        dashboardJobRotationPage.jobRotationDefinitionsPage();
    }

    @When("Admin Write Job Rotation Type Information")
    public void adminWriteJobRotationTypeInformation() {
        dashboardJobRotationPage.writeJobRotationInformation();
    }

    @Then("Check All Job Rotation")
    public void checkAllJobRotation() {
        dashboardJobRotationPage.checkEventType();
    }

}
