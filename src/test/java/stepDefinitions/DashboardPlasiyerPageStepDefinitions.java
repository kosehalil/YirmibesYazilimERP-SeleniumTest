package stepDefinitions;

import Pages.DashboardPlasiyerPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardPlasiyerPageStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardPlasiyerPage dashboardPlasiyerPage = new DashboardPlasiyerPage(driver);

    @When("Admin Click Plasiyer")
    public void adminClickPlasiyer() {
        dashboardPlasiyerPage.plasiyerPage();
    }

    @When("Admin Add New Plasiyer")
    public void adminAddNewPlasiyer() {
        dashboardPlasiyerPage.addNewPlasiyer();
    }

    @When("Admin Write for Plasiyer Information")
    public void adminWriteForPlasiyerInformation() throws InterruptedException {
        dashboardPlasiyerPage.plasiyerInformation();
    }

    @When("Admin Click Save Button for New Plasiyer")
    public void adminClickSaveButtonForNewPlasiyer() throws InterruptedException {
        dashboardPlasiyerPage.saveNewPlasiyer();
    }

    @Then("Admin Check All Plasiyer and Write PDF")
    public void adminCheckAllPlasiyerAndWritePDF() throws InterruptedException {
        dashboardPlasiyerPage.checkAllPlasiyer();
    }



}
