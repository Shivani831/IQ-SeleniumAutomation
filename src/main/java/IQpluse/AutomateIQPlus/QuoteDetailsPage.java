package IQpluse.AutomateIQPlus;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class QuoteDetailsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public QuoteDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    // --- Locators ---
    private final By globalSpinner = By.cssSelector("div.spinner .fa-circle-notch");     // Spinner (global)
    private final By quoteTitle = By.id("quote-title");     // Quote title
    private final By editDetailsHeader = By.xpath("//h2[contains(@class,'h3') and normalize-space()='Edit Details']");    // "Edit Details" header
    private final By projectTypeSelect = By.id("Configurable02");     // Project Type dropdown
    private final By purchaseOrderInput = By.id("ponumber");     // Purchase Order input
    private final By saveDetailsButton =  By.xpath("//button[.//span[normalize-space()='Save Details']]");

    // Wait for Quote Details page & Edit Details form to load
    public void waitForEditDetailsForm() {
        // Try to detect spinner briefly
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(30));
            shortWait.until(ExpectedConditions.presenceOfElementLocated(globalSpinner));
        } catch (TimeoutException ignored) {
            // spinner may be quick; ignore
        }

        // Wait until spinner disappears (if it exists)
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(globalSpinner));
        } catch (TimeoutException ignored) {
            // sometimes spinner locator might not exist at all – safe to ignore
        }

        // Now ensure quote title + Edit Details header are visible
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(quoteTitle));
        System.out.println("Quote title visible: " + title.getText());

        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(editDetailsHeader));
        System.out.println("Edit Details header visible: " + header.getText());
    }

    
    // Get quote number
    public String getQuoteNumber() {
        String titleText = driver.findElement(quoteTitle).getText().trim();  // "Quote 145211"
        System.out.println("Quote title text: " + titleText);

        if (titleText.toLowerCase().startsWith("quote")) {
            return titleText.replaceFirst("(?i)quote", "").trim();
        }
        return titleText;
    }

    // Check Project Type dropdown is clickable & select value "1"
    public void selectProjectTypeValueOne() {
        WebElement dropdown =
                wait.until(ExpectedConditions.elementToBeClickable(projectTypeSelect));
        System.out.println("Project Type dropdown is clickable.");

        Select select = new Select(dropdown);
        select.selectByValue("1"); 
        System.out.println("Project Type selected with value=1.");
    }

    // Set Purchase Order field with given value
    public void setPurchaseOrder(String poValue) {
        try {
            // 1) Wait for visibility
            WebElement poInput = wait.until( ExpectedConditions.visibilityOfElementLocated(purchaseOrderInput));

            // 2) Scroll into view (center -> avoids footer/header overlap)
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", poInput);

            // 3) Wait until fully clickable
            wait.until(ExpectedConditions.elementToBeClickable(poInput));

            // 4) Try normal click
            try {
                poInput.click();
            } catch (ElementClickInterceptedException e) {
                System.out.println("Normal click intercepted. Using JS click for PO input.");
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", poInput);
            }

            // 5) Clear and enter value
            poInput.clear();
            poInput.sendKeys(poValue);

            System.out.println("Purchase Order set to: " + poValue);

        } catch (TimeoutException te) {
            throw new RuntimeException("Timed out waiting for Purchase Order field!", te);
        } catch (Exception e) {
            throw new RuntimeException("Failed to set Purchase Order!", e);
        }
    }

    //Click on SaveDetails button
    public void clickSaveDetails() {
        // Wait until button becomes enabled and clickable (required fields filled)
        WebElement saveBtn =
                wait.until(ExpectedConditions.elementToBeClickable(saveDetailsButton));

        saveBtn.click();
        System.out.println("Save Details button clicked.");
    }


    // High-level helper that does all your steps in one call
    public void fillEditDetailsFormAndSave() {
        // 1) Ensure form loaded
        waitForEditDetailsForm();

        // 2) Project Type dropdown clickable + select value=1
        selectProjectTypeValueOne();

        // 3) Get quote number and use it as Purchase Order
        String quoteNumber = getQuoteNumber();
        setPurchaseOrder(quoteNumber);

        // 4) Click Save Details
        clickSaveDetails();
    }
}
