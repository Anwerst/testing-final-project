package com.testing.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Map;

public class SearchPage extends BaseMobilePage {
    private static final By WIDGET_SHEET_TITLE = AppiumBy.xpath(
            "//*[contains(@text,'A Faster way to Search') or contains(@text,'виджет')]"
    );
    private static final By CLOSE_DIALOG_BUTTON = AppiumBy.xpath(
            "//*[@resource-id='org.wikipedia:id/closeButton' "
                    + "or @content-desc='Close' or @content-desc='Закрыть' "
                    + "or @text='×']"
    );
    private static final By SEARCH_BAR_TRIGGER = AppiumBy.xpath(
            "//*[@resource-id='org.wikipedia:id/search_container' "
                    + "or contains(@text,'Search Wikipedia') "
                    + "or contains(@text,'Поиск по Википедии')]"
    );
    private static final By SEARCH_INPUT = AppiumBy.xpath(
            "//*[@resource-id='org.wikipedia:id/search_src_text' "
                    + "or @class='android.widget.EditText' "
                    + "or @class='android.widget.AutoCompleteTextView']"
    );
    private static final By OPEN_LANGUAGES_BUTTON = AppiumBy.xpath(
            "//*[@resource-id='org.wikipedia:id/search_lang_button' "
                    + "or @text='more' or @text='ещё' "
                    + "or @text='EN' or @text='RU']"
    );

    private String lastQuery = "";

    public SearchPage(AndroidDriver driver) {
        super(driver);
    }

    public SearchPage dismissWidgetSheetIfShown() {
        if (!driver.findElements(WIDGET_SHEET_TITLE).isEmpty()) {
            if (!driver.findElements(CLOSE_DIALOG_BUTTON).isEmpty()) {
                driver.findElements(CLOSE_DIALOG_BUTTON).get(0).click();
            } else {
                driver.navigate().back();
            }
        }
        return this;
    }

    public SearchPage ensureSearchInputOpen() {
        dismissWidgetSheetIfShown();
        if (driver.findElements(SEARCH_INPUT).isEmpty()) {
            clickIfPresent(SEARCH_BAR_TRIGGER, 5);
        }
        waitVisible(SEARCH_INPUT);
        return this;
    }

    public SearchPage selectSearchLanguage(String code, String fullName) {
        ensureSearchInputOpen();
        By tabLocator = AppiumBy.xpath(String.format(
                "//*[@text='%s' or contains(@content-desc,'%s')]",
                fullName.toUpperCase(),
                fullName
        ));

        if (!driver.findElements(tabLocator).isEmpty()) {
            driver.findElements(tabLocator).get(0).click();
            return this;
        }

        if ("EN".equalsIgnoreCase(code)) {
            return this;
        }

        click(OPEN_LANGUAGES_BUTTON);
        new LanguagesPage(driver).selectRussianLanguage();
        ensureSearchInputOpen();
        clickIfPresent(tabLocator, 4);
        return this;
    }

    public boolean isLanguageTabPresent(String code, String fullName) {
        By tabLocator = AppiumBy.xpath(String.format(
                "//*[@text='%s' or @text='%s' or contains(@content-desc,'%s')]",
                fullName.toUpperCase(),
                code.toUpperCase(),
                fullName
        ));
        return !driver.findElements(tabLocator).isEmpty();
    }

    public SearchPage enterQuery(String query) {
        this.lastQuery = query;
        ensureSearchInputOpen();
        WebElement input = waitVisible(SEARCH_INPUT);
        input.click();
        input.clear();
        input.sendKeys(query);

        String currentText = input.getText();
        if (currentText == null || !currentText.toLowerCase().contains(query.toLowerCase())) {
            driver.executeScript("mobile: type", Map.of("text", query));
        }
        return this;
    }

    public ArticlePage openResultMatching(String... preferredTitles) {
        for (String title : preferredTitles) {
            By exact = AppiumBy.xpath(String.format(
                    "//*[@class='android.widget.TextView' and @text='%s']",
                    title
            ));
            if (!driver.findElements(exact).isEmpty()) {
                driver.findElements(exact).get(0).click();
                return new ArticlePage(driver);
            }
        }

        By fallback = AppiumBy.xpath(String.format(
                "//*[@resource-id='org.wikipedia:id/page_list_item_title' "
                        + "or (@class='android.widget.TextView' and @text='%s')]",
                lastQuery
        ));
        waitVisible(fallback);
        List<WebElement> results = driver.findElements(fallback);
        if (results.isEmpty()) {
            throw new IllegalStateException("Не найден результат поиска для запроса: " + lastQuery);
        }
        results.get(0).click();
        return new ArticlePage(driver);
    }
}