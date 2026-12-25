package com.testing.tests.mobile;

import com.testing.pages.mobile.ArticlePage;
import com.testing.pages.mobile.OnboardingPage;
import com.testing.pages.mobile.SearchPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WikipediaMobileTests extends BaseMobileTest {

    @Test(priority = 1, description = "Поиск статьи о Java на английском и проверка заголовка")
    public void shouldFindArticleAndVerifyTitle() {
        ArticlePage article = new OnboardingPage(driver)
                .skipIfDisplayed()
                .openSearch()
                .selectSearchLanguage("EN", "English")
                .enterQuery("Java")
                .openResultMatching("Java (programming language)", "Java")
                .closeOptionalPopup();

        Assert.assertTrue(
                article.isAnyTitleVisible("Java (programming language)", "язык программирования"),
                "Должна открыться статья о языке программирования Java на английском языке"
        );
    }

    @Test(priority = 2, description = "Открытие статьи о Python и прокрутка до раздела History / История")
    public void shouldScrollArticleToHistorySection() {
        ArticlePage article = new OnboardingPage(driver)
                .skipIfDisplayed()
                .openSearch()
                .selectSearchLanguage("EN", "English")
                .enterQuery("Python")
                .openResultMatching("Python (programming language)", "Python")
                .closeOptionalPopup();

        Assert.assertTrue(article.scrollAndCheckAnyTextVisible("History", "История"),
                "После прокрутки в статье должен отображаться раздел History / История");
    }

    @Test(priority = 3, description = "Переключение поиска на русский язык и открытие статьи")
    public void shouldSwitchLanguageAndSearchInRussian() {
        SearchPage searchPage = new OnboardingPage(driver)
                .skipIfDisplayed()
                .openSearch()
                .selectSearchLanguage("RU", "Русский");

        Assert.assertTrue(searchPage.isLanguageTabPresent("RU", "Русский"),
                "На панели поиска должна отображаться вкладка RU / РУССКИЙ");

        ArticlePage article = searchPage
                .enterQuery("Selenium")
                .openResultMatching("Selenium")
                .closeOptionalPopup();

        Assert.assertTrue(article.scrollAndCheckAnyTextVisible("инструмент", "автоматизации", "Selenium"),
                "Должна открыться статья о Selenium на русском языке");
    }
}