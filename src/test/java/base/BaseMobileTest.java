package base;

import config.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Path;
import java.time.Duration;

public abstract class BaseMobileTest {
    protected AndroidDriver driver;

    @BeforeClass
    public void setUpMobile() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName(ConfigReader.get("android.device.name"))
                .setAppPackage(ConfigReader.get("android.app.package"))
                .setAppActivity(ConfigReader.get("android.app.activity"))
                .setAutoGrantPermissions(true)
                .setNewCommandTimeout(Duration.ofSeconds(120));

        String appPath = ConfigReader.get("android.app.path");
        if (appPath != null && !appPath.isBlank()) {
            options.setApp(Path.of(appPath).toAbsolutePath().toString());
        }

        driver = new AndroidDriver(new URL(ConfigReader.get("appium.server.url")), options);
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
    }

    @AfterClass(alwaysRun = true)
    public void tearDownMobile() {
        if (driver != null) {
            driver.quit();
        }
    }
}