package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;

public class DashboardWorkOrderListPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardWorkOrderListPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By workOrderListPage = By.cssSelector("div.col-md-6:nth-child(3) > a:nth-child(2) > div:nth-child(1)");
    By addExcelWorkOrder = By.cssSelector("div.col-2:nth-child(1) > div:nth-child(1) > a:nth-child(1)");
    By selectCari = By.cssSelector("#select2-CARI-container");
    By selectProject = By.cssSelector("#select2-PROJE_KODU-container");
    By montajDahil = By.cssSelector("#MONTAJ_DAHIL");
    By kdvDahil = By.cssSelector("#KDV_DAHILMI");
    By documentNo = By.cssSelector("#BELGE_NO");
    By comment =By.cssSelector("#ACIKLAMA");
    By selectStock = By.cssSelector("#select2-STOK-container");
    By amount = By.cssSelector("#MIKTAR");
    By price = By.cssSelector("#FIYAT");
    By KDV = By.cssSelector("#KDV_ORAN");
    By saveButton = By.cssSelector("a.btn");
    By saveButton2 = By.cssSelector(".btn-instagram");
    By confirmButton = By.cssSelector(".confirm");

    public void workOrderListPage() {
        driver.findElement(workOrderListPage).click();
    }

    public void addExcelWorkOrder() {
        driver.findElement(addExcelWorkOrder).click();
    }

    public void excelWorkOrder() throws InterruptedException, AWTException {
        driver.findElement(selectCari).click();
        WebElement cariField = driver.findElement(By.cssSelector("body > span > span > span.select2-search.select2-search--dropdown > input"));
        cariField.click();
        Thread.sleep(1000);
        cariField.sendKeys("Deneme Carisi");
        Thread.sleep(2000);
        cariField.sendKeys(Keys.ENTER);

        driver.findElement(selectProject).click();
        WebElement projectField = driver.findElement(By.cssSelector("body > span > span > span.select2-search.select2-search--dropdown > input"));
        projectField.click();
        Thread.sleep(1000);
        projectField.sendKeys("PROJE5");
        Thread.sleep(1000);
        projectField.sendKeys(Keys.ENTER);
        driver.findElement(montajDahil).click();
        driver.findElement(kdvDahil).click();

        driver.findElement(documentNo).click();
        elementHelper.sendKey(documentNo,"90001");
        driver.findElement(comment).click();
        elementHelper.sendKey(comment,"Deneme-TEST");


        WebElement selectStock =driver.findElement(By.cssSelector("#select2-STOK-container"));
        selectStock.click();
        WebElement selectStockField = driver.findElement(By.cssSelector(".select2-search__field"));
        selectStockField.click();
        Thread.sleep(1000);
        selectStockField.sendKeys("MeetSun Ekran");
        Thread.sleep(1000);
        selectStockField.sendKeys(Keys.ENTER);

        driver.findElement(amount).click();
        driver.findElement(amount).clear();
        elementHelper.sendKey(amount,"5");

        driver.findElement(price).click();
        elementHelper.sendKey(price,"100");
        driver.findElement(KDV).click();
        elementHelper.sendKey(KDV,"7");

        /*
        File file = new File("C:\\Users\\Halil Köse\\Desktop\\deneme.xlsx");
         */

        // web sayfasinda "dosyayi sec" kismini bulduk
        WebElement chooseFile = driver.findElement(By.xpath("//*[@id=\"file\"]"));

        // dosya sec'e gitmek icin Actions kullandik
        Actions actions = new Actions(driver);
        actions.click(chooseFile).perform();

        // Robot sinifini kullandik (nedenine bak)
        Robot robot = new Robot();

        // dosya sayfasinin gelmesini beklettik
        robot.delay(2000);

        // dosyanin yolunu panoya kopyalayacagiz
        StringSelection stringSelection = new StringSelection("C:\\Users\\Halil Köse\\Desktop\\isEmri.xlsx");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
        robot.delay(1000);

        // yukarida kopyaladigimiz dosya yolunu " CTRL + V " yapacagiz
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyRelease(KeyEvent.VK_V);

        // " CTRL+V " ile yapistirdigimiz dosya yolunu " ENTER " ile gönderecegiz
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        Thread.sleep(2000);

        /*
        chooseFile.sendKeys("C:\\Users\\Halil Köse\\Desktop\\deneme.xlsx");
        WebElement uploadFile = driver.findElement(By.cssSelector("input[type='file']"));
         */

    }

    public void excelPage() throws InterruptedException {
        driver.findElement(saveButton).click();
        driver.findElement(saveButton2).click();
        Thread.sleep(1000);
        driver.findElement(confirmButton).click();
    }
}
