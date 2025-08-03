package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.DriverFactory;
import util.ElementHelper;

public class DashboardStockPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    By cardPageBox = By.xpath("//a[@href='/SabitKart/Stok']//div[contains(@class,'widget-bg-color-icon card-box')]");
    By stockCardsPageBox =By.xpath("//a[@href='/SabitKart/Stok/Liste']//div[contains(@class,'widget-bg-color-icon card-box')]");
    By newStockBox = By.cssSelector("a.btn-default");

    By stockCode = By.cssSelector("#STOK_KODU");
    By stockName = By.cssSelector("#STOK_ADI");
    By englishNameForStock = By.cssSelector("#INGISIM");
    By minimumStock = By.cssSelector("#ASGARI_STOK");
    By stockType = By.cssSelector("#select2-OLCU_BR1-container > span:nth-child(1)");
    By stockTypeBox = By.cssSelector("input[aria-label='Search']");
    By saveButton = By.cssSelector("a[class='btn btn-instagram'] i[class='md md-save']");
    By turnStock = By.xpath("//th[@aria-label='Stok Kodu: activate to sort column ascending']");
    By producer = By.cssSelector("#URETICI_KODU");
    By forPDF = By.cssSelector("button[class='btn btn-secondary buttons-pdf buttons-html5'] span");

    public DashboardStockPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }


    public void cardsPage() {
        driver.findElement(cardPageBox).click();
    }

    public void stockCardsPage() {
        driver.findElement(stockCardsPageBox).click();
    }

    public void createStock() {
        driver.findElement(newStockBox).click();
    }

    public void writeStockInformation() {
        driver.findElement(stockCode).click();
        elementHelper.sendKey(stockCode,"116");

        driver.findElement(stockName).click();
        elementHelper.sendKey(stockName,"ZYXEL MODEM");

        driver.findElement(englishNameForStock).click();
        elementHelper.sendKey(englishNameForStock,"ZYXEL MODEM");

        driver.findElement(stockType).click();
        driver.findElement(stockTypeBox).click();

        WebElement yesButton = driver.findElement(stockTypeBox);
        yesButton.sendKeys(Keys.ENTER);

        driver.findElement(minimumStock).click();
        WebElement minimumStockk = driver.findElement(minimumStock);
        minimumStockk.sendKeys(Keys.DELETE);
        driver.findElement(minimumStock).click();
        elementHelper.sendKey(minimumStock,"30");

        driver.findElement(producer).click();
        elementHelper.sendKey(producer,"AYDIN/MERKEZ");

    }

    public void saveTheStock() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,660)");

        driver.findElement(saveButton).click();

        // REFRESH PAGE
       // driver.navigate().refresh();
        driver.findElement(turnStock).click();
        driver.findElement(forPDF).click();
    }
}
