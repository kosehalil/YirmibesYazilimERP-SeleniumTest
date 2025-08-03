package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardPersonelSelectReasonPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardPersonelSelectReasonPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By personalSelectReasonBox = By.cssSelector("div.col-md-6:nth-child(17) > a:nth-child(2) > div:nth-child(1)");
    By addNewBox = By.cssSelector(".pull-left > button:nth-child(1)");
    By personalSelectReason = By.cssSelector("#SEBEP_ACIKLAMA");
    By personelSelectReasonType = By.cssSelector("select#SEBEP_TIP");
    By saveButton = By.cssSelector("/html/body/div[4]/div/div[3]/div/div/div[2]/div/div[4]/div[2]/button");


    public void personelSelectReasonPage() {
        driver.findElement(personalSelectReasonBox).click();
        driver.findElement(addNewBox).click();
    }

    public void writeInformation() throws InterruptedException {

        driver.findElement(personalSelectReason).click();
        elementHelper.sendKey(personalSelectReason,"TEST");
        driver.findElement(personelSelectReasonType).click();
        Thread.sleep(1000);
    }

    public void personelSelectReason() throws InterruptedException {
        Thread.sleep(1000);
        driver.quit();
    }
}
