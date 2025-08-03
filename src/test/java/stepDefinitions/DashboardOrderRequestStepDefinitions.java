package stepDefinitions;

import Pages.DashboardOrderRequest;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

import java.io.IOException;

public class DashboardOrderRequestStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardOrderRequest dashboardOrderRequest = new DashboardOrderRequest(driver);


    @When("Admin Click Order Request")
    public void adminClickOrderRequest() {
        dashboardOrderRequest.orderRequestPage();
    }


    @When("Admin add New Order Request")
    public void adminAddNewOrderRequest() {
        dashboardOrderRequest.addNewOrderRequest();
    }

    @When("Admin Write Order Request Information")
    public void adminWriteOrderRequestInformation() {
        dashboardOrderRequest.writeOrderRequestInformation();
    }

    @When("Add Order Request Two")
    public void addOrderRequestTwo() {
        dashboardOrderRequest.addOrderTwo();
    }

    @When("Add Order Request Tree")
    public void addOrderRequestTree() {
        dashboardOrderRequest.addOrderThree();
    }

    @Then("Admin Check All Request List")
    public void adminCheckAllRequestList() {
        dashboardOrderRequest.checkAllOrders();
    }



}
