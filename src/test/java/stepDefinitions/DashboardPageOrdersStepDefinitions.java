package stepDefinitions;

import Pages.DashboardPageOrders;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardPageOrdersStepDefinitions {


    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardPageOrders dashboardPageOrders = new DashboardPageOrders(driver);


    @When("Admin Click Approval and Reject Button")
    public void adminClickApprovalAndRejectButton() {
        dashboardPageOrders.approvalRejectPage();
    }

}
