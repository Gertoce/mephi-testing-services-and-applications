package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WikiOnboardingPage {
    private static final By SKIP_BUTTON = AppiumBy.id("org.wikipedia:id/fragment_onboarding_skip_button");

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public WikiOnboardingPage(AndroidDriver driver, int waitSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(waitSeconds));
    }

    public void skipIfPresent() {
        try {
            wait.withTimeout(Duration.ofSeconds(4))
                    .until(ExpectedConditions.elementToBeClickable(SKIP_BUTTON))
                    .click();
        } catch (Exception ignored) {
            // Онбординг уже пройден или не отображается
        } finally {
            wait.withTimeout(Duration.ofSeconds(15));
        }
    }
}