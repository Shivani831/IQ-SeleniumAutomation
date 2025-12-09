package IQpluse.AutomateIQPlus;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class iQpluseHomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

   //Locators for HOme page UI validation 
    private final By spinner = By.cssSelector("div.spinner");                               // loading spinner
    private final By popupContainer = By.cssSelector("div.popup-container");                // popup root
    private final By popupCloseButton = By.cssSelector("button.close-popup");          	    // popup close button
    private final By homeLogo = By.xpath("//a[@data-qa='cs_right-brandbar-logo-link']");   // home page logo

    public iQpluseHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void IsHomePageReadyForCreatingQuote() {
        isSpinnerDisappeared();
        handleIQUpdatePopup();
        validateLogoAfterLogin();
    }

    private void isSpinnerDisappeared() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            shortWait.until(ExpectedConditions.visibilityOfElementLocated(spinner));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(spinner));
            System.out.println("Spinner disappeared, page loaded.");
        } catch (TimeoutException e) {
            System.out.println("Spinner not found, continuing.");
        }
    }

    private void handleIQUpdatePopup() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement popup = shortWait.until(ExpectedConditions.visibilityOfElementLocated(popupContainer));
            System.out.println("Popup displayed. Closing it...");

            WebElement closeBtn = popup.findElement(popupCloseButton);
            closeBtn.click();

            wait.until(ExpectedConditions.invisibilityOf(popup));
            System.out.println("Popup closed.");
            
        } catch (TimeoutException e) {
            System.out.println("No popup displayed.");
        } catch (NoSuchElementException e) {
            System.out.println("Popup close button not found, please check locator");
        }
    }

    private void validateLogoAfterLogin() {
        WebElement logo = wait.until(ExpectedConditions.visibilityOfElementLocated(homeLogo));
        if (!logo.isDisplayed()) {
            throw new RuntimeException("Home page logo is not displayed!");
        }
        System.out.println("Home page logo is visible after login");
    }
}
