package stepDefinitions;

import Pages.DashboardDynamicReportsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardDynamicReportsStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardDynamicReportsPage dashboardDynamicReportsPage = new DashboardDynamicReportsPage(driver);

    @When("Admin Click Dynamic Reports")
    public void adminClickDynamicReports() {
        dashboardDynamicReportsPage.dynamicReportsPage();
    }

    @When("Admin add New Report")
    public void adminAddNewReport() {
        dashboardDynamicReportsPage.addNewReports();
    }

    @When("Admin Prepare a Report")
    public void adminPrepareAReport() {
        dashboardDynamicReportsPage.prepareReports();
    }

    @Then("Admin Prepare a Report Page Button Click Fault")
    public void adminPrepareAReportPageButtonClickFault() throws InterruptedException {
        dashboardDynamicReportsPage.errorButton();
    }

}
