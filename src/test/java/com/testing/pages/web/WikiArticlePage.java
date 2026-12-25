package com.testing.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class WikiArticlePage extends BaseWebPage {
    private static final By PAGE_HEADING = By.id("firstHeading");
    private static final By ARTICLE_BODY = By.id("mw-content-text");
    private static final By INLINE_SEARCH_INPUT = By.name("search");
    private static final By TOC_LINKS = By.cssSelector("#mw-panel-toc a, #toc a");

    public WikiArticlePage(WebDriver driver) {
        super(driver);
    }

    public String getHeadingText() {
        return waitVisible(PAGE_HEADING).getText().trim();
    }

    public String getCurrentUrl() {
        waitVisible(ARTICLE_BODY);
        return driver.getCurrentUrl();
    }

    public boolean isBodyDisplayed() {
        return waitVisible(ARTICLE_BODY).isDisplayed();
    }

    public WikiArticlePage searchFromTopBar(String query) {
        WebElement input = waitVisible(INLINE_SEARCH_INPUT);
        input.clear();
        input.sendKeys(query);
        input.submit();
        waitVisible(ARTICLE_BODY);
        return this;
    }

    public int getTableOfContentsLinksCount() {
        waitVisible(ARTICLE_BODY);
        List<WebElement> links = driver.findElements(TOC_LINKS);
        return links.size();
    }
}