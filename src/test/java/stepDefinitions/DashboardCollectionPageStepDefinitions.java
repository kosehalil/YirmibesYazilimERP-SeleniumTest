package stepDefinitions;

import Pages.DashboardCollectionPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardCollectionPageStepDefinitions {
    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardCollectionPage dashboardCollectionPage = new DashboardCollectionPage(driver);

    @When("Admin Click Finance Page")
    public void adminClickFinancePage() {
        dashboardCollectionPage.financePage();
    }

    @When("Admin Click Collection Page")
    public void adminClickCollectionPage() {
        dashboardCollectionPage.collectionPage();
    }


    @When("Admin Write Collection Informatin")
    public void adminWriteCollectionInformatin() throws InterruptedException {
        dashboardCollectionPage.writeInformation();
    }


    @Then("Admin Check All Collection List")
    public void adminCheckAllCollectionList() throws InterruptedException {
        dashboardCollectionPage.checkAllCollectionList();
    }
}
