package com.testing.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class ExplorePage extends BaseMobilePage {
    private static final By SEARCH_TRIGGER = AppiumBy.xpath(
            "//*[@content-desc='Search' or @text='Search' "
                    + "or @content-desc='Поиск' or @text='Поиск' "
                    + "or @resource-id='org.wikipedia:id/search_container']"
    );

    public ExplorePage(AndroidDriver driver) {
        super(driver);
    }

    public String getSearchPlaceholderText() {
        return waitVisible(SEARCH_TRIGGER).getText().trim();
    }

    public SearchPage openSearch() {
        click(SEARCH_TRIGGER);
        return new SearchPage(driver);
    }
}

