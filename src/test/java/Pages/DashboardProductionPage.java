package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardProductionPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardProductionPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By productionBox = By.cssSelector("div:nth-child(6) > a > div");
    By productionDefinitionsBox = By.cssSelector("div:nth-child(19) > a > div > div.text-right > h3");
    By newFeatureBox = By.cssSelector("div.col-md-12.d-flex.justify-content-end.mb-2.pr-4 > div > div > button");
    By featureBox = By.cssSelector("div.col-md-12.d-flex.justify-content-end.mb-2.pr-4 > div > div > button");
    By formNameBox = By.xpath("#OZELLIK");
    By minimumValue = By.cssSelector("div.col-md-12.d-flex.justify-content-end.mb-2.pr-4 > div > div > button");
    By maximumValue = By.cssSelector("div.col-md-12.d-flex.justify-content-end.mb-2.pr-4 > div > div > button");

    By featureBo = By.cssSelector("#OZELLIK");

    public void productionPage() {
        driver.findElement(productionBox).click();
    }

    public void productionDefinitionsPage() {
        driver.findElement(productionDefinitionsBox).click();
    }

    public void writeInformation() {
        driver.findElement(newFeatureBox).click();
        driver.findElement(featureBo).click();
        elementHelper.sendKey(featureBo,"TEST");

        driver.findElement(formNameBox).click();
        elementHelper.sendKey(formNameBox,"TEST");

        driver.findElement(minimumValue).click();
        elementHelper.sendKey(minimumValue,"1");

        driver.findElement(maximumValue).click();
        elementHelper.sendKey(maximumValue,"10");
    }

    public void checkAllFeature() throws InterruptedException {
        Thread.sleep(1000);
        driver.quit();
    }
}
