package stepDefinitions;

import Pages.DashboardInsurancePage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardInsurancePageStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardInsurancePage dashboardInsurancePage = new DashboardInsurancePage(driver);

    @When("Admin Click Insurance Page")
    public void adminClickInsurancePage() {
        dashboardInsurancePage.insurancePage();
    }

    @When("Admin Click Immovables List")
    public void adminClickImmovablesList() {
        dashboardInsurancePage.insuranceListPage();
    }


    @When("Admin Add new Immovables List")
    public void adminAddNewImmovablesList() throws InterruptedException {
        dashboardInsurancePage.addNewInsurance();
    }

    @Then("Check Immovable List")
    public void checkImmovableList() throws InterruptedException {
        dashboardInsurancePage.checkInsurance();
    }

}
