package stepDefinitions;

import Pages.DashboardStockPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardStockPageStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardStockPage dashboardStockPage = new DashboardStockPage(driver);


    @When("Admin Click Cards")
    public void adminClickCards() {
        dashboardStockPage.cardsPage();
    }

    @When("Admin Click Stock Cards")
    public void adminClickStockCards() {
        dashboardStockPage.stockCardsPage();
    }

    @When("Admin Create New Stock")
    public void adminCreateNewStock() {
        dashboardStockPage.createStock();
    }

    @When("Admin Write Information for Stock")
    public void adminWriteInformationForStock() {
        dashboardStockPage.writeStockInformation();
    }

    @Then("Admin Save The Stock")
    public void adminSaveTheStock() {
        dashboardStockPage.saveTheStock();
    }


}
