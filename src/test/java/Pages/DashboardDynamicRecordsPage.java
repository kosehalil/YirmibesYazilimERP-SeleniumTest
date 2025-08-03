package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardDynamicRecordsPage {
    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardDynamicRecordsPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By dynamicRecords = By.cssSelector("body > div.wrapper > div > div:nth-child(6) > div:nth-child(10) > a > div");
    By addNewRecords = By.xpath("/html/body/div[4]/div/div[2]/div[1]/div[1]/div/a");
    By pageType = By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/div/div[1]/select");
    By pageTpyeToplam = By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/div/div[1]/select/option[4]");
    By newRecordsName = By.cssSelector("#SAYFA_TIPI");
    By newRecordsComment = By.xpath("//*[@id=\"DKACIKLAMA\"]");
    By type = By.xpath("//*[@id=\"SAYFA_TIPI\"]/option[2]");
    By dynamicRecordsName = By.xpath("//*[@id=\"ADI\"]");
    By dynamicRecordsComments = By.id("#DKACIKLAMA");

    public void dynamicRecordsPage() {
        driver.findElement(dynamicRecords).click();
    }

    public void addNewDynamicRecords() {
        driver.findElement(addNewRecords).click();
    }

    public void writeInformationDynamicRecords() throws InterruptedException {

        driver.findElement(dynamicRecordsName).click();
        elementHelper.sendKey(dynamicRecordsName,"TEST");
        driver.findElement(dynamicRecordsComments).click();
        elementHelper.sendKey(dynamicRecordsComments,"DENEME");

        driver.findElement(pageType).click();
        WebElement enter = driver.findElement(type);
        enter.sendKeys(Keys.ARROW_DOWN);
        enter.sendKeys(Keys.ENTER);
        Thread.sleep(1000);
    }


    public void checkDynamicRecords() throws InterruptedException {
        Thread.sleep(1000);
        driver.quit();
    }
}
