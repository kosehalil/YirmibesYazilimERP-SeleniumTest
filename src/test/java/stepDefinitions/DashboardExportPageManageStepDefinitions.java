package stepDefinitions;

import Pages.DashboardExportPageManage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardExportPageManageStepDefinitions {
    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardExportPageManage dashboardExportPageManage = new DashboardExportPageManage(driver);


    @When("Admin Reject Selected Export")
    public void adminRejectSelectedExport() throws InterruptedException {
        dashboardExportPageManage.selectedRejectForOffer();
    }

    @When("Admin Approval Selected Export")
    public void adminApprovalSelectedExport() throws InterruptedException {
        dashboardExportPageManage.selectedApprovalForOffer();
    }

    @Then("Admin Check All Export")
    public void adminCheckAllExport() {
        dashboardExportPageManage.chechExportPage();
    }


}
