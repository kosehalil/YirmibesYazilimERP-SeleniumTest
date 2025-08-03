package stepDefinitions;

import Pages.DashboardManuelWorkOrderListPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardManuelWorkOrderListStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardManuelWorkOrderListPage dashboardManuelWorkOrderListPage = new DashboardManuelWorkOrderListPage(driver);


    @When("Admin Click Manuel Work Order")
    public void adminClickManuelWorkOrder() {
        dashboardManuelWorkOrderListPage.manuelWorkOrder();
    }

    @When("Admin Write Manuel Work Order Information")
    public void adminWriteManuelWorkOrderInformation() throws InterruptedException {
        dashboardManuelWorkOrderListPage.writeInformationForManuelWorkOrder();
    }

    @Then("Admin Check Manuel Work Order List")
    public void adminCheckManuelWorkOrderList() throws InterruptedException {
        dashboardManuelWorkOrderListPage.checkWorkOrderList();
    }


}
