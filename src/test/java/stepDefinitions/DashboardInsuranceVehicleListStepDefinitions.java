package stepDefinitions;

import Pages.DashboardInsuranceVehicleList;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

public class DashboardInsuranceVehicleListStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    DashboardInsuranceVehicleList dashboardInsuranceVehicleList = new DashboardInsuranceVehicleList(driver);

    @When("Admin Click Vehicle List Page")
    public void adminClickVehicleListPage() {
        dashboardInsuranceVehicleList.vehicleListPage();
    }

    @When("Admin add New Vehicle")
    public void adminAddNewVehicle() {
        dashboardInsuranceVehicleList.addNewVehicle();
    }

    @Then("Check Vehicle List")
    public void checkVehicleList() {
        dashboardInsuranceVehicleList.checkVehicleList();
    }

}
