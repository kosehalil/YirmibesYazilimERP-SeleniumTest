package stepDefinitions;

import Pages.DashboardProductionPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardProductionPageStepDefinitions {


    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardProductionPage dashboardProductionPage = new DashboardProductionPage(driver);

    @When("Admin Click Production Page")
    public void adminClickProductionPage() {
        dashboardProductionPage.productionPage();
    }


    @When("Admin Click Feature Definition Page")
    public void adminClickFeatureDefinitionPage() {
        dashboardProductionPage.productionDefinitionsPage();
    }

    @When("Admin Write New Information")
    public void adminWriteNewInformation() {
        dashboardProductionPage.writeInformation();
    }

    @Then("Check All Feature Definitions")
    public void checkAllFeatureDefinitions() throws InterruptedException {
        dashboardProductionPage.checkAllFeature();
    }


}
