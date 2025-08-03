package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardDefinitionsPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardDefinitionsPage(WebDriver driver){
        this.driver = driver;
        this.elementHelper = new ElementHelper(driver);
        this.wait=new WebDriverWait(driver,10);
    }

    By definitionsPage = By.cssSelector("body > div.wrapper > div > div:nth-child(6) > div:nth-child(13) > a > div");
    By fixedParametersPage = By.xpath("//a[@href='/Tanimlar/SabitParametreler']//div[contains(@class,'widget-bg-color-icon card-box')]");
    By firstSaveButton = By.cssSelector(".btn-inverse");
    By secondSaveButton = By.cssSelector("#tab_1 > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > button:nth-child(1)");

    public void definitionsPage() {
        driver.findElement(definitionsPage).click();
    }

    public void fixedParametersPage() {
        driver.findElement(fixedParametersPage).click();
    }

    public void trySaveButtons() throws InterruptedException {

        try {
            Thread.sleep(1000);
            driver.findElement(firstSaveButton).click();
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            driver.findElement(secondSaveButton).click();
            Thread.sleep(1000);
            throw new RuntimeException(e);
        }

    }
}
