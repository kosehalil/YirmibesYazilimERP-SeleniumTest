package stepDefinitions;

import Pages.DashboardInsuranceCompaniesPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardInsuranceCompaniesStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardInsuranceCompaniesPage dashboardInsuranceCompaniesPage = new DashboardInsuranceCompaniesPage(driver);

    @When("Admin Click Insurance Companies Page")
    public void adminClickInsuranceCompaniesPage() {
        dashboardInsuranceCompaniesPage.insuranceCompaniesPage();
    }

    @When("Admin add New Insurance Companies")
    public void adminAddNewInsuranceCompanies() {
        dashboardInsuranceCompaniesPage.addNewInsuranceCompany();
    }

    @Then("Check all Insurance Companies")
    public void checkAllInsuranceCompanies() {
        dashboardInsuranceCompaniesPage.checkInsuranceCompanies();
    }

}
