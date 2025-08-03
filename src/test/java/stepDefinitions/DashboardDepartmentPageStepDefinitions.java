package stepDefinitions;

import Pages.DashboardDepartmentPage;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardDepartmentPageStepDefinitions {


    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardDepartmentPage dashboardDepartmentPage = new DashboardDepartmentPage(driver);

    @When("Admin Click Department")
    public void adminClickDepartment() {
        dashboardDepartmentPage.departmentPage();
    }

    @When("Admin Add new Department")
    public void adminAddNewDepartment() {
        dashboardDepartmentPage.newDepartment();
    }

    @When("Admin Write Department Information and Save Departmant")
    public void adminWriteDepartmentInformationAndSaveDepartmant() throws InterruptedException {
        dashboardDepartmentPage.createNewDepartment();
    }


}
