package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardServiceRecords {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardServiceRecords(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By tecnicalServiceBox = By.cssSelector(".ion.ion-settings.text-primary");
    By serviceRecordsBox = By.xpath("/html/body/div[4]/div/div[2]/div[1]/a/div");
    By addNewServiceRecords=By.cssSelector("a.btn-default");
    By clickCari = By.xpath("//*[@id=\"select2-cari-container\"]");
    By clickField = By.xpath("/html/body/span/span/span[1]/input");
    By denemeCari = By.xpath("//*[@id=\"select2-cari-result-5mj3-0001\"]");
    By provinceBox = By.cssSelector("#cariIl");
    By districtBox = By.cssSelector("#cariIlce");
    By phoneNumberBox = By.cssSelector("#cariTelefon");
    By addressBox = By.cssSelector("#cariAdres");
    By commentBox = By.cssSelector("#aciklama");
    By dateBox = By.cssSelector("#talepTarihi");
    By serviceTypeBox = By.xpath("//span[@id='select2-servisTipi-container']");
    By technicalService1 = By.cssSelector("#select2-servisTipi-result-ehuc-12");
    By productGroup = By.cssSelector("#select2-urunGrup-container");
    By breakdown = By.cssSelector("#bildirilenAriza");
    By technicalServiceOne = By.cssSelector("#select2-servisTipi-result-38kl-11");

    public void serviceRecordsPage() {
        driver.findElement(tecnicalServiceBox).click();
        driver.findElement(serviceRecordsBox).click();
    }

    public void addNewRecords() {
        driver.findElement(addNewServiceRecords).click();
        driver.findElement(clickCari).click();
    }


    public void writeRecordsInformation() throws InterruptedException {
        Thread.sleep(1000);
        WebElement enter = driver.findElement(clickField);
        enter.sendKeys(Keys.ENTER);

        Thread.sleep(500);
        driver.findElement(provinceBox).click();
        elementHelper.sendKey(provinceBox,"Aydın");

        driver.findElement(districtBox).click();
        elementHelper.sendKey(districtBox,"GERMENCİK");
        Thread.sleep(500);
        driver.findElement(phoneNumberBox).click();
        elementHelper.sendKey(phoneNumberBox,"05555555555");

        driver.findElement(addressBox).click();
        elementHelper.sendKey(addressBox,"TEST-DENEME");
        Thread.sleep(500);
        driver.findElement(commentBox).click();
        elementHelper.sendKey(commentBox,"TEST-DENEME");

        Thread.sleep(500);
    }

    public void checkAllServiceRecords() throws InterruptedException {

        Thread.sleep(1000);
        driver.findElement(serviceTypeBox).click();
        Thread.sleep(1000);
        WebElement enter = driver.findElement(By.cssSelector("#select2-servisTipi-container"));
        enter.click();
        enter.sendKeys(Keys.ENTER);

         driver.findElement(technicalServiceOne).click();

        WebElement enter1 = driver.findElement(serviceTypeBox);
        enter1.sendKeys(Keys.ENTER);

        WebElement enterDate= driver.findElement(By.cssSelector("#talepTarihi"));
        enterDate.click();
        Thread.sleep(1000);
        enterDate.sendKeys("11");
        enterDate.sendKeys(Keys.ARROW_RIGHT);
        Thread.sleep(1000);
        enterDate.sendKeys("11");
        enterDate.sendKeys(Keys.ARROW_RIGHT);
        Thread.sleep(1000);
        enterDate.sendKeys("2025");

        Thread.sleep(1000);
        driver.findElement(productGroup).click();
        Thread.sleep(500);
        WebElement enter2 = driver.findElement(productGroup);
        Thread.sleep(500);
        enter2.sendKeys(Keys.ENTER);
        Thread.sleep(500);
        driver.findElement(breakdown).click();
        Thread.sleep(500);
        elementHelper.sendKey(breakdown,"TEST(Yazılım Arızası)");

    }
}
