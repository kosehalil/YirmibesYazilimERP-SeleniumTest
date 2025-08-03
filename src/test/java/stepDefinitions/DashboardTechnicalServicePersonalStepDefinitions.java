package stepDefinitions;

import Pages.DashboardTechnicalServicePersonel;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardTechnicalServicePersonalStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardTechnicalServicePersonel dashboardTechnicalServicePersonel = new DashboardTechnicalServicePersonel(driver);

    @When("Admin Click Personel")
    public void adminClickPersonel() {
        dashboardTechnicalServicePersonel.personelPage();
    }

    @When("Add New Personel")
    public void addNewPersonel() {
        dashboardTechnicalServicePersonel.addNewPersonel();
    }

    @When("Admin Write Personel Information")
    public void adminWritePersonelInformation() throws InterruptedException {
        dashboardTechnicalServicePersonel.writePersonelInformation();
    }

    @Then("Admin Check All New Personel")
    public void adminCheckAllNewPersonel() throws InterruptedException {
        dashboardTechnicalServicePersonel.checkServicePersonelPage();
    }



}
