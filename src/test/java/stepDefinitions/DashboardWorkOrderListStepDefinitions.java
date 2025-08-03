package stepDefinitions;

import Pages.DashboardWorkOrderListPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

import java.awt.*;

public class DashboardWorkOrderListStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardWorkOrderListPage dashboardWorkOrderListPage = new DashboardWorkOrderListPage(driver);

    @When("Admin Click Work Order List Page")
    public void adminClickWorkOrderListPage() {
        dashboardWorkOrderListPage.workOrderListPage();
    }

    @When("Admin add New Excel Work Order")
    public void adminAddNewExcelWorkOrder() {
        dashboardWorkOrderListPage.addExcelWorkOrder();
    }

    @When("Admin Write Excel Work Order Information")
    public void adminWriteExcelWorkOrderInformation() throws InterruptedException, AWTException {
        dashboardWorkOrderListPage.excelWorkOrder();
    }

    @Then("Check All Excel Work Order")
    public void checkAllExcelWorkOrder() throws InterruptedException {
        dashboardWorkOrderListPage.excelPage();
    }


}
