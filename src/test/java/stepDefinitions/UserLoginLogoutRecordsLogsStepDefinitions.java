package stepDefinitions;

import Pages.UserLoginLogoutRecordsLogsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class UserLoginLogoutRecordsLogsStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    UserLoginLogoutRecordsLogsPage userLoginLogoutRecordsLogsPage = new UserLoginLogoutRecordsLogsPage(driver);


    @When("Admin Click Reports Page")
    public void adminClickReportsPage() {
        userLoginLogoutRecordsLogsPage.reportPage();
    }

    @When("Admin Click User Login Logout Records Logs")
    public void adminClickUserLoginLogoutRecordsLogs() {
        userLoginLogoutRecordsLogsPage.userLoginLogoutRecordsPage();
    }

    @Then("Write to PDF or EXCEL All Logs")
    public void writeToPDFOrEXCELAllLogs() throws InterruptedException {
        userLoginLogoutRecordsLogsPage.writeToPDForEXCEL();
    }

}
