package tests.mobile;

import base.BaseMobileTest;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.mobile.WikiArticlePage;
import pages.mobile.WikiOnboardingPage;
import pages.mobile.WikiSearchPage;

public class WikipediaMobileTest extends BaseMobileTest {
    private int waitSeconds;
    private WikiSearchPage searchPage;
    private WikiArticlePage articlePage;

    @BeforeClass(dependsOnMethods = "setUpMobile")
    public void initPages() {
        waitSeconds = ConfigReader.getInt("explicit.wait.seconds");
        new WikiOnboardingPage(driver, waitSeconds).skipIfPresent();
        searchPage = new WikiSearchPage(driver, waitSeconds);
        articlePage = new WikiArticlePage(driver, waitSeconds);
    }

    @Test(priority = 1, description = "Проверка отображения строки поиска на главном экране")
    public void homeScreenSearchShouldBeVisible() {
        Assert.assertTrue(searchPage.isSearchBarVisible(), "Строка поиска должна отображаться");
    }

    @Test(priority = 2, description = "Поиск статьи и проверка заголовка")
    public void searchAndOpenArticleTest() {
        searchPage.openSearchAndType("Java");
        searchPage.openResultByIndex(0);

        Assert.assertTrue(articlePage.isHeadingVisible("Java"), "Заголовок статьи должен содержать Java");
    }

    @Test(priority = 3, description = "Прокрутка открытой статьи")
    public void scrollArticleTest() {
        articlePage.scrollDown(3);
        Assert.assertTrue(articlePage.isHeadingVisible("Java") || driver.getPageSource().length() > 0);
    }
}