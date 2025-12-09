package IQpluse.AutomateIQPlus;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class browserManagement {

    public static WebDriver driver;

    public static WebDriver LaunchBrowser() {

        // Load config file
        configReader.loadProperties();

        // Read URL
        String url = configReader.get("url");
        if (url == null || url.isBlank()) {throw new RuntimeException("URL is not configured in config.properties");}

        // Ensure chromedriver binary present
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(configReader.getInt("timeout", 10)));
        driver.get(url);
        return driver;
    }

    public static void tearDown() {
        if (driver != null) {
            System.out.println("Closing browser");
            driver.quit();
            driver = null;
        }
    }
}
