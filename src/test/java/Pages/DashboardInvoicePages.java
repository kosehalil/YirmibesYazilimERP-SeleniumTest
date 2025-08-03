package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

import java.security.Key;
import java.util.concurrent.TimeUnit;

public class DashboardInvoicePages {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardInvoicePages(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By invoiceBox = By.cssSelector("body > div.wrapper > div > div:nth-child(2) > div:nth-child(10) > a > div > div.text-right > h3 > b");
    By newInvoiceBox = By.cssSelector(".btn-md");
    By branchNumber = By.cssSelector("#SUBE_KODU");
    By invoiceType = By.cssSelector("#select2-TIPI-container");
    By invoiceTypeBox = By.cssSelector("input[aria-label='Search']");
    By sellingInvoice = By.cssSelector("#select2-TIPI-result-0sar-1");
    By seriNumber = By.cssSelector("#SERI");
    By invoiceNumber = By.xpath("//input[@id='NUMARA']");
    By saveButton = By.xpath("//button[@onclick='Kaydet()']");
    By ticket = By.xpath("//*[@id=\"select2-TIPI-result-4jom-3\"]");
    By okBox = By.xpath("/html/body/div[9]/div[7]/div/button");
    By invoiceFour = By.cssSelector("tr.odd:nth-child(3) > td:nth-child(4)");
    By pdfBox = By.cssSelector("button[class='btn btn-secondary buttons-pdf buttons-html5'] span");


    public void invoicePage() {
        driver.findElement(invoiceBox).click();
    }

    public void createNewInvoice() {
        driver.findElement(newInvoiceBox).click();
    }

    public void writeInvoiceInformation() throws InterruptedException {
        Thread.sleep(1000);
        WebElement branchnumber = driver.findElement(branchNumber);
        branchnumber.sendKeys("6");

        Thread.sleep(1000);
        driver.findElement(invoiceType).click();
        driver.findElement(invoiceTypeBox).click();

        Thread.sleep(1000);
        WebElement enter = driver.findElement(invoiceTypeBox);
        enter.sendKeys(Keys.ENTER);

        driver.findElement(invoiceNumber).click();
        Thread.sleep(1000);
        elementHelper.sendKey(invoiceNumber,"000000000000016");

    }

    public void createInvoice() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(saveButton).click();
        Thread.sleep(1000);
        driver.findElement(okBox).click();

        driver.navigate().refresh();

        driver.manage().timeouts().pageLoadTimeout(5, TimeUnit.SECONDS);
        Thread.sleep(1000);
        driver.findElement(pdfBox).click();

    }


}
