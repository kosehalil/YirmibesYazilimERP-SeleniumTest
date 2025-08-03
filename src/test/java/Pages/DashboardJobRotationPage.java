package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardJobRotationPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardJobRotationPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By jobRotationBox = By.cssSelector("div.col-md-6:nth-child(18) > a:nth-child(2) > div:nth-child(1)");
    By jobRotationTypeBox = By.cssSelector("body > div.wrapper > div > div:nth-child(2) > div:nth-child(2) > a > div");
    By newTypeButton = By.cssSelector(".btn-sm");
    By eventTypeName = By.cssSelector("#OLAY_TIPI_ADI");
    By processBox = By.cssSelector(".odd > td:nth-child(3) > div:nth-child(1) > button:nth-child(1)");
    By editBox = By.cssSelector("div.show:nth-child(2) > a:nth-child(1)");
    By testDeneme = By.cssSelector("#OLAY_TIPI_ADI");
    By saveButton = By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/div/div[3]/div[2]/button");
    By closeButton = By.cssSelector("#YeniOlayTipiEkleModal > div:nth-child(1) > div:nth-child(1) > div:nth-child(1) > button:nth-child(2)");
    By eventTypeNameText = By.cssSelector("#YeniOlayTipiEkleModal > div > div > div.modal-body > div > div:nth-child(2) > label");

    public void jobRotationPage() {
        driver.findElement(jobRotationBox).click();
    }

    public void jobRotationDefinitionsPage() {
        driver.findElement(jobRotationTypeBox).click();
    }

    public void writeJobRotationInformation() {
        /*
        driver.findElement(newTypeButton).click();

        driver.findElement(eventTypeName).click();
        elementHelper.sendKey(eventTypeName,"SeleniumTest");

        WebElement input = driver.findElement(By.id("OLAY_TIPI_ADI"));
        input.click();
        input.sendKeys("Deneme");
         */

        driver.findElement(processBox).click();
        driver.findElement(editBox).click();

    }

    // BURALARI MUSTAFA BEYE SOR UNUTMA

    public void checkEventType() {
        driver.findElement(closeButton).click();
        elementHelper.checkVisible(eventTypeNameText);
        driver.quit();
    }
}
