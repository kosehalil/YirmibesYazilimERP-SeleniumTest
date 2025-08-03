package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.ElementHelper;

public class DashboardEvaluationRequest {
    WebDriver driver;
    ElementHelper elementHelper;
    WebDriverWait wait;

    public DashboardEvaluationRequest(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,10);
        this.elementHelper = new ElementHelper(driver);
    }

    By evaluationRequestBox = By.cssSelector("body > div:nth-child(10) > div:nth-child(1) > div:nth-child(2) > div:nth-child(3) > a:nth-child(2) > div:nth-child(1) > div:nth-child(2) > h3:nth-child(1)");
    By changePageTwo = By.cssSelector("#employeetable_paginate > ul > li:nth-child(3) > a");
    By changePageOne = By.cssSelector("div[class='col-lg-12'] li:nth-child(2) a:nth-child(1)");
    By anyRequest = By.cssSelector("tr.even:nth-child(4) > td:nth-child(1)");
    By getOfferBox = By.cssSelector(".btn.btn-lg.btn-info.waves-effect.waves-light.btn-block");

    public void evaluationRequestPage() {
        driver.findElement(evaluationRequestBox).click();
    }

    public void changePageOrChangeListSize() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(changePageTwo).click();
        Thread.sleep(1000);
        driver.findElement(changePageOne).click();
        Thread.sleep(1000);
    }

    public void approvalRequestForFailed() {
        driver.findElement(anyRequest).click();
    }

    public void getOffer() {
        driver.findElement(getOfferBox).click();

    }
}
