package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardExportFileOperationPage {
    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardExportFileOperationPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By fileOperationPage = By.cssSelector("div.col-md-6:nth-child(3) > a:nth-child(2) > div:nth-child(1)");
    By newFileBox= By.cssSelector(".btn-sm");
    By clickDropdownButton = By.cssSelector(".select2-selection__arrow > b:nth-child(1)");
    By cariField= By.cssSelector(".select2-search__field");
    By denemeCari = By.cssSelector("li.select2-results__option:nth-child(2)");

    public void fileOperationPage() {
        driver.findElement(fileOperationPage).click();
    }

    public void newFile() {
        driver.findElement(newFileBox).click();
    }

    public void writeFileInformation() throws InterruptedException {

        driver.findElement(clickDropdownButton).click();
        driver.findElement(cariField).click();
        driver.findElement(denemeCari).click();
        Thread.sleep(1000);
    }

    public void checkAllExport() throws InterruptedException {
        Thread.sleep(1000);
    }
}
