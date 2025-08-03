package Pages;

import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardWorkOrderPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardWorkOrderPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }
    By workOrderPage = By.cssSelector("div.col-md-6:nth-child(7) > a:nth-child(2) > div:nth-child(1)");
    By receiptPage =By.cssSelector("div.col-md-6:nth-child(7) > a:nth-child(2) > div:nth-child(1)");
    By newReceipt = By.cssSelector("body > div.wrapper > div > div:nth-child(2) > div > div > div > div.col-sm-6 > div > a");
    By addNewReceipt = By.cssSelector("body > div.wrapper > div > div:nth-child(2) > div > div > div > div.col-sm-6 > div > a");
    By stockBox = By.cssSelector("#select2-STOK_KODU-container");
    By stockField = By.cssSelector(".select2-search__field");
    By selectMeetSun = By.cssSelector("li.select2-results__option:nth-child(2)");
    By comment = By.cssSelector("#ACIKLAMA");
    By kalemBox = By.cssSelector("#select2-KALEM-container");
    By aksesuarBox = By.cssSelector("#select2-AKSESUAR-container");
    By addKalem = By.cssSelector("div.col-md-6:nth-child(1) > div:nth-child(1) > div:nth-child(2) > button:nth-child(1)");
    By addAksesuar = By.cssSelector("div.col-md-6:nth-child(2) > div:nth-child(1) > div:nth-child(2) > button:nth-child(1)");
    By saveButton = By.cssSelector(".btn-lg");

    public void workOrderPage() {
        driver.findElement(workOrderPage).click();
    }

    public void receiptPage() {
        driver.findElement(receiptPage).click();
    }


    public void addNewReceipt() throws InterruptedException {
        driver.findElement(addNewReceipt).click();

        driver.findElement(stockBox).click();
        WebElement enter = driver.findElement(stockField);
        enter.click();
        Thread.sleep(1000);
        enter.sendKeys("MeetSun");
        Thread.sleep(2000);
        enter.sendKeys(Keys.ENTER);
        Thread.sleep(1000);
        WebElement sendComment = driver.findElement(By.cssSelector("#ACIKLAMA"));
        sendComment.click();
        sendComment.sendKeys("DENEME");

        driver.findElement(kalemBox).click();
        WebElement kalemBoxField = driver.findElement(By.cssSelector(".select2-search__field"));
        kalemBoxField.click();
        Thread.sleep(1000);
        kalemBoxField.sendKeys("MeetSun");
        Thread.sleep(2000);
        kalemBoxField.sendKeys(Keys.ENTER);

        driver.findElement(aksesuarBox).click();
        WebElement accessoryField = driver.findElement(By.cssSelector(".select2-search__field"));
        accessoryField.click();
        Thread.sleep(1000);
        accessoryField.sendKeys("MeetSun");
        Thread.sleep(2000);
        accessoryField.sendKeys(Keys.ENTER);

        driver.findElement(addKalem).click();
        WebElement amountKalem = driver.findElement(By.cssSelector("#table_kalemler > tbody:nth-child(2) > tr:nth-child(1) > td:nth-child(3) > div:nth-child(1) > input:nth-child(1)"));
        amountKalem.click();
        amountKalem.clear();
        amountKalem.sendKeys("2");

        Thread.sleep(2000);
        driver.findElement(addAksesuar).click();
        WebElement aksesuarAmount = driver.findElement(By.cssSelector("#table_aksesuarlar > tbody:nth-child(2) > tr:nth-child(1) > td:nth-child(3) > div:nth-child(1) > input:nth-child(1)"));
        aksesuarAmount.click();
        aksesuarAmount.clear();
        aksesuarAmount.sendKeys("3");

        driver.findElement(saveButton).click();
    }

    public void checkAllReceipt() {
        elementHelper.checkVisible(By.cssSelector("tr.odd:nth-child(1) > td:nth-child(3)"));
    }
}
