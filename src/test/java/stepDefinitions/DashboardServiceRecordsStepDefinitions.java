package stepDefinitions;

import Pages.DashboardServiceRecords;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardServiceRecordsStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardServiceRecords dashboardServiceRecords = new DashboardServiceRecords(driver);

    @When("Admin Click Services Records")
    public void adminClickServicesRecords() {
        dashboardServiceRecords.serviceRecordsPage();
    }

    @When("Admin Add New Services Records")
    public void adminAddNewServicesRecords() {
        dashboardServiceRecords.addNewRecords();
    }

    @When("Admin Write Services Records Information")
    public void adminWriteServicesRecordsInformation() throws InterruptedException {
        dashboardServiceRecords.writeRecordsInformation();
    }

    @Then("Check All Services Records")
    public void checkAllServicesRecords() throws InterruptedException {
        dashboardServiceRecords.checkAllServiceRecords();
    }
}
