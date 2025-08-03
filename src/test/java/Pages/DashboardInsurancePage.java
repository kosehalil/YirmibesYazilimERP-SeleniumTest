package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardInsurancePage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardInsurancePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By insurancePage = By.cssSelector("body > div:nth-child(10) > div:nth-child(1) > div:nth-child(2) > div:nth-child(2) > a:nth-child(2) > div:nth-child(1) > div:nth-child(3)");
    By insuranceListPage = By.cssSelector("div.col-lg-4:nth-child(2) > a:nth-child(2) > div:nth-child(1)");
    By insuranceName = By.cssSelector("#ISIM");
    By squareMeter = By.cssSelector("#M2");
    By insuranceType = By.cssSelector("#EVTUR");
    By insuranceTypeSelectHousing = By.cssSelector("#EVTUR > option:nth-child(4)");
    By insuranceAddress = By.cssSelector("#ADRES");
    By saveButton = By.cssSelector("#BtnKayit");
    By writeToPDF = By.cssSelector("button.btn:nth-child(4) > span:nth-child(1)");

    public void insurancePage() {
        driver.navigate().back();
        driver.findElement(insurancePage).click();
    }

    public void insuranceListPage() {
        driver.findElement(insuranceListPage).click();
    }

    public void addNewInsurance() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(insuranceName).click();
        elementHelper.sendKey(insuranceName,"TEST-DENEME");

        driver.findElement(squareMeter).click();
        elementHelper.sendKey(squareMeter,"245");
        Thread.sleep(1000);
        driver.findElement(insuranceType).click();
        driver.findElement(insuranceTypeSelectHousing).click();
        Thread.sleep(1000);
        driver.findElement(insuranceAddress).click();
        elementHelper.sendKey(insuranceAddress,"Aydin/GERMENCİK Camikebir Mah. Hüseyin Çondur Sok. NO:25");
        Thread.sleep(1000);
    }

    public void checkInsurance() throws InterruptedException {
        driver.findElement(saveButton).click();
        Thread.sleep(1000);
        driver.findElement(writeToPDF).click();
        Thread.sleep(1000);
    }
}
