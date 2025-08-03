package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardManuelWorkOrderListPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardManuelWorkOrderListPage(WebDriver driver){
        this.driver=driver;
        this.elementHelper=new ElementHelper(driver);
        this.wait= new WebDriverWait(driver,10);
    }

    By manuelWorkOrderPage = By.cssSelector("div.col-lg-4:nth-child(2) > a:nth-child(2) > div:nth-child(1)");
    By clickCariBox = By.cssSelector("#select2-CARI-container");
    By documentNo = By.cssSelector("#BELGE_NO");
    By project = By.cssSelector("#select2-PROJE_KODU-container");
    By comment = By.cssSelector("#ACIKLAMA");
    By stock = By.cssSelector("#select2-STOK-container");
    By amount = By.cssSelector("#MIKTAR");
    By price = By.cssSelector("#FIYAT");
    By kdvValue = By.cssSelector("#KDV_ORAN");
    By kdvActive = By.cssSelector("#KDV_DAHILMI");
    By component = By.cssSelector("#select2-KALEM-container");
    By componentAmount = By.cssSelector("#kalemmiktar");
    By addButton = By.cssSelector(".btn-danger");
    By saveButton = By.cssSelector(".btn-instagram");
    By yesButton = By.cssSelector(".confirm");

    public void manuelWorkOrder() {
        driver.findElement(manuelWorkOrderPage).click();
    }

    public void writeInformationForManuelWorkOrder() throws InterruptedException {

        driver.findElement(clickCariBox).click();
        WebElement selectCari = driver.findElement(By.cssSelector(".select2-search__field"));
        selectCari.click();
        Thread.sleep(500);
        selectCari.sendKeys("Deneme Carisi");
        Thread.sleep(500);
        selectCari.sendKeys(Keys.ENTER);

        driver.findElement(documentNo).click();
        elementHelper.sendKey(documentNo,"9001");

        driver.findElement(project).click();
        WebElement selectProject = driver.findElement(By.cssSelector(".select2-search__field"));
        selectProject.click();
        Thread.sleep(500);
        selectProject.sendKeys("PROJE5");
        Thread.sleep(500);
        selectProject.sendKeys(Keys.ENTER);
        driver.findElement(comment).click();
        elementHelper.sendKey(comment,"Deneme Aciklamasi");
        driver.findElement(kdvActive).click();

        driver.findElement(stock).click();
        WebElement selectStock = driver.findElement(By.cssSelector(".select2-search__field"));
        selectStock.click();
        Thread.sleep(1000);
        selectStock.sendKeys("FLEXYPOS BARKOD READER");
        Thread.sleep(1000);
        selectStock.sendKeys(Keys.ENTER);

        Thread.sleep(1000);
        driver.findElement(amount).click();
        elementHelper.sendKey(amount,"3");
        Thread.sleep(1000);
        driver.findElement(price).click();
        elementHelper.sendKey(price,"234");
        Thread.sleep(1000);
        driver.findElement(kdvValue).click();
        elementHelper.sendKey(kdvValue,"16");

        driver.findElement(component).click();
        WebElement componentStock = driver.findElement(By.cssSelector(".select2-search__field"));
        componentStock.click();
        Thread.sleep(1000);
        componentStock.sendKeys("FLEXYPOS EKRAN");
        Thread.sleep(1000);
        componentStock.sendKeys(Keys.ENTER);
        Thread.sleep(1000);
        driver.findElement(componentAmount).click();
        elementHelper.sendKey(componentAmount,"2");
        Thread.sleep(1000);
        driver.findElement(addButton).click();
    }

    public void checkWorkOrderList() throws InterruptedException {
        driver.findElement(saveButton).click();
        Thread.sleep(1000);
        driver.findElement(yesButton).click();

        elementHelper.checkVisible(By.cssSelector(".odd > td:nth-child(7)"));
    }
}
