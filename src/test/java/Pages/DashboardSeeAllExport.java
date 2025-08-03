package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

import static org.testng.Assert.assertEquals;

public class DashboardSeeAllExport {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    By filterBox = By.cssSelector("#ust_filtre");
    By allExport = By.cssSelector("#ust_filtre > option:nth-child(6)");

    public DashboardSeeAllExport(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    public void exportPageAllExport() {
        driver.findElement(filterBox).click();
        driver.findElement(allExport).click();

        /*
        WebElement NewNameAndSurnameText= driver.findElement(By.cssSelector("tr.table-danger:nth-child(9) > td:nth-child(5)"));
        assertEquals(NewNameAndSurnameText,"Halil-Deneme!");
         */
    }
}
