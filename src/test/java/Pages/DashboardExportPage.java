package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.w3c.dom.html.HTMLImageElement;
import util.ElementHelper;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class DashboardExportPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;


    By loginButton = By.xpath("//*[@id=\"btngiris\"]");
    By exportButton = By.cssSelector("div.col-md-6:nth-child(3) > a:nth-child(2) > div:nth-child(1)");
    By offerPageBox = By.cssSelector("div.col-lg-4:nth-child(1) > a:nth-child(2) > div:nth-child(1)");
    By createNewExportOffer =By.cssSelector("a.btn-default");
    By trailCariSelect = By.cssSelector("#select2-CARI-container");
    By trailCariSelectBox = By.cssSelector(".select2-search__field");
    By cariFerhatSoykal = By.cssSelector("li.select2-results__option:nth-child(1)");
    By cariComment = By.cssSelector("#ACIK1");
    By cariAddress = By.cssSelector("#ADRES");
    By exportProduct = By.cssSelector("#select2-MAMUL-container");
    By exportProductBox = By.cssSelector(".select2-search__field");
    By exportSelectDENEME2 =By.cssSelector("li.select2-results__option:nth-child(4)");
    By productCommendBox = By.cssSelector("#Notlar");
    By productAmount = By.cssSelector("#genelmiktar");
    By sendForApproval = By.cssSelector("div#bg-primary button[type=\"button\"].btn.btn-lg.btn-default.waves-effect.waves-light");
    By contactPerson = By.cssSelector("#ILGILI_KISI");
    By getAddtoCart = By.xpath("//button[@type='button']//i[@class='md md-add']");

    public DashboardExportPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);

    }

    public void offerPage() {
        driver.findElement(loginButton).click();
        driver.findElement(exportButton).click();
        driver.findElement(offerPageBox).click();
    }

    public void createNewExport() {
        driver.findElement(createNewExportOffer).click();
    }

    public void writeExportInformation() throws InterruptedException {
        Thread.sleep(500);
        driver.findElement(trailCariSelect).click();
        Thread.sleep(500);
        driver.findElement(trailCariSelectBox).click();
        Thread.sleep(500);
        driver.findElement(cariFerhatSoykal).click();

        driver.findElement(cariAddress).click();
        elementHelper.sendKey(cariAddress,"Selenium/Deneme");

        driver.findElement(contactPerson).click();
        elementHelper.sendKey(contactPerson,"Halil-Deneme");
        Thread.sleep(500);
        driver.findElement(cariComment).click();
        elementHelper.sendKey(cariComment,"Selenium Deneme");
        Thread.sleep(500);
        driver.findElement(exportProduct).click();
        Thread.sleep(500);
        driver.findElement(exportProductBox).click();
        Thread.sleep(500);
        driver.findElement(exportSelectDENEME2).click();

        driver.findElement(productAmount).click();
        elementHelper.sendKey(productAmount,"5");
        Thread.sleep(500);
        driver.findElement(productCommendBox).click();
        elementHelper.sendKey(productCommendBox,"Selenium İhracat Ürün Ekleme Denemesi");



    }

    public void addToCartExportProduct() throws InterruptedException {
        Thread.sleep(500);
        driver.findElement(getAddtoCart).click();
        Thread.sleep(2000);

    }

    public void sendForApprovalOwner() throws InterruptedException {
         // last page
        //driver.navigate().back();
        // driver.findElement(getAddtoCart).click();
        Thread.sleep(1000);
        driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,1860)");
        Thread.sleep(1000);
        driver.findElement(sendForApproval).click();

    }

}
