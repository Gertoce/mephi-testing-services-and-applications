package base;

import config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

public abstract class BaseWebTest {
    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeClass
    public void setUpWeb() {
        String browser = ConfigReader.get("browser").toLowerCase();
        if (!"chrome".equals(browser)) {
            throw new IllegalArgumentException("Пока поддержан только chrome, получено: " + browser);
        }

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        int waitSeconds = ConfigReader.getInt("explicit.wait.seconds");
        wait = new WebDriverWait(driver, Duration.ofSeconds(waitSeconds));

        driver.get(ConfigReader.get("web.base.url"));
    }

    @AfterClass(alwaysRun = true)
    public void tearDownWeb() {
        if (driver != null) {
            driver.quit();
        }
    }
}