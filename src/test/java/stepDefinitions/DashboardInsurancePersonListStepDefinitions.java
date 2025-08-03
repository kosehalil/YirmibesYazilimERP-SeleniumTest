package stepDefinitions;

import Pages.DashboardInsurancePersonListPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardInsurancePersonListStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardInsurancePersonListPage dashboardInsurancePersonListPage = new DashboardInsurancePersonListPage(driver);

    @When("Admin Click Person List Page")
    public void adminClickPersonListPage() {
        dashboardInsurancePersonListPage.personListPage();
    }


    @When("Admin add New Person Insurance")
    public void adminAddNewPersonInsurance() {
        dashboardInsurancePersonListPage.addNewPersonInsurance();
    }


    @Then("Check Insurance Person List")
    public void checkInsurancePersonList() {
        dashboardInsurancePersonListPage.checkInsurancePersonList();
    }



}
