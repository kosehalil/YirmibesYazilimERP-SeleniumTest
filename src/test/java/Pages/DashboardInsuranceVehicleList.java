package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardInsuranceVehicleList {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardInsuranceVehicleList(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By vehicleListPageBox = By.cssSelector("div.col-md-6:nth-child(3) > a:nth-child(2) > div:nth-child(1)");
    By tradeMark = By.cssSelector("#MARKA");
    By model = By.cssSelector("#MODEL");
    By vehicleTypeBox = By.cssSelector("#ARACTUR");
    By vehicleTypeSelect = By.cssSelector("#ARACTUR > option:nth-child(5)");
    By vehicleColor = By.cssSelector("#RENK");
    By vehicleMileage = By.cssSelector("#KM");
    By vehicleMotorNo = By.cssSelector("#MOTOR_NO");
    By vehicleChassisNumber= By.cssSelector("#SASE_NO");
    By vehicleRegistrationPage = By.cssSelector("#KAYITLI_YER");
    By saveButton = By.cssSelector("#BtnKayit");
    By plaka = By.cssSelector("#PLAKA");

    public void vehicleListPage() {
        driver.findElement(vehicleListPageBox).click();
    }

    public void addNewVehicle() {
        driver.findElement(tradeMark).click();
        elementHelper.sendKey(tradeMark,"Volkswagen");

        driver.findElement(model).click();
        elementHelper.sendKey(model,"POLO");

        driver.findElement(vehicleTypeBox).click();
        driver.findElement(vehicleTypeSelect).click();

        driver.findElement(vehicleColor).click();
        elementHelper.sendKey(vehicleColor,"Gri");

        driver.findElement(vehicleMileage).click();
        elementHelper.sendKey(vehicleMileage,"19500");

        driver.findElement(plaka).click();
        elementHelper.sendKey(plaka,"09 AE 500");

        driver.findElement(vehicleMotorNo).click();
        elementHelper.sendKey(vehicleMotorNo,"9001");

        driver.findElement(vehicleChassisNumber).click();
        elementHelper.sendKey(vehicleChassisNumber,"9001");

        driver.findElement(vehicleRegistrationPage).click();
        elementHelper.sendKey(vehicleRegistrationPage,"Aydın/GERMENCİK");
    }

    public void checkVehicleList() {
        driver.findElement(saveButton).click();
    }
}
