package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardServiceType {
    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardServiceType(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By technicalServiceBox = By.xpath("//a[@href='/TeknikServis/Menu']//div[contains(@class,'widget-bg-color-icon card-box')]//div[@class='text-right']//h3[@class='text-dark']");
    By serviceType = By.cssSelector("body > div:nth-child(10) > div:nth-child(1) > div:nth-child(3) > div:nth-child(3) > a:nth-child(2) > div:nth-child(1) > div:nth-child(3)");
    By addNewServiceBox = By.cssSelector("button[onclick='YeniServisTipiKayitModal()']");
    By serviceTypeName = By.xpath("//*[@id=\"ServisTipi\"]");
    By explanation = By.cssSelector("#Aciklama");
    By saveButton = By.cssSelector("#div_kaydet > button");
    By technicalService11 =By.cssSelector(".odd > td:nth-child(2)");
    By technicalService12 = By.cssSelector(".even > td:nth-child(2)");
    By writeToPdf = By.cssSelector("#personellistesitbl_wrapper > div.dt-buttons.btn-group > button.btn.btn-secondary.buttons-pdf.buttons-html5 > span");

    public void serviceTypePage() {
        driver.findElement(technicalServiceBox).click();
        driver.findElement(serviceType).click();

    }

    public void addNewService() {
        driver.findElement(addNewServiceBox).click();
    }

    public void writeServiceInformation() throws InterruptedException {
        Thread.sleep(500);
        driver.findElement(serviceTypeName).click();
        elementHelper.sendKey(serviceTypeName,"Teknik Servis-7");
        Thread.sleep(500);
        driver.findElement(explanation).click();
        elementHelper.sendKey(explanation,"Selenium Deneme");
        Thread.sleep(500);
        driver.findElement(saveButton).click();
    }

    public void checkAllService() throws InterruptedException {
        Thread.sleep(1000);
        elementHelper.checkVisible(technicalService11);
        Thread.sleep(1000);
        elementHelper.checkVisible(technicalService12);
    }
}
