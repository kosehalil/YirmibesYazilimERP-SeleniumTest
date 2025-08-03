package stepDefinitions;

import Pages.DashboardUserPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardUserPageStepDefinitons {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardUserPage dashboardUserPage = new DashboardUserPage(driver);

    @When("Admin Click Definitions Button")
    public void adminClickDefinitionsButton() {
        dashboardUserPage.clickDefinitionsButton();
    }

    @When("Admin Click Users Button")
    public void adminClickUsersButton() {
        dashboardUserPage.clickUserButton();
    }

    @When("Admin Add New User")
    public void adminAddNewUser() {
        dashboardUserPage.clickNewUser();
    }

    @When("Admin Write User Information")
    public void adminWriteUserInformation() throws InterruptedException {
        dashboardUserPage.writeUserInformation();
    }

    @Then("Admin Click Save Button")
    public void adminClickSaveButton() {
        dashboardUserPage.clickSaveUser();
    }


}
