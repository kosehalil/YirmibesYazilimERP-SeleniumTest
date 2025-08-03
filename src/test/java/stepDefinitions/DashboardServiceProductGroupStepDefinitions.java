package stepDefinitions;

import Pages.DashboardServiceProductGroup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardServiceProductGroupStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardServiceProductGroup dashboardServiceProductGroup = new DashboardServiceProductGroup(driver);

    @When("Admin Click Product Group")
    public void adminClickProductGroup() {
        dashboardServiceProductGroup.productGroupPage();
    }

    @When("Admin Add new Product Group")
    public void adminAddNewProductGroup() {
        dashboardServiceProductGroup.addNewProductGroup();
    }

    @When("Admin Write Product Group Information")
    public void adminWriteProductGroupInformation() throws InterruptedException {
        dashboardServiceProductGroup.writeInformation();
    }

    @Then("Check All Product Group")
    public void checkAllProductGroup() {
        dashboardServiceProductGroup.checkAllServicesProductGroup();
    }


}
