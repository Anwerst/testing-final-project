package com.testing.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LanguagesPage extends BaseMobilePage {
    private static final By ADD_LANGUAGE_ITEM = AppiumBy.xpath(
            "//*[contains(@text,'Add language') "
                    + "or contains(@text,'Add a language') "
                    + "or contains(@text,'Добавить язык')]"
    );
    private static final By SEARCH_LANGUAGE_INPUT = AppiumBy.xpath(
            "//*[@resource-id='org.wikipedia:id/search_src_text' "
                    + "or @class='android.widget.EditText' "
                    + "or @class='android.widget.AutoCompleteTextView']"
    );
    private static final By RU_CHIP = AppiumBy.xpath("//*[@text='RU']");

    public LanguagesPage(AndroidDriver driver) {
        super(driver);
    }

    public SearchPage selectRussianLanguage() {
        By exactRussian = AppiumBy.xpath("//*[@text='Русский' or @text='Russian']");

        if (!clickWithShortWait(exactRussian, 3)) {
            clickIfPresent(ADD_LANGUAGE_ITEM, 4);
            if (!driver.findElements(SEARCH_LANGUAGE_INPUT).isEmpty()) {
                WebElement input = waitVisible(SEARCH_LANGUAGE_INPUT);
                input.clear();
                input.sendKeys("Russian");
            }
            click(exactRussian);
            clickWithShortWait(exactRussian, 3);
        }

        if (driver.findElements(RU_CHIP).isEmpty()) {
            clickWithShortWait(RU_CHIP, 3);
        }
        return new SearchPage(driver);
    }

    private boolean clickWithShortWait(By locator, int seconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ExpectedConditions.elementToBeClickable(locator))
                    .click();
            return true;
        } catch (TimeoutException ignored) {
            return false;
        }
    }
}