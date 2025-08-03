package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardDynamicReportsPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardDynamicReportsPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By dynamicReportsBox = By.cssSelector("body > div.wrapper > div > div:nth-child(6) > div:nth-child(9) > a > div");
    By newReport = By.cssSelector("#btn_filter");
    By reportName= By.xpath("/html/body/div[4]/div/div[2]/div/div[1]/div/div/div/div[2]/div[2]/p");
    By reportComment = By.xpath("/html/body/div[4]/div/div[2]/div/div[1]/div/div/div/div[3]/div[2]/p");
    By createReportButton = By.cssSelector("#btnraporolustur");

    public void dynamicReportsPage() {
        driver.findElement(dynamicReportsBox).click();
    }

    public void addNewReports() {
        driver.findElement(newReport).click();
    }

    public void prepareReports(){

        try {
            driver.findElement(reportName).click();
            elementHelper.sendKey(reportName,"HATA-DENEME");
            driver.findElement(reportComment).click();
            elementHelper.sendKey(reportComment,"HATA-TESTİ");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public void errorButton() throws InterruptedException {

        driver.findElement(createReportButton).click();
        Thread.sleep(3000);
        driver.navigate().refresh();

    }
}
