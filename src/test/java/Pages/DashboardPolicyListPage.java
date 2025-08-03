package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardPolicyListPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardPolicyListPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By policyListPage = By.cssSelector("div.col-md-6:nth-child(4) > a:nth-child(2) > div:nth-child(1)");
    By newPolicyButton = By.cssSelector("#btn_YeniPolice");
    By selectVehicle = By.cssSelector("label.scaled2");
    By selectVehicleBox = By.cssSelector("#select2-ARAC-container");
    By selectVehicleField = By.cssSelector(".select2-search__field");
    By selectVehicleVolkswagenPOLO = By.cssSelector("li.select2-results__option:nth-child(3)");
    By insuranceCompanyBox = By.cssSelector("#select2-SIRKET_ID-container");
    By insuranceCompanyField = By.cssSelector(".select2-search__field");
    By insuranceCompanySelectDenemeSigortaci = By.cssSelector("li.select2-results__option:nth-child(4)");
    By policyType = By.cssSelector("#DivPolice > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(2) > select:nth-child(2)");
    By selectTrafficInsurance = By.cssSelector("#DivPolice > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(2) > select:nth-child(2) > option:nth-child(4)");
    By policyNo = By.cssSelector("#POLICENUMARA");
    By policySubject = By.cssSelector("#KONU");
    By totalInsuranceCost = By.cssSelector("#TOPLAM_SIGORTA_BEDELI");
    By paymentType = By.cssSelector("#ODEMETIPI");
    By selectPaymentInstallment = By.cssSelector("#ODEMETIPI > option:nth-child(2)");
    By installmentAmount = By.cssSelector("#InputTaksitTutar");
    By addInstallmentAmountButon = By.cssSelector("#btnTaksitEkle");
    By saveButton = By.cssSelector("button.btn-instagram:nth-child(1)");
    By searchInstallment = By.cssSelector("input.form-control-sm");
    By primCoverageFee = By.cssSelector("#PRIM_TEMINAT_BEDELI");
    public void policyListPage() {
        driver.findElement(policyListPage).click();
    }

    public void addNewPolicy() {
        driver.findElement(newPolicyButton).click();
    }

    public void writeInformationForPolicy() {
        driver.findElement(selectVehicle).click();
        driver.findElement(selectVehicleBox).click();
        driver.findElement(selectVehicleField).click();
        driver.findElement(selectVehicleVolkswagenPOLO).click();

        driver.findElement(insuranceCompanyBox).click();
        driver.findElement(insuranceCompanyField).click();
        driver.findElement(insuranceCompanySelectDenemeSigortaci).click();

        driver.findElement(policyType).click();
        driver.findElement(selectTrafficInsurance).click();

        driver.findElement(policyNo).click();
        elementHelper.sendKey(policyNo,"99999");

        driver.findElement(policySubject).click();
        elementHelper.sendKey(policySubject,"Volkswagen Sigortası");

        driver.findElement(totalInsuranceCost).click();
        elementHelper.sendKey(totalInsuranceCost,"60000");

        driver.findElement(primCoverageFee).click();
        elementHelper.sendKey(primCoverageFee,"5000");

        driver.findElement(paymentType).click();
        driver.findElement(selectPaymentInstallment).click();

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,1860)");

        driver.findElement(installmentAmount).click();
        elementHelper.sendKey(installmentAmount,"10000");


        driver.findElement(addInstallmentAmountButon).click();
        driver.findElement(addInstallmentAmountButon).click();
        driver.findElement(addInstallmentAmountButon).click();
        driver.findElement(addInstallmentAmountButon).click();
        driver.findElement(addInstallmentAmountButon).click();
        driver.findElement(addInstallmentAmountButon).click();
    }

    public void checkAllPolicy() {
        driver.findElement(saveButton).click();
        driver.findElement(policyListPage).click();

        driver.findElement(searchInstallment).click();
        elementHelper.sendKey(searchInstallment,"Volkswagen");
    }
}
