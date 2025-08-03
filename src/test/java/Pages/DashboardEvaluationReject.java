package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardEvaluationReject {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardEvaluationReject(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By anyRequest = By.cssSelector("tbody tr:nth-child(8) td:nth-child(1)");
    By rejectSelectedRequest = By.cssSelector(".btn-danger");
    By whyRejectDescription = By.cssSelector("#RedAciklama");
    By redButtonBox = By.cssSelector("#gor_modal_div > div:nth-child(3) > button:nth-child(1)");

    public void rejectRequest() throws InterruptedException {
        driver.findElement(anyRequest).click();
        driver.findElement(rejectSelectedRequest).click();

        Thread.sleep(1000);
        driver.findElement(whyRejectDescription).click();
        Thread.sleep(1000);
        elementHelper.sendKey(whyRejectDescription,"REDDEDİLDİ");
        Thread.sleep(1000);
        driver.findElement(redButtonBox).click();

    }
}
