package stepDefinitions;

import Pages.ChangeProfilePhotoPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.DriverFactory;

import java.awt.*;

public class ChangeProfilePhotoStepDefinitions {

    private static final Logger log = LoggerFactory.getLogger(LoginPageStepDefinitions.class);
    WebDriver driver = DriverFactory.getDriver();
    ChangeProfilePhotoPage changeProfilePhotoPage = new ChangeProfilePhotoPage(driver);

    @When("Admin Click Profil Photo")
    public void adminClickProfilPhoto() {
        changeProfilePhotoPage.profilePhoto();
    }

    @When("Admin Change Profil Photo")
    public void adminChangeProfilPhoto() throws AWTException, InterruptedException {
        changeProfilePhotoPage.changePhotoPage();
    }


    @Then("Check Successful for Change Photo")
    public void checkSuccessfulForChangePhoto() {
        changeProfilePhotoPage.checkProfilPhoto();
    }


}
