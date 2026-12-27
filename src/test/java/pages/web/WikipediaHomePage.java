package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WikipediaHomePage extends BasePage {
    private static final By SEARCH_INPUT = By.id("searchInput");
    private static final By SEARCH_BUTTON = By.cssSelector("button.pure-button-primary-progressive");
    private static final By LANGUAGE_SELECT = By.id("searchLanguage");
    private static final By ENGLISH_LINK = By.id("js-link-box-en");
    private static final By LOGO_TITLE = By.cssSelector(".central-textlogo__image");

    public WikipediaHomePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public boolean isMainLogoDisplayed() {
        return waitForVisible(LOGO_TITLE).isDisplayed();
    }

    public boolean isSearchInputDisplayed() {
        return waitForVisible(SEARCH_INPUT).isDisplayed();
    }

    public WikipediaHomePage selectSearchLanguage(String langCode) {
        Select select = new Select(waitForVisible(LANGUAGE_SELECT));
        select.selectByValue(langCode);
        return this;
    }

    public WikipediaArticlePage search(String query) {
        type(SEARCH_INPUT, query);
        click(SEARCH_BUTTON);
        return new WikipediaArticlePage(driver, wait);
    }

    public WikipediaArticlePage openEnglishMainPage() {
        click(ENGLISH_LINK);
        return new WikipediaArticlePage(driver, wait);
    }
}