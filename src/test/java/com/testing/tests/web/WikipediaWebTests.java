package com.testing.tests.web;

import com.testing.pages.web.WikiArticlePage;
import com.testing.pages.web.WikiPortalPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class WikipediaWebTests extends BaseWebTest {

    @DataProvider(name = "searchQueries")
    public Object[][] searchQueries() {
        return new Object[][]{
                {"ru", "Selenium", "Selenium"},
                {"en", "Appium", "Appium"}
        };
    }

    @Test(priority = 1, description = "Проверка отображения ключевых элементов портала Wikipedia")
    public void shouldDisplayMainPortalElements() {
        WikiPortalPage portal = new WikiPortalPage(driver).open(baseUrl);
        Assert.assertTrue(portal.isMainElementsVisible(),
                "Логотип, поле поиска и ссылка на русский раздел должны отображаться");
    }

    @Test(priority = 2, description = "Переход в русскоязычный раздел Wikipedia")
    public void shouldNavigateToRussianSection() {
        WikiArticlePage mainPage = new WikiPortalPage(driver)
                .open(baseUrl)
                .openRussianSection();

        Assert.assertTrue(mainPage.getCurrentUrl().contains("ru.wikipedia.org"),
                "Ожидался переход на домен ru.wikipedia.org");
        Assert.assertTrue(mainPage.isBodyDisplayed(),
                "Основной контент главной страницы должен отображаться");
    }

    @Test(priority = 3, dataProvider = "searchQueries",
            description = "Поиск статьи по ключевому слову на выбранном языке")
    public void shouldOpenArticleBySearchQuery(String lang, String query, String expectedTitlePart) {
        WikiArticlePage article = new WikiPortalPage(driver)
                .open(baseUrl)
                .selectSearchLanguage(lang)
                .searchFor(query);

        Assert.assertTrue(article.getHeadingText().toLowerCase().contains(expectedTitlePart.toLowerCase()),
                "Заголовок статьи должен содержать: " + expectedTitlePart);
    }

    @Test(priority = 4, description = "Повторный поиск через верхнюю строку внутри раздела")
    public void shouldSearchFromArticleHeaderBar() {
        WikiArticlePage result = new WikiPortalPage(driver)
                .open(baseUrl)
                .openRussianSection()
                .searchFromTopBar("TestNG");

        Assert.assertTrue(result.getHeadingText().contains("TestNG"),
                "Ожидается открытие статьи TestNG");
    }

    @Test(priority = 5, description = "Проверка наличия оглавления и текста в обзорной статье")
    public void shouldRenderTableOfContentsInArticle() {
        WikiArticlePage article = new WikiPortalPage(driver)
                .open(baseUrl)
                .selectSearchLanguage("ru")
                .searchFor("Java");

        Assert.assertTrue(article.isBodyDisplayed(), "Тело статьи должно отображаться");
        Assert.assertTrue(article.getTableOfContentsLinksCount() > 0,
                "В статье о Java должно быть непустое оглавление");
    }
}
