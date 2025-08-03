package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardUserPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;


    By loginButton = By.xpath("//*[@id=\"btngiris\"]");
    By usernameField = By.cssSelector("#kul_ad");
    By passwordField = By.cssSelector("#sifre");
    By definitionsButtonBox = By.cssSelector("body > div.wrapper > div > div:nth-child(6) > div:nth-child(13) > a > div");
    By userButtonBox = By.cssSelector("div.col-lg-4:nth-child(1) > a:nth-child(2) > div:nth-child(1)");
    By addNewUser=By.xpath("/html/body/div[4]/div/div[2]/div/div/div[1]/div[1]/button");
    By loginName = By.cssSelector("#ekle_giris_ad");
    By loginPassword = By.cssSelector("#ekle_sifre");
    By userName =By.cssSelector("#ekle_adi");
    By userLastname = By.cssSelector("#ekle_soyadi");
    By userEmail = By.cssSelector("#ekle_email");
    By userPhoneNumber = By.cssSelector("#ekle_telno");
    By netsisName = By.cssSelector("#ekle_netsis_ad");
    By netsisPassword = By.cssSelector("#ekle_netsis_sifre");
    By personelSicilDropdown = By.cssSelector("#select2-SICILNO-container");
    By selectPersonelSicil = By.xpath("//*[@id=\"select2-SICILNO-result-dht2-00020\"]");
    By selectSicilBox = By.cssSelector(".select2-search__field");
    By saveUserBox =By.cssSelector("#kullanici_ekleme > div:nth-child(1) > div:nth-child(1) > div:nth-child(3) > button:nth-child(1)");


    public DashboardUserPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);

    }

    public void clickDefinitionsButton() {
        driver.findElement(definitionsButtonBox).click();
    }

    public void clickUserButton() {
        driver.findElement(userButtonBox).click();
    }

    public void clickNewUser() {
        driver.findElement(addNewUser).click();
    }

    public void writeUserInformation() throws InterruptedException {
        Thread.sleep(500);
        driver.findElement(loginName).click();
        elementHelper.sendKey(loginName,"netsisDenemee");

        driver.findElement(loginPassword).click();
        elementHelper.sendKey(loginPassword,"123456");
        Thread.sleep(500);
        driver.findElement(userName).click();
        elementHelper.sendKey(userName,"Selenium");

        driver.findElement(userLastname).click();
        elementHelper.sendKey(userLastname,"Köse");
        Thread.sleep(500);
        driver.findElement(userEmail).click();
        elementHelper.sendKey(userEmail,"seleniumDeneme5@gmail.com");

        driver.findElement(userPhoneNumber).click();
        elementHelper.sendKey(userPhoneNumber,"5452556820");
        Thread.sleep(500);
        driver.findElement(netsisName).click();
        elementHelper.sendKey(netsisName,"netsisDenemee");

        driver.findElement(netsisPassword).click();
        elementHelper.sendKey(netsisPassword,"123456");
        Thread.sleep(500);

    }

    public void clickSaveUser() {

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,660)");
        driver.findElement(saveUserBox).click();

    }
}
