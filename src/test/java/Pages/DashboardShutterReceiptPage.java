package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardShutterReceiptPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardShutterReceiptPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By shutterReceipt = By.cssSelector("div.col-md-6:nth-child(5) > a:nth-child(2) > div:nth-child(1)");
    By shutterType = By.cssSelector("#select2-TIP-container");
    By stock = By.cssSelector("#select2-STOK-container");
    By formul = By.cssSelector("#select2-FORMUL-container");
    By amount = By.cssSelector("#MIKTAR");
    By addButton = By.cssSelector("body > div.wrapper > div > div:nth-child(2) > div > div > div.row > div.col-sm-12.col-lg-1.m-t-10 > div > div > button");
    By yesButton = By.cssSelector(".confirm");

    public void shutterReceiptPage() {
        driver.findElement(shutterReceipt).click();
    }

    public void shutterReceiptInformation() throws InterruptedException {
        driver.findElement(shutterType).click();
        WebElement enter = driver.findElement(By.cssSelector("body > span > span > span.select2-search.select2-search--dropdown > input"));
        enter.click();
        Thread.sleep(1000);
        enter.sendKeys("AX 120");
        Thread.sleep(2000);
        enter.sendKeys(Keys.ENTER);

        driver.findElement(stock).click();
        WebElement stockField = driver.findElement(By.cssSelector(".select2-search__field"));
        stockField.click();
        Thread.sleep(1000);
        stockField.sendKeys("FLEXYPOS EKRAN");
        Thread.sleep(2000);
        stockField.sendKeys(Keys.ENTER);

        driver.findElement(formul).click();
        WebElement formulField = driver.findElement(By.cssSelector(".select2-search__field"));
        formulField.click();
        Thread.sleep(1000);
        formulField.sendKeys("Dikey Kanat Kesimi / 10");
        Thread.sleep(2000);
        formulField.sendKeys(Keys.ENTER);

        driver.findElement(amount).click();
        driver.findElement(amount).clear();
        driver.findElement(amount).sendKeys("5");

        driver.findElement(addButton).click();
        Thread.sleep(1000);
        driver.findElement(yesButton).click();
    }

    public void checkAllShutter() {
        elementHelper.checkVisible(By.cssSelector("#employeetable > tbody > tr > td.OLCU_FORMUL"));
    }
}
