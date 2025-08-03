package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class UserLoginLogoutRecordsLogsPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public UserLoginLogoutRecordsLogsPage(WebDriver driver){
        this.driver = driver;
        this.elementHelper= new ElementHelper(driver);
        this.wait =new WebDriverWait(driver,10);
    }

    By reportPage = By.cssSelector("div.col-md-6:nth-child(8) > a:nth-child(2) > div:nth-child(1)");
    By userLoginLogoutRecords = By.cssSelector("div.col-md-6:nth-child(7) > a:nth-child(2) > div:nth-child(1)");
    By selectRecordValue = By.cssSelector("select.form-control");
    By select100Value=By.cssSelector("select.form-control > option:nth-child(4)");
    By writeToExcel = By.cssSelector("button.btn-secondary:nth-child(2)");
    By writeToPdf = By.cssSelector("button.btn:nth-child(4)");

    public void reportPage() {
        driver.findElement(reportPage).click();
    }

    public void userLoginLogoutRecordsPage() {
        driver.findElement(userLoginLogoutRecords).click();
    }

    public void writeToPDForEXCEL() throws InterruptedException {
        driver.findElement(selectRecordValue).click();
        driver.findElement(select100Value).click();

        /* simdilik butonla yapacagim aksam burayi EXCEL'den veri yazdirma olarak düzelt
        driver.findElement(writeToExcel).click();
         */
        Thread.sleep(2000);
        driver.findElement(writeToPdf).click();
    }
}
