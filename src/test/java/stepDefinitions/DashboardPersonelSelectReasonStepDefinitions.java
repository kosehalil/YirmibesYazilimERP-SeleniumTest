package stepDefinitions;

import Pages.DashboardPersonelSelectReasonPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardPersonelSelectReasonStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardPersonelSelectReasonPage dashboardPersonelSelectReasonPage = new DashboardPersonelSelectReasonPage(driver);

    @When("Admin Click New Personel")
    public void adminClickNewPersonel() {
        dashboardPersonelSelectReasonPage.personelSelectReasonPage();
    }

    @When("Admin Write New Personel Information")
    public void adminWriteNewPersonelInformation() throws InterruptedException {
        dashboardPersonelSelectReasonPage.writeInformation();
    }

    @Then("Admin Check All Personel Select Reason")
    public void adminCheckAllPersonelSelectReason() throws InterruptedException {
        dashboardPersonelSelectReasonPage.personelSelectReason();
    }



}
