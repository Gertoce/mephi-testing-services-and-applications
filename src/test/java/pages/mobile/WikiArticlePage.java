package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WikiArticlePage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public WikiArticlePage(AndroidDriver driver, int waitSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(waitSeconds));
    }

    public boolean isHeadingVisible(String expectedTitle) {
        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator("new UiSelector().textContains(\"" + expectedTitle + "\")")
        ));
        return heading.isDisplayed();
    }

    public void scrollDown(int steps) {
        driver.executeScript("mobile: scrollGesture", java.util.Map.of(
                "left", 100,
                "top", 500,
                "width", 800,
                "height", 1200,
                "direction", "down",
                "percent", 0.75,
                "speed", steps * 200
        ));
    }
}