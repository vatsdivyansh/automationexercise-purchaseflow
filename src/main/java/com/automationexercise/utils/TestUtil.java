package com.automationexercise.utils;

import com.automationexercise.base.BaseTest;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class TestUtil extends BaseTest {

    private static WebDriverWait getWait() {
        return new WebDriverWait(getDriver(), Duration.ofSeconds(Long.parseLong(getProperty("explicitWait"))));
    }

    public static void waitForElementVisible(WebElement element, String elementName) {
        getWait().until(ExpectedConditions.visibilityOf(element));
        logInfo(elementName + " is visible");
    }

    public static void waitForElementClickable(WebElement element, String elementName) {
        getWait().until(ExpectedConditions.elementToBeClickable(element));
        logInfo(elementName + " is clickable");
    }

    public static void click(WebElement element, String elementName) {
        waitForElementClickable(element, elementName);
        element.click();
        logInfo("Clicked on: " + elementName);
    }

    public static void type(WebElement element, String value, String elementName) {
        waitForElementVisible(element, elementName);
        element.clear();
        element.sendKeys(value);
        logInfo("Entered value in " + elementName + ": " + value);
    }

    public static String getText(WebElement element, String elementName) {
        waitForElementVisible(element, elementName);
        String text = element.getText();
        logInfo("Fetched text from " + elementName + ": " + text);
        return text;
    }

    public static boolean isDisplayed(WebElement element, String elementName) {
        try {
            waitForElementVisible(element, elementName);
            boolean status = element.isDisplayed();
            logInfo(elementName + " displayed status: " + status);
            return status;
        } catch (Exception e) {
            logFail(elementName + " is not displayed");
            return false;
        }
    }

    public static void scrollToElement(WebElement element, String elementName) {
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        logInfo("Scrolled to element: " + elementName);
    }

    public static void clickUsingJS(WebElement element, String elementName) {
        waitForElementVisible(element, elementName);
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("arguments[0].click();", element);
        logInfo("Clicked using JavaScript on: " + elementName);
    }

    public static void selectByVisibleText(WebElement element, String visibleText, String elementName) {
        waitForElementVisible(element, elementName);
        Select select = new Select(element);
        select.selectByVisibleText(visibleText);
        logInfo("Selected '" + visibleText + "' from dropdown: " + elementName);
    }

    public static void selectByValue(WebElement element, String value, String elementName) {
        waitForElementVisible(element, elementName);
        Select select = new Select(element);
        select.selectByValue(value);
        logInfo("Selected value '" + value + "' from dropdown: " + elementName);
    }

    public static String getCurrentPageTitle() {
        String title = getDriver().getTitle();
        logInfo("Current page title: " + title);
        return title;
    }

    public static String getCurrentPageUrl() {
        String url = getDriver().getCurrentUrl();
        logInfo("Current page URL: " + url);
        return url;
    }

    public static void navigateTo(String url) {
        getDriver().navigate().to(url);
        logInfo("Navigated to URL: " + url);
    }

    public static void refreshPage() {
        getDriver().navigate().refresh();
        logInfo("Page refreshed");
    }

    public static void waitForSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
            logInfo("Waited for " + seconds + " seconds");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logFail("Wait interrupted: " + e.getMessage());
        }
    }
}