package stepDefinitions;

import Pages.DashboardPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardPageStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardPage dashboardPage = new DashboardPage(driver);


    @When("Admin Click ServiceBuying button")
    public void adminClickServiceBuyingButton() {
        dashboardPage.adminClickServiceForBuying();
    }

    @When("Admin Click Order Transactions button")
    public void adminClickOrderTransactionsButton() {
        dashboardPage.adminClickOrderTransactionsButton();
    }

    @When("Admin Click Order button")
    public void adminClickOrderButton() {
        dashboardPage.clickOrderButton();
    }

    @When("Admin add New Vendor Order")
    public void adminAddNewVendorOrder() {
        dashboardPage.clickNewOrder();
    }

    @When("Admin Select Testing Cari")
    public void adminSelectTestingCari() {
        dashboardPage.clickTestingCari();
    }

    @When("Admin Select Currency Price")
    public void adminSelectCurrencyPrice() {
        dashboardPage.selectCurrencyPrice();
    }

    @When("Admin Select Currency Exchange Rate")
    public void adminSelectCurrencyExchangeRate() {
        dashboardPage.selectCurrencyExchangeRate();
    }

    /*
    @When("Admin Select Other Order Information")
    public void adminSelectOtherOrderInformation() {
        dashboardPage.selectOtherOrderInformation();
    }
    */


    @Then("Admin Check Succesfull New Order")
    public void adminCheckSuccesfullNewOrder() throws InterruptedException {
        dashboardPage.addToCart();
    }


    @When("Admin Save The Order")
    public void adminSaveTheOrder() throws InterruptedException {
        dashboardPage.saveTheOrder();
    }



}
