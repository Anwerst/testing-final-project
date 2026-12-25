package com.testing.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class WikiPortalPage extends BaseWebPage {
    private static final By CENTRAL_LOGO = By.cssSelector(".central-textlogo");
    private static final By SEARCH_INPUT = By.id("searchInput");
    private static final By SEARCH_LANGUAGE_SELECT = By.id("searchLanguage");
    private static final By SEARCH_SUBMIT_BUTTON = By.cssSelector("button.pure-button-primary-progressive");
    private static final By RUSSIAN_PORTAL_LINK = By.id("js-link-box-ru");

    public WikiPortalPage(WebDriver driver) {
        super(driver);
    }

    public WikiPortalPage open(String baseUrl) {
        driver.get(baseUrl);
        waitVisible(CENTRAL_LOGO);
        return this;
    }

    public boolean isMainElementsVisible() {
        return waitVisible(CENTRAL_LOGO).isDisplayed()
                && waitVisible(SEARCH_INPUT).isDisplayed()
                && waitVisible(RUSSIAN_PORTAL_LINK).isDisplayed();
    }

    public WikiPortalPage selectSearchLanguage(String langCode) {
        WebElement selectElement = wait.until(ExpectedConditions.presenceOfElementLocated(SEARCH_LANGUAGE_SELECT));
        new Select(selectElement).selectByValue(langCode);
        return this;
    }

    public WikiArticlePage searchFor(String query) {
        type(SEARCH_INPUT, query);
        click(SEARCH_SUBMIT_BUTTON);
        return new WikiArticlePage(driver);
    }

    public WikiArticlePage openRussianSection() {
        click(RUSSIAN_PORTAL_LINK);
        return new WikiArticlePage(driver);
    }
}