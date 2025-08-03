package stepDefinitions;

import Pages.DashboardFinanceListPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardFinanceListPageStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardFinanceListPage dashboardFinanceListPage = new DashboardFinanceListPage(driver);



    @When("Admin Click Collection Approval Reject Page")
    public void adminClickCollectionApprovalRejectPage() {
        dashboardFinanceListPage.backPage();
    }

    @When("Admin Selected Collection Approval or Reject")
    public void adminSelectedCollectionApprovalOrReject() {
        dashboardFinanceListPage.approvalRejectCollection();
    }


    @Then("Admin Check All Collection")
    public void adminCheckAllCollection() {
        dashboardFinanceListPage.listCollectionPage();
    }



}
