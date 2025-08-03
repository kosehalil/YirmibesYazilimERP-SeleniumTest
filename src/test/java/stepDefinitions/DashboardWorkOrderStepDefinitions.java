package stepDefinitions;

import Pages.DashboardWorkOrderPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardWorkOrderStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardWorkOrderPage dashboardWorkOrderPage = new DashboardWorkOrderPage(driver);

    @When("Admin Click Work Order Page")
    public void adminClickWorkOrderPage() {
        dashboardWorkOrderPage.workOrderPage();
    }


    @When("Admin Click Receipt Page")
    public void adminClickReceiptPage() {
        dashboardWorkOrderPage.receiptPage();
    }

    @When("Admin add New Receipt")
    public void adminAddNewReceipt() throws InterruptedException {
        dashboardWorkOrderPage.addNewReceipt();
    }

    @Then("Check All Receipt")
    public void checkAllReceipt() {
        dashboardWorkOrderPage.checkAllReceipt();
    }



}
