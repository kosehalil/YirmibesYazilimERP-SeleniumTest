package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import stepDefinitions.LoginPageStepDefinitions;
import util.DriverFactory;
import util.ElementHelper;

import java.util.concurrent.TimeUnit;

public class DashboardPlasiyerPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardPlasiyerPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By newPlasiyer = By.cssSelector("div.col-md-6:nth-child(6) > a:nth-child(2) > div:nth-child(1)");
    By addNewPlasiyerBox = By.cssSelector("a.btn-default");
    By plasiyerNo = By.cssSelector("#PLASIYER_KODU");
    By plasiyerName = By.cssSelector("#ISIM");
    By plasiyerAddress = By.cssSelector("#ADRES");
    By plasiyerCounty = By.cssSelector("#ILCE");
    By plasiyerComment = By.cssSelector("#ACIKLAMA1");
    By gsmNo = By.cssSelector("#GSMNO");
    By saveButtonBox = By.cssSelector("a.btn");
    By okButtonBox = By.cssSelector(".confirm");
    By groupNo = By.cssSelector("#GRUPKODU");
    By writeToPDF = By.cssSelector("button.btn:nth-child(4) > span:nth-child(1)");

    public void plasiyerPage() {
        driver.findElement(newPlasiyer).click();
    }

    public void addNewPlasiyer() {
        driver.findElement(addNewPlasiyerBox).click();
    }

    public void plasiyerInformation() throws InterruptedException {

        driver.findElement(plasiyerNo).click();
        elementHelper.sendKey(plasiyerNo,"090005");

        driver.findElement(plasiyerName).click();
        elementHelper.sendKey(plasiyerName,"Halil-Test");
        Thread.sleep(500);
        driver.findElement(plasiyerAddress).click();
        elementHelper.sendKey(plasiyerAddress,"Aydın");

        driver.findElement(plasiyerCounty).click();
        elementHelper.sendKey(plasiyerCounty,"Germencik");
        Thread.sleep(500);
        driver.findElement(plasiyerComment).click();
        elementHelper.sendKey(plasiyerComment,"Selenium Test");

        driver.findElement(gsmNo).click();
        elementHelper.sendKey(gsmNo,"05452556902");
        Thread.sleep(500);

    }

    public void saveNewPlasiyer() throws InterruptedException {
        driver.findElement(saveButtonBox).click();
        Thread.sleep(1000);
        driver.findElement(okButtonBox).click();
    }

    public void checkAllPlasiyer() throws InterruptedException {
        Thread.sleep(1500);
        driver.navigate().back();
        Thread.sleep(1500);
        driver.navigate().refresh();


    }

}
