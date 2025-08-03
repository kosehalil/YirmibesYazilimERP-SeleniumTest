package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardServiceProductGroup {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardServiceProductGroup(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By technicalServiceBox = By.cssSelector("body > div:nth-child(10) > div:nth-child(1) > div:nth-child(6) > div:nth-child(11) > a:nth-child(2) > div:nth-child(1) > div:nth-child(3)");
    By productGroupBox = By.cssSelector("div.col-md-6:nth-child(4) > a:nth-child(2) > div:nth-child(1)");
    By newProductGroup = By.cssSelector(".col-3 > button:nth-child(1)");
    By productGroupField = By.cssSelector("#UrunGrupAdi");
    By description = By.cssSelector("#Aciklama");
    By saveButton = By.cssSelector("#div_kaydet > button");
    By writeToPDF = By.cssSelector("button.btn:nth-child(4) > span:nth-child(1)");
    By productGroupOne = By.cssSelector("#personellistesitbl > tbody > tr > td:nth-child(2)");
    public void productGroupPage() {
        driver.findElement(technicalServiceBox).click();
        driver.findElement(productGroupBox).click();
    }

    public void addNewProductGroup() {
        driver.findElement(newProductGroup).click();
    }

    public void writeInformation() throws InterruptedException {
        Thread.sleep(500);
        driver.findElement(productGroupField).click();
        elementHelper.sendKey(productGroupField,"Teknik Destek-4");
        Thread.sleep(500);
        driver.findElement(description).click();
        elementHelper.sendKey(description,"Test Deneme-4");
        Thread.sleep(500);
        driver.findElement(saveButton).click();
        Thread.sleep(500);
    }

    public void checkAllServicesProductGroup() {
        driver.navigate().refresh();
    }
}
