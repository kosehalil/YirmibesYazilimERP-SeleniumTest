package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

import java.util.concurrent.TimeUnit;

import static org.testng.AssertJUnit.assertEquals;

public class DashboardExportPageManage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    By offerPageBlueButton = By.xpath("/html[1]/body[1]/div[4]/div[1]/div[2]/div[1]/div[1]/div[1]/div[3]/div[1]/div[1]/table[1]/tbody[1]/tr[1]/td[15]/div[1]/button[1]");
    By rejectButtonForOffer = By.cssSelector("#employeetable > tbody > tr:nth-child(1) > td.text-center.p-0.m-0 > div > div > a.btn.btn-danger.dtmenum");
    By whyRejectForSaveButton=By.cssSelector(".modal-sm > div:nth-child(1) > div:nth-child(3) > button:nth-child(1)");
    By yesButtonForRejectOffer = By.xpath("/html/body/div[9]/div[7]/div/div");
    By noButtonForRejectOffer = By.cssSelector("#confirm btn btn-lg btn-primary");
    By rejectText = By.cssSelector(".lead");

    By yesButton = By.cssSelector("#la-ball-fall");
    By yesButton2 = By.xpath("/html/body/div[9]/div[7]/div/button");


    public DashboardExportPageManage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);

    }

    public void selectedRejectForOffer() throws InterruptedException {
        driver.findElement(offerPageBlueButton).click();
        driver.manage().timeouts().implicitlyWait(1, TimeUnit.SECONDS);
        Thread.sleep(1000);
        driver.findElement(rejectButtonForOffer).click();
        driver.manage().timeouts().implicitlyWait(1,TimeUnit.SECONDS);
        Thread.sleep(1000);
        driver.findElement(whyRejectForSaveButton).click();
        Thread.sleep(1000);
        driver.manage().timeouts().implicitlyWait(3,TimeUnit.SECONDS);
    }

    public void selectedApprovalForOffer() throws InterruptedException {

        driver.findElement(noButtonForRejectOffer).click();
        Thread.sleep(1000);

        WebElement NewNameAndSurnameText= driver.findElement(yesButton2);
        assertEquals(NewNameAndSurnameText,"Evet!");

        Thread.sleep(1000);
        WebElement yesButton = driver.findElement(yesButton2);
        Thread.sleep(1000);

        WebElement confirmButton = driver.findElement(By.cssSelector(".confirm"));
        Actions actions = new Actions(driver);
        actions.click(confirmButton).perform();
    }

    public void chechExportPage() {
        driver.navigate().refresh();
    }
}
