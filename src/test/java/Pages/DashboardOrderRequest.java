package Pages;

import io.cucumber.java.zh_tw.並且;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardOrderRequest {
    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardOrderRequest(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By orderRequestBox = By.cssSelector("body > div.wrapper > div > div:nth-child(2) > div:nth-child(1) > a > div");
    By addNewOrderBox = By.cssSelector(".btn.btn-default.btn-md.waves-effect.waves-light.m-b-20.btn-sm");
    By selectStock = By.cssSelector("#select2-MALZEME_ADI-container");
    By selectORDER111= By.cssSelector("#select2-MALZEME_ADI-results > li:nth-child(2)");
    By selectORDER112= By.cssSelector("#select2-MALZEME_ADI-results > li:nth-child(3)");
    By selectORDER113= By.cssSelector("#select2-MALZEME_ADI-results > li:nth-child(4)");
    By comment = By.cssSelector("#TALEP_ACIKLAMA");
    By amount = By.cssSelector("#MIKTAR");
    By notBox1 = By.cssSelector("#Notlar");
    By notBox2 = By.cssSelector("#Notlar2");
    By addList = By.cssSelector(".m-b-5");
    By createRequest = By.cssSelector(".btn-instagram");
    By writeToPDF = By.cssSelector("button.btn:nth-child(4) > span:nth-child(1)");

    public void orderRequestPage() {
        driver.findElement(orderRequestBox).click();
    }


    public void addNewOrderRequest() {
        driver.findElement(addNewOrderBox).click();
    }

    public void writeOrderRequestInformation() {
        driver.findElement(selectStock).click();
        driver.findElement(selectORDER111).click();
        driver.findElement(comment).click();
        elementHelper.sendKey(comment,"TEST");
        driver.findElement(amount).click();
        elementHelper.sendKey(amount,"1");
        driver.findElement(notBox1).click();
        elementHelper.sendKey(notBox1,"TEST");
        driver.findElement(notBox2).click();
        elementHelper.sendKey(notBox2,"TEST");

        driver.findElement(addList).click();

        driver.navigate().refresh();

    }

    public void addOrderTwo() {
        driver.findElement(selectStock).click();
        driver.findElement(selectORDER112).click();
        driver.findElement(comment).click();
        elementHelper.sendKey(comment,"TEST");
        driver.findElement(amount).click();
        elementHelper.sendKey(amount,"1");
        driver.findElement(notBox1).click();
        elementHelper.sendKey(notBox1,"TEST");
        driver.findElement(notBox2).click();
        elementHelper.sendKey(notBox2,"TEST");

        driver.findElement(addList).click();
        driver.navigate().refresh();
    }

    public void addOrderThree() {
        driver.findElement(selectStock).click();
        driver.findElement(selectORDER113).click();
        driver.findElement(comment).click();
        elementHelper.sendKey(comment,"TEST");
        driver.findElement(amount).click();
        elementHelper.sendKey(amount,"1");
        driver.findElement(notBox1).click();
        elementHelper.sendKey(notBox1,"TEST");
        driver.findElement(notBox2).click();
        elementHelper.sendKey(notBox2,"TEST");

        driver.findElement(addList).click();
        driver.navigate().refresh();

        driver.findElement(createRequest).click();
    }

    public void checkAllOrders() {
        //driver.findElement(writeToPDF).click();
    }
}

