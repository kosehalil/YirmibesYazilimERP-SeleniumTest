package stepDefinitions;

import Pages.DashboardPolicyListPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardPolicyListStepDefinitions {


    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardPolicyListPage dashboardPolicyListPage = new DashboardPolicyListPage(driver);

    @When("Admin Click Policy List Page")
    public void adminClickPolicyListPage() {
        dashboardPolicyListPage.policyListPage();
    }

    @When("Admin add New Policy")
    public void adminAddNewPolicy() {
        dashboardPolicyListPage.addNewPolicy();
    }


    @When("Admin Write Policy Information")
    public void adminWritePolicyInformation() {
        dashboardPolicyListPage.writeInformationForPolicy();
    }

    @Then("Check all Policy")
    public void checkAllPolicy() {
        dashboardPolicyListPage.checkAllPolicy();
    }
}
