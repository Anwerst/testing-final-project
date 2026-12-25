package com.testing.tests.mobile;

import com.testing.utils.ConfigReader;
import com.testing.utils.DriverFactory;
import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.util.Map;

public abstract class BaseMobileTest {
    protected AndroidDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = DriverFactory.createAndroidDriver();
        String appPackage = ConfigReader.get("mobile.appPackage");
        String appActivity = ConfigReader.get("mobile.appActivity");

        driver.terminateApp(appPackage);
        driver.executeScript("mobile: startActivity", Map.of(
                "component", appPackage + "/" + appActivity
        ));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}