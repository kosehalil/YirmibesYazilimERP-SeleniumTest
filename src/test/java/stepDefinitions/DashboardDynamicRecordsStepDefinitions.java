package stepDefinitions;

import Pages.DashboardDynamicRecordsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardDynamicRecordsStepDefinitions {
    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardDynamicRecordsPage dashboardDynamicRecordsPage = new DashboardDynamicRecordsPage(driver);

    @When("Admin Click Dynamic Records")
    public void adminClickDynamicRecords() {
        dashboardDynamicRecordsPage.dynamicRecordsPage();
    }

    @When("Admin Add new Dynamic Records")
    public void adminAddNewDynamicRecords() {

        dashboardDynamicRecordsPage.addNewDynamicRecords();
    }

    @When("Admin Write Dynamic Records Information")
    public void adminWriteDynamicRecordsInformation() throws InterruptedException {
        dashboardDynamicRecordsPage.writeInformationDynamicRecords();
    }

    @Then("Admin Check All Dynamic Records")
    public void adminCheckAllDynamicRecords() throws InterruptedException {
        dashboardDynamicRecordsPage.checkDynamicRecords();
    }


}
