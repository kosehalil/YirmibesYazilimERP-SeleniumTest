package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardTechnicalServicePersonel {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardTechnicalServicePersonel(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By technicalService = By.cssSelector("div.col-md-6:nth-child(11) > a:nth-child(2) > div:nth-child(1)");
    By personelBox = By.cssSelector("div.col-lg-4:nth-child(2) > a:nth-child(2) > div:nth-child(1)");
    By addNewPersonelBox =By.cssSelector(".col-3 > button:nth-child(1)");
    By personelName = By.cssSelector("#Ad");
    By personelSurname = By.cssSelector("#Soyad");
    By personelPhoneNumber = By.cssSelector("#Telefon");
    By personelEmail = By.cssSelector("#Email");
    By personelGroupNumber = By.cssSelector("#GrupKodu");
    By saveButtonBox = By.cssSelector("#div_kaydet > button:nth-child(1)");


    public void personelPage() {
        driver.findElement(technicalService).click();
        driver.findElement(personelBox).click();
    }

    public void addNewPersonel() {
        driver.findElement(addNewPersonelBox).click();
    }

    public void writePersonelInformation() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(personelName).click();
        elementHelper.sendKey(personelName,"Deneme");

        driver.findElement(personelSurname).click();
        elementHelper.sendKey(personelSurname,"Test");
        Thread.sleep(1000);
        driver.findElement(personelPhoneNumber).click();
        elementHelper.sendKey(personelPhoneNumber,"05452556902");

        driver.findElement(personelEmail).click();
        elementHelper.sendKey(personelEmail,"halilSelenium@gmail.com");
        Thread.sleep(1000);
        driver.findElement(personelGroupNumber).click();
        elementHelper.sendKey(personelGroupNumber,"9003");
        
    }

    public void checkServicePersonelPage() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(saveButtonBox).click();
        //driver.navigate().refresh();
    }
}
