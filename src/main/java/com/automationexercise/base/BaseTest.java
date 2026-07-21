package com.automationexercise.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

public class BaseTest {

    protected static Properties prop;
    protected static ExtentReports extent;
    protected static ExtentSparkReporter sparkReporter;

    protected static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    protected static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @BeforeSuite(alwaysRun = true)
    public void startSuite() {
        readProperty();
        extentReport();
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {
        driverInitialization();
        getDriver().get(getProperty("url"));

        ExtentTest extentTest = extent.createTest(method.getName());
        test.set(extentTest);
        logInfo("Browser launched and navigated to: " + getProperty("url"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.SUCCESS) {
            logPass("Test passed: " + result.getName());
        } else if (result.getStatus() == ITestResult.FAILURE) {
            logFail("Test failed: " + result.getName());
            logFail(result.getThrowable().getMessage());
        } else if (result.getStatus() == ITestResult.SKIP) {
            logSkip("Test skipped: " + result.getName());
        }

        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
        }

        test.remove();
    }

    @AfterSuite(alwaysRun = true)
    public void endSuite() {
        if (extent != null) {
            extent.flush();
        }
    }

    public void driverInitialization() {
        String browser = getProperty("browser").trim().toLowerCase();
        boolean headless = Boolean.parseBoolean(getProperty("headless"));

        if ("chrome".equals(browser)) { 
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--remote-allow-origins=*");

            if (headless) {
                options.addArguments("--headless");
                options.addArguments("--window-size=1920,1080");
            }

            Map<String, Object> prefs = new HashMap<>();
            prefs.put("download.default_directory", getAbsoluteDownloadPath());
            prefs.put("download.prompt_for_download", false);
            options.setExperimentalOption("prefs", prefs);

            driver.set(new ChromeDriver(options));
        } else if ("firefox".equals(browser)) {
            WebDriverManager.firefoxdriver().setup();
            FirefoxOptions options = new FirefoxOptions();

            if (headless) {
                options.addArguments("--headless");
            }

            driver.set(new FirefoxDriver(options));
            getDriver().manage().window().maximize();
        } else {
            throw new RuntimeException("Unsupported browser in config.properties: " + browser);
        }

        getDriver().manage().timeouts().implicitlyWait(getLongProperty("implicitWait"), TimeUnit.SECONDS);
        getDriver().manage().timeouts().pageLoadTimeout(getLongProperty("pageLoadTimeout"), TimeUnit.SECONDS);
    }

    public void readProperty() {
        prop = new Properties();
        String path = System.getProperty("user.dir") + File.separator
                + "src" + File.separator
                + "test" + File.separator
                + "resources" + File.separator
                + "property" + File.separator
                + "config.properties";

        try (FileInputStream fis = new FileInputStream(path)) {
            prop.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Unable to load config.properties from: " + path, e);
        }
    }

    public void extentReport() {
        String reportDir = getProperty("extentReportDir");
        File directory = new File(reportDir);

        if (!directory.exists()) {
            directory.mkdirs();
        }

        String reportPath = reportDir + File.separator + "AutomationExerciseReport.html";
        System.out.println("Extent Report Path: " + new File(reportPath).getAbsolutePath());

        sparkReporter = new ExtentSparkReporter(reportPath);
        
        sparkReporter.config().setDocumentTitle("Automation Exercise Test Report");
        sparkReporter.config().setReportName("Automation Exercise UI Automation");

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Application", "Automation Exercise");
        extent.setSystemInfo("Environment", getProperty("environment"));
        extent.setSystemInfo("Browser", getProperty("browser"));
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static ExtentTest getTest() {
        return test.get();
    }

    public static String getProperty(String key) {
        String value = prop.getProperty(key);

        if (value == null) {
            throw new RuntimeException("Missing property in config.properties: " + key);
        }

        return value;
    }

    public static void logInfo(String message) {
        if (getTest() != null) {
            getTest().info(message);
        }
    }

    public static void logPass(String message) {
        if (getTest() != null) {
            getTest().pass(message);
        }
    }

    public static void logFail(String message) {
        if (getTest() != null) {
            getTest().fail(message);
        }
    }

    public static void logSkip(String message) {
        if (getTest() != null) {
            getTest().skip(message);
        }
    }

    private long getLongProperty(String key) {
        return Long.parseLong(getProperty(key));
    }

    private String getAbsoluteDownloadPath() {
        File downloadDirectory = new File(getProperty("downloadDir"));

        if (!downloadDirectory.exists()) {
            downloadDirectory.mkdirs();
        }

        return downloadDirectory.getAbsolutePath();
    }
}
