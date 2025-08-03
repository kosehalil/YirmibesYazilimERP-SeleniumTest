package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

import java.security.Key;

public class DashboardFinanceListPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardFinanceListPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By collectionApprovalReject = By.cssSelector("div.col-md-6:nth-child(3) > a:nth-child(2) > div:nth-child(1)");
    By dropdownMenu = By.cssSelector("#tahsilat_listesi > tbody > tr:nth-child(1) > td.borderless > div > button");
    By rejectButton = By.cssSelector("div[class='dropdown-menu show'] a[title='Red']");
    By whyRejectBox = By.cssSelector("body > div.sweet-alert.show-input.showSweetAlert.visible > div.form-group > input");
    By yesButtonBox = By.cssSelector(".confirm.btn.btn-lg.btn-primary");
    By okButton = By.xpath("//button[@class='confirm btn btn-lg btn-primary __copy-css-selector-highlighted']");
    By collectionList = By.cssSelector("body > div:nth-child(10) > div:nth-child(1) > div:nth-child(2) > div:nth-child(2) > a:nth-child(2) > div:nth-child(1)");
    By dropdownMenuReject= By.cssSelector("#ust_filtre");
    By dropdawnMenuSelectReject = By.cssSelector("#ust_filtre > option:nth-child(3)");
    By writeToPdf =By.cssSelector("button[class='btn btn-secondary buttons-pdf buttons-html5'] span");


    public void backPage() {
        driver.navigate().back();
        driver.findElement(collectionApprovalReject).click();
    }

    public void approvalRejectCollection() {
        driver.findElement(dropdownMenu).click();
        driver.findElement(rejectButton).click();

        driver.findElement(whyRejectBox).click();
        elementHelper.sendKey(whyRejectBox,"TEST-RED");

        driver.findElement(yesButtonBox).click();
        /*
        driver.findElement(okButton).click();
         */
        driver.navigate().refresh();
    }

    public void listCollectionPage() {
        driver.findElement(dropdownMenuReject).click();
        driver.findElement(dropdawnMenuSelectReject).click();
        driver.findElement(writeToPdf).click();
    }
}
