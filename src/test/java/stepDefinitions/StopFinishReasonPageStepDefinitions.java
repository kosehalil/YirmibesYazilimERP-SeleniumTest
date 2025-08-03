package stepDefinitions;

import Pages.StopFinishReasonPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class StopFinishReasonPageStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    StopFinishReasonPage stopFinishReasonPage = new StopFinishReasonPage(driver);

    @When("Admin Click Stop-Finish Reason Page")
    public void adminClickStopFinishReasonPage() {
        stopFinishReasonPage.stopFinishReason();
    }

    @When("Admin add New Reason")
    public void adminAddNewReason() {
        stopFinishReasonPage.newReason();
    }

    @When("Admin Write Reason Information")
    public void adminWriteReasonInformation() throws InterruptedException {
        stopFinishReasonPage.writeReasonInformation();
    }
    @Then("Admin Check Reasons")
    public void adminCheckReasons() throws InterruptedException {
        stopFinishReasonPage.checkReason();
    }


}
