package tests.web;

import base.BaseWebTest;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.web.WikipediaArticlePage;
import pages.web.WikipediaHomePage;

public class WikipediaWebTest extends BaseWebTest {
    private WikipediaHomePage homePage;

    @BeforeMethod
    public void openHomePage() {
        driver.get(ConfigReader.get("web.base.url"));
        homePage = new WikipediaHomePage(driver, wait);
    }

    @Test(description = "Проверка отображения логотипа и поля поиска на главной странице")
    public void homePageElementsShouldBeVisible() {
        Assert.assertTrue(homePage.isMainLogoDisplayed(), "Логотип Wikipedia должен отображаться");
        Assert.assertTrue(homePage.isSearchInputDisplayed(), "Поле поиска должно отображаться");
    }

    @DataProvider(name = "searchQueries")
    public Object[][] searchQueries() {
        return new Object[][]{
                {"Selenium (software)", "Selenium (software)"},
                {"Java (programming language)", "Java (programming language)"}
        };
    }

    @Test(dataProvider = "searchQueries", description = "Поиск статьи и проверка её заголовка")
    public void searchShouldOpenExpectedArticle(String query, String expectedHeading) {
        homePage.selectSearchLanguage("en");
        WikipediaArticlePage articlePage = homePage.search(query);

        Assert.assertEquals(
                articlePage.getHeadingText(),
                expectedHeading,
                "Заголовок открытой статьи не совпадает с ожидаемым"
        );
        Assert.assertTrue(articlePage.isContentDisplayed(), "Контент статьи должен отображаться");
    }

    @Test(description = "Переход в английский раздел с главной страницы")
    public void openEnglishSectionShouldNavigateToEnglishWiki() {
        WikipediaArticlePage enMainPage = homePage.openEnglishMainPage();

        Assert.assertTrue(
                enMainPage.getCurrentUrl().contains("en.wikipedia.org"),
                "URL должен содержать en.wikipedia.org"
        );
        Assert.assertTrue(
                enMainPage.getPageTitle().contains("Wikipedia"),
                "Title страницы должен содержать Wikipedia"
        );
    }

    @Test(description = "Поиск на русском языке с выбором RU в выпадающем списке")
    public void searchInRussianLanguageShouldOpenRussianArticle() {
        homePage.selectSearchLanguage("ru");
        WikipediaArticlePage ruArticle = homePage.search("Тестирование программного обеспечения");

        Assert.assertTrue(
                ruArticle.getCurrentUrl().contains("ru.wikipedia.org"),
                "Поиск должен перенаправить на ru.wikipedia.org"
        );
        Assert.assertEquals(
                ruArticle.getHeadingText(),
                "Тестирование программного обеспечения",
                "Заголовок статьи на русском языке не совпадает"
        );
    }
}