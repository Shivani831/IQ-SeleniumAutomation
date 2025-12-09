package tests;

import IQpluse.AutomateIQPlus.browserManagement;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BrowserTest {

    protected WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = browserManagement.LaunchBrowser();
        System.out.println("Browser launched successfully.");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed.");
        }
    }
}
