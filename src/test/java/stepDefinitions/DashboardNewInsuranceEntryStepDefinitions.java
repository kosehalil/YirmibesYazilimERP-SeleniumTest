package stepDefinitions;

import Pages.DashboardNewInsuranceEntryPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardNewInsuranceEntryStepDefinitions {
    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardNewInsuranceEntryPage dashboardNewInsuranceEntryPage = new DashboardNewInsuranceEntryPage(driver);

    @When("Admin Click New Insurance Entry")
    public void adminClickNewInsuranceEntry() {
        dashboardNewInsuranceEntryPage.newInsuranceEntryPage();
    }

    @When("Admin add Person Insurance")
    public void adminAddPersonInsurance() {
        dashboardNewInsuranceEntryPage.addNewInsurancePerson();
    }


    @Then("Check all People Insurance")
    public void checkAllPeopleInsurance() {
        dashboardNewInsuranceEntryPage.checkPeopleInsurance();
    }



}
