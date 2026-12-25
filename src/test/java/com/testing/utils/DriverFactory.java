package com.testing.utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;

public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver createWebDriver() {
        String browser = ConfigReader.get("web.browser").toLowerCase();
        boolean headless = ConfigReader.getBoolean("web.headless");

        WebDriver driver;
        if ("firefox".equals(browser)) {
            WebDriverManager.firefoxdriver().setup();
            FirefoxOptions options = new FirefoxOptions();
            if (headless) {
                options.addArguments("-headless");
            }
            driver = new FirefoxDriver(options);
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--window-size=1440,900");
            if (headless) {
                options.addArguments("--headless=new");
            }
            driver = new ChromeDriver(options);
        }

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        return driver;
    }

    public static AndroidDriver createAndroidDriver() {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(ConfigReader.get("mobile.platformName"))
                .setAutomationName(ConfigReader.get("mobile.automationName"))
                .setDeviceName(ConfigReader.get("mobile.deviceName"))
                .setAppPackage(ConfigReader.get("mobile.appPackage"))
                .setAppActivity(ConfigReader.get("mobile.appActivity"))
                .setAutoGrantPermissions(true)
                .setNoReset(true)
                .setNewCommandTimeout(Duration.ofSeconds(120));

        String udid = ConfigReader.get("mobile.udid");
        if (!udid.isEmpty()) {
            options.setUdid(udid);
        }

        String apkPath = ConfigReader.get("mobile.apkPath");
        if (!apkPath.isEmpty()) {
            options.setApp(apkPath);
        }

        try {
            return new AndroidDriver(URI.create(ConfigReader.get("mobile.appiumUrl")).toURL(), options);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Некорректный URL Appium-сервера", e);
        }
    }
}
