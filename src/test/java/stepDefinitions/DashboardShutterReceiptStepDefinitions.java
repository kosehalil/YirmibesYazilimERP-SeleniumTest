package stepDefinitions;

import Pages.DashboardShutterReceiptPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardShutterReceiptStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardShutterReceiptPage dashboardShutterReceiptPage = new DashboardShutterReceiptPage(driver);

    @When("Admin Shutter Receipt Page")
    public void adminShutterReceiptPage() {
        dashboardShutterReceiptPage.shutterReceiptPage();
    }

    @When("Write Shutter Receipt Information")
    public void writeShutterReceiptInformation() throws InterruptedException {
        dashboardShutterReceiptPage.shutterReceiptInformation();
    }

    @Then("Check All Shutter Receipt")
    public void checkAllShutterReceipt() {
        dashboardShutterReceiptPage.checkAllShutter();
    }


}
