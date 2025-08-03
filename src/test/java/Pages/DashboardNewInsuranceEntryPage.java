package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

import javax.swing.*;

public class DashboardNewInsuranceEntryPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardNewInsuranceEntryPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By newInsuranceEntryPage = By.cssSelector("div.col-lg-4:nth-child(1) > a:nth-child(2) > div:nth-child(1)");
    By selectPersonInsurance = By.cssSelector("label.scaled3");
    By selectPersonBox = By.cssSelector("#select2-SAHIS-container");
    By selectPersonField = By.cssSelector(".select2-search__field");
    By selectPersonHalil =By.cssSelector("li.select2-results__option:nth-child(4)");
    By selectCompany = By.cssSelector("#select2-SIRKET_ID-container");
    By selectCompanyField = By.cssSelector(".select2-search__field");
    By selectDenemeSigortaci = By.cssSelector("li.select2-results__option:nth-child(4)");
    By policyType = By.cssSelector("#DivPolice > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(2) > select:nth-child(2)");
    By policyTypeSelect = By.cssSelector("#DivPolice > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(2) > select:nth-child(2) > option:nth-child(5)");
    By policyNumber = By.cssSelector("#POLICENUMARA");
    By policySubject = By.cssSelector("#KONU");
    By totalInsuranceAmount = By.cssSelector("#TOPLAM_SIGORTA_BEDELI");
    By paymentType = By.cssSelector("#ODEMETIPI");
    By selectInstallment = By.cssSelector("#ODEMETIPI > option:nth-child(2)");
    By primCoverageFee = By.cssSelector("#PRIM_TEMINAT_BEDELI");
    By amount = By.cssSelector("#InputTaksitTutar");
    By addButton = By.cssSelector("#btnTaksitEkle");
    By saveButton = By.cssSelector("button.btn-instagram:nth-child(1)");
    By policyList = By.cssSelector("div.col-md-6:nth-child(4) > a:nth-child(2) > div:nth-child(1)");
    By searchBox = By.cssSelector("input.form-control-sm");


    public void newInsuranceEntryPage() {
        driver.findElement(newInsuranceEntryPage).click();
    }

    public void addNewInsurancePerson() {
        driver.findElement(selectPersonInsurance).click();
        driver.findElement(selectPersonBox).click();
        driver.findElement(selectPersonField).click();
        driver.findElement(selectPersonHalil).click();

        driver.findElement(selectCompany).click();
        driver.findElement(selectCompanyField).click();
        driver.findElement(selectDenemeSigortaci).click();

        driver.findElement(policyType).click();
        driver.findElement(policyTypeSelect).click();

        driver.findElement(policyNumber).click();
        elementHelper.sendKey(policyNumber,"9001");

        WebElement enter = driver.findElement(By.cssSelector("#KONU"));
        enter.click();
        enter.sendKeys("Bireysel Sağlık Sigortası");
        enter.sendKeys(Keys.ENTER);

        /*
        driver.findElement(policySubject).click();
        elementHelper.sendKey(policySubject,"Bireysel Sağlık Sigortası");
         */

        driver.findElement(totalInsuranceAmount).click();
        elementHelper.sendKey(totalInsuranceAmount,"10000");

        driver.findElement(paymentType).click();
        driver.findElement(selectInstallment).click();

        driver.findElement(primCoverageFee).click();
        elementHelper.sendKey(primCoverageFee,"1000");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,1860)");

        driver.findElement(amount).click();
        elementHelper.sendKey(amount,"1000");
        driver.findElement(addButton).click();
        driver.findElement(addButton).click();
        driver.findElement(addButton).click();
        driver.findElement(addButton).click();
        driver.findElement(addButton).click();
        driver.findElement(addButton).click();
        driver.findElement(addButton).click();
        driver.findElement(addButton).click();
        driver.findElement(addButton).click();
        driver.findElement(addButton).click();

    }

    public void checkPeopleInsurance() {
        driver.findElement(saveButton).click();
        driver.findElement(policyList).click();

        driver.findElement(searchBox).click();
        elementHelper.sendKey(searchBox,"Bireysel Sağlık Sigortası");

        elementHelper.checkVisible(searchBox);
    }
}
