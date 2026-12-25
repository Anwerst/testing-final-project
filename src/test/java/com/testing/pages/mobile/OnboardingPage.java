package com.testing.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class OnboardingPage extends BaseMobilePage {
    private static final By HOME_READY = AppiumBy.xpath(
            "//*[@text='Search' or @content-desc='Search' "
                    + "or @text='Поиск' or @content-desc='Поиск' "
                    + "or @resource-id='org.wikipedia:id/search_container']"
    );
    private static final By SKIP_OR_CLOSE_BUTTON = AppiumBy.xpath(
            "//*[@resource-id='org.wikipedia:id/fragment_onboarding_skip_button' "
                    + "or @resource-id='org.wikipedia:id/fragment_onboarding_done_button' "
                    + "or @resource-id='org.wikipedia:id/closeButton' "
                    + "or @text='Skip' or @text='Пропустить' "
                    + "or @text='Not now' or @text='Не сейчас' "
                    + "or contains(@text,'Get started') or contains(@text,'Начать')]"
    );

    public OnboardingPage(AndroidDriver driver) {
        super(driver);
    }

    public ExplorePage skipIfDisplayed() {
        for (int step = 0; step < 4; step++) {
            if (!driver.findElements(HOME_READY).isEmpty()) {
                return new ExplorePage(driver);
            }
            if (!driver.findElements(SKIP_OR_CLOSE_BUTTON).isEmpty()) {
                driver.findElements(SKIP_OR_CLOSE_BUTTON).get(0).click();
                continue;
            }
            driver.navigate().back();
        }
        return new ExplorePage(driver);
    }
}
