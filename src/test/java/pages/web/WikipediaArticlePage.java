package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WikipediaArticlePage extends BasePage {
    private static final By ARTICLE_HEADING = By.id("firstHeading");
    private static final By CONTENT_BODY = By.id("mw-content-text");

    public WikipediaArticlePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public String getHeadingText() {
        return waitForVisible(ARTICLE_HEADING).getText().trim();
    }

    public boolean isContentDisplayed() {
        return waitForVisible(CONTENT_BODY).isDisplayed();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}