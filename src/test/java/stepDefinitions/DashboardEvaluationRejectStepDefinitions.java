package stepDefinitions;

import Pages.DashboardEvaluationReject;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardEvaluationRejectStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardEvaluationReject dashboardEvaluationReject = new DashboardEvaluationReject(driver);


    @Then("Admin Reject Request")
    public void adminRejectRequest() throws InterruptedException {
        dashboardEvaluationReject.rejectRequest();
    }


}
