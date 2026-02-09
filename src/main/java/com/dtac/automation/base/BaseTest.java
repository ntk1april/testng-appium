package com.dtac.automation.base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

/**
 * Base Test class that handles driver initialization and teardown
 * All test classes should extend this class
 */
public class BaseTest {
    protected static AndroidDriver driver;
    protected static Properties config;

    static {
        try {
            config = new Properties();
            FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
            config.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @BeforeMethod
    public void setUp() throws Exception {
        // Configure UiAutomator2 options
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName(config.getProperty("platform.name"));
        options.setPlatformVersion(config.getProperty("platform.version"));
        options.setDeviceName(config.getProperty("device.name"));
        options.setAutomationName(config.getProperty("automation.name"));
        
        // App configuration
        options.setAppPackage(config.getProperty("app.package"));
        options.setAppActivity(config.getProperty("app.activity"));
        
        // Optional: If you have the APK file
        String appPath = config.getProperty("app.path");
        if (appPath != null && !appPath.isEmpty()) {
            options.setApp(appPath);
        }
        
        // Additional capabilities
        options.setNoReset(false);
        options.setFullReset(false);
        options.setAutoGrantPermissions(true);

        // Initialize driver
        String appiumServerUrl = config.getProperty("appium.server.url");
        driver = new AndroidDriver(new URL(appiumServerUrl), options);
        
        // Set timeouts
        driver.manage().timeouts().implicitlyWait(
            Duration.ofSeconds(Integer.parseInt(config.getProperty("implicit.wait")))
        );
        
        System.out.println("✓ Appium driver initialized successfully");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("✓ Driver closed successfully");
        }
    }

    /**
     * Capture screenshot for reporting
     */
    public String captureScreenshot(String testName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String screenshotName = testName + "_" + timestamp + ".png";
        String screenshotPath = config.getProperty("screenshot.path") + screenshotName;

        try {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File(screenshotPath);
            FileUtils.copyFile(srcFile, destFile);
            System.out.println("Screenshot saved: " + screenshotPath);
            return screenshotPath;
        } catch (IOException e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get configuration property
     */
    public String getConfig(String key) {
        return config.getProperty(key);
    }
}
