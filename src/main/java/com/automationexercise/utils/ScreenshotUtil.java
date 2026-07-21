package com.automationexercise.utils;

import com.automationexercise.base.BaseTest;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil extends BaseTest {

    public static String captureScreenshot(String testName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        String screenshotDirectoryPath = getProperty("screenshotDir");
        File screenshotDirectory = new File(screenshotDirectoryPath);

        if (!screenshotDirectory.exists()) {
            screenshotDirectory.mkdirs();
        }

        String screenshotPath = screenshotDirectoryPath
                + File.separator
                + testName
                + "_"
                + timestamp
                + ".png";

        TakesScreenshot takesScreenshot = (TakesScreenshot) getDriver();
        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
        File destinationFile = new File(screenshotPath);

        try {
            FileUtils.copyFile(sourceFile, destinationFile);
            logInfo("Screenshot captured: " + screenshotPath);
        } catch (IOException e) {
            logFail("Failed to capture screenshot: " + e.getMessage());
        }

        return screenshotPath;
    }
}