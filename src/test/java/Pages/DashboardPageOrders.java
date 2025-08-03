package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardPageOrders {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;


    By loginButton = By.xpath("//*[@id=\"btngiris\"]");
    By usernameField = By.cssSelector("#kul_ad");
    By passwordField = By.cssSelector("#sifre");
    By serviceBuyingButton = By.cssSelector("body > div.wrapper > div > div:nth-child(6) > div:nth-child(1) > a > div");
    By orderTransections = By.cssSelector("body > div.wrapper > div > div:nth-child(2) > div:nth-child(5) > a > div");


    public DashboardPageOrders(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    public void approvalRejectPage() {
        // GIRIS YAPTI
        driver.findElement(usernameField).click();
        elementHelper.sendKey(usernameField,"admin");
        driver.findElement(passwordField).click();
        // SIFREYI PAYLASIRKEN GIZLE
        elementHelper.sendKey(passwordField,"741852");
        driver.findElement(loginButton).click();
        // ONAY - RED SAYFASINA GELECEK
        driver.findElement(serviceBuyingButton).click();
        driver.findElement(orderTransections).click();
    }

}
