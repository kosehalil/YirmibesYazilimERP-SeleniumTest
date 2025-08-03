package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardInsurancePersonListPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardInsurancePersonListPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By personListBox = By.cssSelector("div.col-md-6:nth-child(8) > a:nth-child(2) > div:nth-child(1)");
    By personTcNo = By.cssSelector("#TCNO");
    By personName = By.cssSelector("#AD");
    By personSurname = By.cssSelector("#SOYAD");
    By personSicilNo = By.cssSelector("#SICILNO");
    By personAddress = By.cssSelector("#SAHIS_ADRES");
    By personPhoneNumber = By.cssSelector("#TELEFON");
    By personMailAddress = By.cssSelector("#MAIL");
    By personJob = By.cssSelector("#MESLEK");
    By saveButton = By.cssSelector("#BtnKayit");

    public void personListPage() {
        driver.findElement(personListBox).click();
    }

    public void addNewPersonInsurance() {
        driver.findElement(personTcNo).click();
        elementHelper.sendKey(personTcNo,"12345678911");

        driver.findElement(personName).click();
        elementHelper.sendKey(personName,"Halil");
        driver.findElement(personSurname).click();
        elementHelper.sendKey(personSurname,"Köse");

        driver.findElement(personSicilNo).click();
        elementHelper.sendKey(personSicilNo,"9001");

        driver.findElement(personAddress).click();
        elementHelper.sendKey(personAddress,"Aydın/GERMENCİK");

        driver.findElement(personPhoneNumber).click();
        elementHelper.sendKey(personPhoneNumber,"05555555555");

        driver.findElement(personMailAddress).click();
        elementHelper.sendKey(personMailAddress,"koosehalil@gmail.com");

        driver.findElement(personJob).click();
        elementHelper.sendKey(personJob,"Tester");
    }

    public void checkInsurancePersonList() {
        driver.findElement(saveButton).click();
    }
}
