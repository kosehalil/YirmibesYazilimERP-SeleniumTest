package stepDefinitions;

import Pages.DashboardNewExportPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardNewExportStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardNewExportPage dashboardNewExportPage = new DashboardNewExportPage(driver);

    @When("Admin Click Export Page")
    public void adminClickExportPage() {
        dashboardNewExportPage.exportPage();
    }

    @When("Admin Click Offer Page")
    public void adminClickOfferPage() {
        dashboardNewExportPage.offerPage();
    }

    @When("Admin Create New Export Offer")
    public void adminCreateNewExportOffer() {
        dashboardNewExportPage.newExportOffer();
    }


    @When("Admin Write Information Export Offer")
    public void adminWriteInformationExportOffer() {
        dashboardNewExportPage.writeInformationExport();
    }

    @Then("Send for Approval")
    public void sendForApproval() throws InterruptedException {
        dashboardNewExportPage.sendForApproval();
    }


}
