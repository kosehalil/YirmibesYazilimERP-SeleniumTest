package stepDefinitions;

import Pages.DashboardServiceType;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardServiceTypeStepDefinitions {
    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardServiceType dashboardServiceType = new DashboardServiceType(driver);

    @When("Admin Click Service Type")
    public void adminClickServiceType() {
        dashboardServiceType.serviceTypePage();
    }

    @When("Admin add New Service Type")
    public void adminAddNewServiceType() {
        dashboardServiceType.addNewService();
    }

    @When("Admin Write Service Information")
    public void adminWriteServiceInformation() throws InterruptedException {
        dashboardServiceType.writeServiceInformation();
    }

    @Then("Admin Check All Service Type")
    public void adminCheckAllServiceType() throws InterruptedException {
        dashboardServiceType.checkAllService();
    }



}
