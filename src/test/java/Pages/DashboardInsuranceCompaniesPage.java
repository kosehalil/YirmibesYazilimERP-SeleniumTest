package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardInsuranceCompaniesPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardInsuranceCompaniesPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By insuranceCompaniesPage = By.cssSelector("div.col-md-6:nth-child(7) > a:nth-child(2) > div:nth-child(1)");
    By companyName = By.cssSelector("#Input_SirketUnvan");
    By companyAddress = By.cssSelector("#Input_Adres");
    By companyPhoneNumber = By.cssSelector("#Input_Telefon");
    By saveButton = By.cssSelector("#BtnKayit");

    public void insuranceCompaniesPage() {
        driver.findElement(insuranceCompaniesPage).click();
    }

    public void addNewInsuranceCompany() {
        driver.findElement(companyName).click();
        elementHelper.sendKey(companyName,"Deneme Sigortacı");

        driver.findElement(companyAddress).click();
        elementHelper.sendKey(companyAddress,"Aydın/Germencik");
        driver.findElement(companyPhoneNumber).click();
        elementHelper.sendKey(companyPhoneNumber,"05455555555");
    }

    public void checkInsuranceCompanies() {
        driver.findElement(saveButton).click();
        driver.navigate().refresh();
    }
}
