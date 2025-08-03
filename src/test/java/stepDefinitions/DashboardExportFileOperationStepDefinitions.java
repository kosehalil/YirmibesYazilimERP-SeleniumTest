package stepDefinitions;

import Pages.DashboardExportFileOperationPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardExportFileOperationStepDefinitions {
    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardExportFileOperationPage dashboardExportFileOperationPage = new DashboardExportFileOperationPage(driver);

    @When("Admin Click Export File Operation Page")
    public void adminClickExportFileOperationPage() {
        dashboardExportFileOperationPage.fileOperationPage();
    }

    @When("Admin Click New File")
    public void adminClickNewFile() {
        dashboardExportFileOperationPage.newFile();
    }

    @When("Admin Write New File Information")
    public void adminWriteNewFileInformation() throws InterruptedException {
        dashboardExportFileOperationPage.writeFileInformation();
    }

    @Then("Check All Export Files")
    public void checkAllExportFiles() throws InterruptedException {
        dashboardExportFileOperationPage.checkAllExport();
    }


}
