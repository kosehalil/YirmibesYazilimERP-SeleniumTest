package stepDefinitions;

import Pages.DashboardExportPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class ExportPageStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardExportPage exportPage = new DashboardExportPage(driver);

    @When("Admin Offer for Export")
    public void adminOfferForExport() {
        exportPage.offerPage();
    }

    @When("Admin Click New Offer for Export")
    public void adminClickNewOfferForExport() {
        exportPage.createNewExport();
    }

    @When("Admin Write Export Offer Information")
    public void adminWriteExportOfferInformation() throws InterruptedException {
        exportPage.writeExportInformation();
    }

    @When("Admin Add to Card Product")
    public void adminAddToCardProduct() throws InterruptedException {
        exportPage.addToCartExportProduct();
    }

    @Then("Admin Send for Approval for Owner")
    public void adminSendForApprovalForOwner() throws InterruptedException {
        exportPage.sendForApprovalOwner();
    }



}
