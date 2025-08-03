package stepDefinitions;

import Pages.DashboardInvoicePages;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardInvoicePageStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardInvoicePages dashboardInvoicePages = new DashboardInvoicePages(driver);

    @When("Admin Click Invoice Numbers")
    public void adminClickInvoiceNumbers() {
        dashboardInvoicePages.invoicePage();
    }

    @When("Admin Create New Invoice")
    public void adminCreateNewInvoice() {
        dashboardInvoicePages.createNewInvoice();
    }

    @When("Admin Write Invoice Information")
    public void adminWriteInvoiceInformation() throws InterruptedException {
        dashboardInvoicePages.writeInvoiceInformation();
    }


    @Then("Admin Check Created Information")
    public void adminCheckCreatedInformation() throws InterruptedException {
        dashboardInvoicePages.createInvoice();
    }



}
