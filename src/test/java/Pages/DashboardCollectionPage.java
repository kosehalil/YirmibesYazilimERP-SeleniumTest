package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

import java.util.concurrent.TimeUnit;

public class DashboardCollectionPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardCollectionPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By financeBox = By.cssSelector("div.col-md-6:nth-child(5) > a:nth-child(2) > div:nth-child(1)");
    By collectionBox = By.cssSelector("div.col-lg-4:nth-child(1) > a:nth-child(2) > div:nth-child(1)");
    By collectionPage2= By.cssSelector("div.col-lg-4:nth-child(1) > a:nth-child(2) > div:nth-child(1)");
    By selectCari = By.cssSelector("#select2-CARI_KODU-container");
    By selectFieldCari = By.cssSelector(".select2-search__field");
    By selectFerhatSoykalCari = By.cssSelector("li.select2-results__option:nth-child(1)");
    By selectProject = By.cssSelector("#select2-PROJE_KODU-container");
    By selectProjectField = By.cssSelector(".select2-search__field");
    By selectGENELProject = By.cssSelector("li.select2-results__option:nth-child(1)");
    By cashBox = By.cssSelector("#NAKIT_TUTAR");
    By saveButton = By.cssSelector("button.btn:nth-child(4)");
    By yesButtonBox= By.cssSelector(".sa-confirm-button-container");
    By comment = By.cssSelector("#NAKIT_ACIKLAMA");


    public void financePage() {
        driver.findElement(financeBox).click();
        driver.findElement(collectionBox).click();
    }

    public void collectionPage() {
        driver.findElement(collectionPage2).click();

    }

    public void writeInformation() throws InterruptedException {
        driver.findElement(selectCari).click();
        driver.findElement(selectFieldCari).click();
        driver.findElement(selectFerhatSoykalCari).click();

        driver.findElement(selectProject).click();
        driver.findElement(selectProjectField).click();
        driver.findElement(selectGENELProject).click();

        driver.findElement(cashBox).click();
        elementHelper.sendKey(cashBox,"100");

        driver.findElement(saveButton).click();

        /*
        WebElement enter = driver.findElement(saveButton);
        enter.click();
        Thread.sleep(2000);
        driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);

         */

    }

    public void checkAllCollectionList() throws InterruptedException {

        Thread.sleep(1000);
        WebDriverWait wait = new WebDriverWait(driver, 2);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".sa-confirm-button-container")));
        Thread.sleep(2000);
        driver.findElement(yesButtonBox).click();
        driver.findElement(yesButtonBox).sendKeys(Keys.ENTER);
    }
}
