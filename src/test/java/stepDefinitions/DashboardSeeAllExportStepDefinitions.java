package stepDefinitions;

import Pages.DashboardSeeAllExport;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardSeeAllExportStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardSeeAllExport dashboardSeeAllExport = new DashboardSeeAllExport(driver);


    @When("Admin See All Export")
    public void adminSeeAllExport() {
        dashboardSeeAllExport.exportPageAllExport();
    }


}
