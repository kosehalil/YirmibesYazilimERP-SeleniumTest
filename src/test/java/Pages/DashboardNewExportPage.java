package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.DriverFactory;
import util.ElementHelper;

import java.security.Key;

public class DashboardNewExportPage {


    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardNewExportPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By exportPage = By.cssSelector("div:nth-child(3) > a > div > div.text-right > h3 > b");
    By offerPage = By.cssSelector("div:nth-child(1) > a > div");
    By newExportOffer = By.cssSelector("div.row.m-t-10.m-b-0 > div:nth-child(1) > div > a");
    By cariBox = By.cssSelector("#select2-CARI-container");
    By cariField = By.cssSelector(".select2-search__field");
    By denemeCari = By.cssSelector("#select2-CARI-results > li:nth-child(2)");
    By customerName = By.cssSelector("#MUSTERI_ADI");
    By contactPerson = By.cssSelector("#ILGILI_KISI");
    By currencyType = By.cssSelector("#select2-doviztipi-container");
    By currencyTypeField = By.cssSelector("body > span > span > span.select2-search.select2-search--dropdown > input");
    By selectCurrencyTypeDollar = By.cssSelector("#select2-doviztipi-result-53mz-1");
    By NetsisComments =By.cssSelector("#ACIK1");
    By specialNote = By.cssSelector("#ACIK2");
    By selectStockMamul = By.cssSelector("#select2-MAMUL-container");
    By selectStockMamulField = By.cssSelector(".select2-search__field");
    By selectMeetSunEkran = By.cssSelector("li.select2-results__option:nth-child(2)");
    By stockAmount = By.cssSelector("#genelmiktar");
    By KDVbox= By.cssSelector("#KDV_DAHILMI");
    By note = By.cssSelector("#Notlar");
    By enterKDV = By.cssSelector("#kdv");
    By approvalButton = By.cssSelector("button.btn:nth-child(6)");
    By addToCart = By.cssSelector("#div_mamul > div.col-12.text-right > div > button");
    By dropdown = By.cssSelector("#ust_filtre");
    By dropdownAll = By.cssSelector("#ust_filtre > option:nth-child(6)");


    public void exportPage() {
        driver.findElement(exportPage).click();
    }

    public void offerPage() {
        driver.findElement(offerPage).click();
    }

    public void newExportOffer() {
        driver.findElement(newExportOffer).click();
    }

    public void writeInformationExport() {
        driver.findElement(cariBox).click();
        driver.findElement(cariField).click();
        driver.findElement(denemeCari).click();

        WebElement customerNameClear = driver.findElement(customerName);
        customerNameClear.click();
        customerNameClear.clear();
        customerNameClear.sendKeys("Deneme-Halil");

        WebElement phoneClear = driver.findElement(By.cssSelector("#TEL"));
        phoneClear.click();
        phoneClear.clear();
        phoneClear.sendKeys("05453556902");

        WebElement addressClear = driver.findElement(By.cssSelector("#ADRES"));
        addressClear.click();
        addressClear.clear();
        addressClear.sendKeys("Aydın/Germencik");

        WebElement clearEmail = driver.findElement(By.cssSelector("#MAIL"));
        clearEmail.click();
        clearEmail.clear();
        clearEmail.sendKeys("koosehalil@gmail.com");

        driver.findElement(contactPerson).click();
        elementHelper.sendKey(contactPerson,"HALİL-DENEME");

        driver.findElement(currencyType).click();
        WebElement currencySelect = driver.findElement(currencyTypeField);
        currencySelect.click();
        currencySelect.sendKeys("Dolar");
        currencySelect.sendKeys(Keys.ENTER);
        driver.findElement(KDVbox).click();

        driver.findElement(NetsisComments).click();
        elementHelper.sendKey(NetsisComments,"DENEME-HALİL");
        driver.findElement(specialNote).click();
        elementHelper.sendKey(specialNote,"DENEME-HALİL");

        driver.findElement(selectStockMamul).click();
        driver.findElement(selectStockMamulField).click();
        driver.findElement(selectMeetSunEkran).click();
        driver.findElement(stockAmount).click();
        elementHelper.sendKey(stockAmount,"3");

        driver.findElement(enterKDV).click();
        elementHelper.sendKey(enterKDV,"7");
        driver.findElement(note).click();
        elementHelper.sendKey(note,"SELENIUM DENEME");
        driver.findElement(addToCart).click();


    }

    public void sendForApproval() throws InterruptedException {

        Thread.sleep(3000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,1300)");
        Thread.sleep(1000);
        driver.findElement(approvalButton).click();

        driver.findElement(dropdown).click();
        driver.findElement(dropdownAll).click();
    }
}
