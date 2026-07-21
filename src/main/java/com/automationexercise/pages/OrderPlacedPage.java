package com.automationexercise.pages;

import com.automationexercise.utils.TestUtil;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.io.File;

public class OrderPlacedPage extends BasePage {

    @FindBy(xpath = "//b[text()='Order Placed!']")
    private WebElement orderPlacedTitle;

    @FindBy(xpath = "//p[contains(text(),'Congratulations! Your order has been confirmed!')]")
    private WebElement orderConfirmationMessage;

    @FindBy(xpath = "//a[text()='Download Invoice']")
    private WebElement downloadInvoiceButton;

    @FindBy(xpath = "//a[text()='Continue']")
    private WebElement continueButton;

    public boolean isOrderPlacedPageDisplayed() {
        return TestUtil.isDisplayed(orderPlacedTitle, "Order Placed Title");
    }

    public String getOrderConfirmationMessage() {
        return TestUtil.getText(orderConfirmationMessage, "Order Confirmation Message");
    }

    public void clickDownloadInvoice() {
        TestUtil.click(downloadInvoiceButton, "Download Invoice Button");
    }

    public void clickContinueButton() {
        TestUtil.click(continueButton, "Continue Button");
    }

    public boolean isInvoiceDownloaded() {
        String downloadDir = getProperty("downloadDir");
        File folder = new File(downloadDir);

        TestUtil.waitForSeconds(3);

        File[] files = folder.listFiles();

        if (files == null || files.length == 0) {
            logFail("No files found in download directory: " + downloadDir);
            return false;
        }

        for (File file : files) {
            if (file.getName().toLowerCase().contains("invoice")
                    && file.getName().toLowerCase().endsWith(".txt")) {
                logInfo("Invoice downloaded successfully: " + file.getAbsolutePath());
                return true;
            }
        }

        logFail("Invoice file was not found in download directory: " + downloadDir);
        return false;
    }

    public void downloadInvoiceAndContinue() {
        isOrderPlacedPageDisplayed();
        getOrderConfirmationMessage();
        clickDownloadInvoice();
        isInvoiceDownloaded();
        clickContinueButton();
    }
}