package stepDefinitions;

import Pages.DashboardEvaluationRequest;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardEvaluationRequestStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardEvaluationRequest dashboardEvaluationRequest = new DashboardEvaluationRequest(driver);



    @When("Admin Click Evaluation Request")
    public void adminClickEvaluationRequest() {
        dashboardEvaluationRequest.evaluationRequestPage();
    }

    @When("Admin Change Page or Change List Size")
    public void adminChangePageOrChangeListSize() throws InterruptedException {
        dashboardEvaluationRequest.changePageOrChangeListSize();
    }

    @When("Admin Evaluation All Request Approval or Reject Request")
    public void adminEvaluationAllRequestApprovalOrRejectRequest() {
        dashboardEvaluationRequest.approvalRequestForFailed();
    }

    @Then("Admin Check Successfull Evaluation Request")
    public void adminCheckSuccessfullEvaluationRequest() {
        dashboardEvaluationRequest.getOffer();
    }


}
