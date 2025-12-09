package IQpluse.AutomateIQPlus;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Is_MyQuotesHeaderActive {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // My Quotes tab in the secondary menu
    private final By myQuotesTab = By.cssSelector("a[data-qa='mainMenuNavBar__myQuotes']");

    public Is_MyQuotesHeaderActive(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void goToMyQuotesAndVerifyActive() {

        // Click My Quotes tab
        WebElement tabLink = wait.until(ExpectedConditions.elementToBeClickable(myQuotesTab));
        tabLink.click();
        System.out.println("Clicked My Quotes tab in header.");

        // Always verify tab becomes active
        verifyMyQuotesTabIsActive();
    }

    public void verifyMyQuotesTabIsActive() 
    {WebElement tab = wait.until(ExpectedConditions.visibilityOfElementLocated(myQuotesTab));
        String classes = tab.getDomAttribute("class");
        String text = tab.getText().trim();
        System.out.println("My Quotes tab text: " + text);

        if (classes == null || !classes.contains("active")) {throw new RuntimeException("My Quotes tab is NOT highlighted! Missing 'active' class.");}
        if (!text.contains("My Quotes")) {throw new RuntimeException("My Quotes tab text mismatch!");}
        System.out.println("My Quotes tab is active and highlighted.");
    }
}
