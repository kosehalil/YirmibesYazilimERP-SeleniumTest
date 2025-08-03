package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By serviceBuyingButton = By.cssSelector("body > div.wrapper > div > div:nth-child(6) > div:nth-child(1) > a > div");
    By orderTransections = By.cssSelector("body > div.wrapper > div > div:nth-child(2) > div:nth-child(5) > a > div");
    By orderButton = By.cssSelector("body > div.wrapper > div > div:nth-child(2) > div:nth-child(1) > a > div");
    By newOrder = By.cssSelector("body > div.wrapper > div > div:nth-child(2) > div > div > div.row.m-t-10.m-b-0 > div.col-4 > div > a");
    By testingCari = By.cssSelector("#select2-CARI_KODU-container");
    By testingTrailerCari = By.cssSelector("li.select2-results__option:nth-child(2)");
    By selectProject = By.cssSelector("#select2-PROJE_KODU-container");
    By selectYirmibesYazilimErpProject = By.cssSelector("li.select2-results__option:nth-child(2)");
    By selectCurrencyPriveForList = By.xpath("//*[@id=\"DOV_FIYAT\"]");
    By exchangeRate = By.cssSelector("#DOV_KUR");
    By addtoCart = By.cssSelector("#div_mamul > div:nth-child(27) > div > div.col.align-self-end.m-t-5 > div:nth-child(1) > button");
    By trailTwoBoxForStock = By.cssSelector("li.select2-results__option:nth-child(4)");
    By saveOrderButton = By.cssSelector("/html/body/div[4]/div/div[2]/div/div/div[4]/div[3]/div/button");
    By yesButton = By.cssSelector("body > div.sweet-alert.showSweetAlert.visible > div.sa-button-container > div > button");
    By selectPlasiyer = By.cssSelector("#select2-PLASIYER_KODU-container");
    By selectYirmibesPlasiyer = By.cssSelector("#select2-PLASIYER_KODU-results > li:nth-child(1)");
    By amountOrder = By.xpath("//*[@id=\"MIKTAR\"]");
    By commendBox =By.xpath("//*[@id=\"ACIKLAMA\"]");
    By selectStock = By.cssSelector("#select2-STOK-container");
    By saveButton = By.cssSelector("body > div.wrapper > div > div:nth-child(2) > div > div > div:nth-child(4) > div.col-md-4.p-l-r-10 > div > button > i");


    public void adminClickServiceForBuying() {
        driver.findElement(serviceBuyingButton).click();
    }

    public void adminClickOrderTransactionsButton() {
        driver.findElement(orderTransections).click();
    }

    public void clickOrderButton() {
        driver.findElement(orderButton).click();
    }

    public void clickNewOrder() {
        driver.findElement(newOrder).click();
    }

    public void clickTestingCari() {
        driver.findElement(testingCari).click();
        driver.findElement(testingTrailerCari).click();

        driver.findElement(selectPlasiyer).click();
        driver.findElement(selectYirmibesPlasiyer).click();

        driver.findElement(selectStock).click();
        driver.findElement(trailTwoBoxForStock).click();

        driver.findElement(selectProject).click();
        driver.findElement(selectYirmibesYazilimErpProject).click();

        driver.findElement(amountOrder).click();
        elementHelper.sendKey(amountOrder,"2");

        driver.findElement(commendBox).click();
        elementHelper.sendKey(commendBox, "Selenium Proje Denemesi-Halil");
    }

    public void selectCurrencyPrice() {
        driver.findElement(selectCurrencyPriveForList).click();
        elementHelper.sendKey(selectCurrencyPriveForList,"42");
    }

    public void selectCurrencyExchangeRate() {
        driver.findElement(exchangeRate).click();
        elementHelper.sendKey(exchangeRate,"40,26");

    }

    /*
    public void selectOtherOrderInformation() {
        driver.findElement(stockButton).click();
        driver.findElement(trail2).click();

        driver.findElement(orderAmountOne).click();
        elementHelper.sendKey(orderAmountOne,"1");

        driver.findElement(selectProjectPlease).click();
        driver.findElement(selectYirmibesYazilimProjectErp).click();
    }
     */

    public void addToCart() throws InterruptedException {
        driver.findElement(addtoCart).click();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,830)");
        Thread.sleep(2000);
        driver.findElement(saveButton).click();


    }


    public void saveTheOrder() throws InterruptedException {
        Thread.sleep(2000);
        driver.findElement(yesButton).click();
    }
}
