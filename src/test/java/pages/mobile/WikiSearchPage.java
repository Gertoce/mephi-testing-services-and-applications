package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WikiSearchPage {
    private static final By SEARCH_CONTAINER = AppiumBy.id("org.wikipedia:id/search_container");
    private static final By SEARCH_SRC_TEXT = AppiumBy.id("org.wikipedia:id/search_src_text");
    private static final By RESULT_TITLES = AppiumBy.id("org.wikipedia:id/page_list_item_title");

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public WikiSearchPage(AndroidDriver driver, int waitSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(waitSeconds));
    }

    public boolean isSearchBarVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_CONTAINER)).isDisplayed();
    }

    public void openSearchAndType(String query) {
        wait.until(ExpectedConditions.elementToBeClickable(SEARCH_CONTAINER)).click();
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_SRC_TEXT));
        input.sendKeys(query);
    }

    public void openResultByIndex(int index) {
        List<WebElement> results = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(RESULT_TITLES, index));
        results.get(index).click();
    }
}