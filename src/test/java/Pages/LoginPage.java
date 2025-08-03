package Pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class LoginPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;


    By loginButton = By.xpath("//*[@id=\"btngiris\"]");
    By usernameField = By.cssSelector("#kul_ad");
    By passwordField = By.cssSelector("#sifre");
    By errorMessageForEmptyField = By.cssSelector("");
    By errorMessageForEmptyPassword = By.cssSelector("");
    By homePageText = By.cssSelector("body > div.wrapper > div > div:nth-child(2) > div:nth-child(1) > ol > li");
    By ofisBox = By.cssSelector("body > div.wrapper-page > div > div.panel-heading > h4 > strong");
    By errorMessageFalseLogin = By.cssSelector("#hatamesaj");
    By demo21 = By.cssSelector("#Sirket > option:nth-child(2)");
    public LoginPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);

    }

    public void adminLoginPage() {
        driver.get("https://webapp.yirmibes.net/Giris/");
    }

    public void adminWriteUsername(String username) {
        driver.findElement(usernameField).click();
        elementHelper.sendKey(usernameField,"admin");
    }

    public void adminWritePassword(String password) {
        driver.findElement(passwordField).click();
        // PAYLASIRKEN BURAYI DEGISTIR
        elementHelper.sendKey(passwordField,"******");
    }

    public void adminClickLoginButton() {
        driver.findElement(loginButton).click();
    }


    public void chechSuccesfullLogin() {
        elementHelper.checkVisible(homePageText);
    }
}
