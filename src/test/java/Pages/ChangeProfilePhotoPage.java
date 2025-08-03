package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

public class ChangeProfilePhotoPage {

    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public ChangeProfilePhotoPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By profilePhotoMenu = By.cssSelector(".rounded-circle");
    By profilePhotoDropdown = By.cssSelector("a.dropdown-item:nth-child(8)");
    By chooseProfilePhoto = By.cssSelector("input.btn");
    By saveButton = By.cssSelector("body > div.wrapper > div > div:nth-child(2) > div > div > div > div > form > div > div > button");

    public void profilePhoto() {
        driver.findElement(profilePhotoMenu).click();
    }

    public void changePhotoPage() throws AWTException, InterruptedException {
        driver.findElement(profilePhotoDropdown).click();

        // web sayfasindan "resimi sec" kismini bulduk
        WebElement choosePhoto = driver.findElement(By.xpath("/html/body/div[4]/div/div[2]/div/div/div/div/form/fieldset/div/div/input"));

        // dosya sec'e gitmek icin Action kullandik
        Actions actions = new Actions(driver);
        actions.click(choosePhoto).perform();

        // Robot sinifini kullandik
        Robot robot = new Robot();
        robot.delay(2000);

        // resimin yolunu panoya kopyalayacagiz
        StringSelection stringSelection = new StringSelection("C:\\Users\\Halil Köse\\Desktop\\yirmibesYazilim.png");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
        robot.delay(1000);

        // yukarida kopyaladigimiz dosya yolunu " CTRL + V " yapacagiz
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyRelease(KeyEvent.VK_V);

        // " CTRL + V  " ile yapistirdigimiz yolu "ENTER" ile gönderecez
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        Thread.sleep(2000);

    }

    public void checkProfilPhoto() {
        driver.findElement(saveButton).click();
        driver.navigate().refresh();

    }
}
