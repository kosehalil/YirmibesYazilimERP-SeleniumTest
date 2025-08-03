package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class StopFinishReasonPage {
    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public StopFinishReasonPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By technicalServiceBox = By.cssSelector("div.col-md-6:nth-child(11) > a:nth-child(2) > div:nth-child(1) > div:nth-child(2) > h3:nth-child(1) > b:nth-child(1)");
    By stopFinsihBox = By.xpath("/html/body/div[4]/div/b/div/div/a/div");
    By newReasonBox = By.cssSelector(".col-3 > button:nth-child(1)");
    By reasonBox = By.id("//*[@id=\"SebepAdi\"]");
    By reasonTypeBox = By.xpath("//select[@id='Tamamlandi']");
    By reasonTypeFinish = By.cssSelector("#Tamamlandi > option:nth-child(3)");
    By reasonTypeStoped = By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/div/div[3]/select/option[2]");

    public void stopFinishReason() {
        driver.findElement(technicalServiceBox).click();
        driver.findElement(stopFinsihBox).click();

    }

    public void newReason() {
        driver.findElement(newReasonBox).click();
    }


    public void writeReasonInformation() throws InterruptedException {

        Thread.sleep(1000);
        WebElement sebepAdi = driver.findElement(By.xpath("//*[@id=\"SebepAdi\"]"));
        Actions actions = new Actions(driver);
        actions.click(sebepAdi).perform();
        sebepAdi.sendKeys("deneme");
    }

    public void checkReason() throws InterruptedException {
        Thread.sleep(1000);
        driver.quit();
    }
}
