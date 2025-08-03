package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardDepartmentPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardDepartmentPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By departmentBox= By.xpath("//a[@href='/Tanimlar/Departman']//div[contains(@class,'widget-bg-color-icon card-box')]//div[@class='text-right']//h3[@class='text-dark']");
    By newDepartmentBox = By.xpath("//a[@class='btn btn-default btn-md waves-effect waves-light m-b-20 btn-sm']");
    By departmentCode = By.xpath("//input[@id='departman_kod']");
    By departmentName =By.xpath("//input[@id='departman_ad']");
    By saveBox = By.xpath("//button[@class='btn btn-instagram']");
    By yesButton = By.cssSelector(".sa-confirm-button-container");
    By yesBox = By.cssSelector(".confirm");
    By yes = By.xpath("/html/body/div[8]/div[7]/div/button");

    public void departmentPage() {
        driver.findElement(departmentBox).click();
    }

    public void newDepartment() {
        driver.findElement(newDepartmentBox).click();
    }

    public void createNewDepartment() throws InterruptedException {
        driver.findElement(departmentCode).click();
        elementHelper.sendKey(departmentCode,"Selenium Testi");

        driver.findElement(departmentName).click();
        elementHelper.sendKey(departmentName,"Yazılım");

        Thread.sleep(1000);
        driver.findElement(saveBox).click();
        Thread.sleep(1000);
        driver.findElement(yes).click();
        //driver.findElement(By.xpath("//p[@class='lead text-muted ']")).sendKeys(Keys.RETURN);
    }


}
