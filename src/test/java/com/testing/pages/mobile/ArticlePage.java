package com.testing.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ArticlePage extends BaseMobilePage {
    private static final By DISMISS_GAMES_OR_TOOLTIP = AppiumBy.xpath(
            "//*[@resource-id='org.wikipedia:id/closeButton' "
                    + "or @content-desc='Close' or @content-desc='Закрыть' "
                    + "or @text='Got it' or @text='Понятно']"
    );

    public ArticlePage(AndroidDriver driver) {
        super(driver);
    }

    public ArticlePage closeOptionalPopup() {
        clickIfPresent(DISMISS_GAMES_OR_TOOLTIP, 2);
        return this;
    }

    public boolean isAnyTitleVisible(String... expectedTitles) {
        StringBuilder condition = new StringBuilder();
        for (int i = 0; i < expectedTitles.length; i++) {
            String lower = expectedTitles[i].toLowerCase();
            if (i > 0) {
                condition.append(" or ");
            }
            condition.append(String.format(
                    "contains(translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZАБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ','abcdefghijklmnopqrstuvwxyzабвгдеёжзийклмнопрстуфхцчшщъыьэюя'),'%s') "
                            + "or contains(translate(@content-desc,'ABCDEFGHIJKLMNOPQRSTUVWXYZАБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ','abcdefghijklmnopqrstuvwxyzабвгдеёжзийклмнопрстуфхцчшщъыьэюя'),'%s')",
                    lower,
                    lower
            ));
        }
        return waitVisible(AppiumBy.xpath("//*[" + condition + "]")).isDisplayed();
    }


    public boolean scrollAndCheckAnyTextVisible(String... expectedTexts) {
        StringBuilder condition = new StringBuilder();
        for (int i = 0; i < expectedTexts.length; i++) {
            String lower = expectedTexts[i].toLowerCase();
            if (i > 0) {
                condition.append(" or ");
            }
            condition.append(String.format(
                    "contains(translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZАБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ','abcdefghijklmnopqrstuvwxyzабвгдеёжзийклмнопрстуфхцчшщъыьэюя'),'%s') "
                            + "or contains(translate(@content-desc,'ABCDEFGHIJKLMNOPQRSTUVWXYZАБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ','abcdefghijklmnopqrstuvwxyzабвгдеёжзийклмнопрстуфхцчшщъыьэюя'),'%s')",
                    lower,
                    lower
            ));
        }

        By locator = AppiumBy.xpath("//*[" + condition + "]");
        for (int swipe = 0; swipe < 8; swipe++) {
            List<WebElement> found = driver.findElements(locator);
            if (!found.isEmpty() && found.get(0).isDisplayed()) {
                return true;
            }
            swipeUp();
        }
        return waitVisible(locator).isDisplayed();
    }
}