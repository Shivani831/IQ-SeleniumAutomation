package IQpluse.AutomateIQPlus;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class NewQuoteAndClientSelection {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public NewQuoteAndClientSelection(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // ---------------- LOCATORS ----------------
    private final By newQuoteButton = By.cssSelector("a[data-qa='shortcutsNavBar__newQuote']");
    private final By newQuoteHeader = By.xpath("//h1[normalize-space()='New Quote']");
    private final By createButton = By.xpath("//div[contains(@class,'form-actions')]//button[@type='submit' and .//span[normalize-space()='Create']]");
    private final By selectClientButton = By.xpath("//button[.//span[normalize-space()='Select a client']]");
    private final By selectClientDialogHeader = By.xpath("//div[contains(@class,'offcanvas-title') and normalize-space()='Select a client']");
    private final By clientSearchInput = By.xpath("//input[@placeholder='Search by client name or number']");
    private final By resultRows = By.cssSelector("table.table tbody tr.user-actionable");

    // Click New Quote -> wait for New Quote page header.
    public boolean clickNewQuote() {
        try {
            WebElement newQuote = wait.until(ExpectedConditions.elementToBeClickable(newQuoteButton));
            System.out.println("New Quote button is clickable");
            newQuote.click();

            // Wait for navigation
            wait.until(ExpectedConditions.urlContains("/quotes/create"));
            String currentUrl = driver.getCurrentUrl();
            System.out.println("Current URL after New Quote: " + currentUrl);

            // Wait for header
            WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(newQuoteHeader));
            boolean visible = header.isDisplayed();

            System.out.println("Is NewQuote page header" + visible);
            return visible;
            } 
        
        catch (TimeoutException e) {throw new RuntimeException("Failed to load New Quote page!", e);}
    }

    
    // Open Select Client dialog, returns true if dialog header is visible.
    public boolean openSelectClientDialog() {
        try {
            WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(selectClientButton));
            btn.click();
            System.out.println("Clicked Select Client button.");

            WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(selectClientDialogHeader));
            boolean visible = header.isDisplayed();

            System.out.println("Select Client dialog header " + visible);
            return visible;
            }
        
        catch (Exception e) {throw new RuntimeException("Failed to open Select Client dialog!", e);}
    }

    
    // Search client by dealer number, returns number of rows found
    public int searchClientByDealerNumber(String dealerNumber) {
        try {
            WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(clientSearchInput));
            searchBox.sendKeys(dealerNumber);
            System.out.println("Entered dealer number: " + dealerNumber);
            searchBox.click();

            // Wait until at least one row is present
            wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(resultRows, 0));
            List<WebElement> rows = driver.findElements(resultRows);
            int rowCount = rows.size();
            System.out.println("Rows found after search for dealer " + dealerNumber + ": " + rowCount);
            return rowCount;
            }
        
        catch (Exception e) {throw new RuntimeException("Failed to search client using dealer number!", e);}
            }

    
// Select FIRST client row radio button.
    public void selectFirstClientRowRadio() {
        try {
            wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(resultRows, 0));
            List<WebElement> rows = driver.findElements(resultRows);
            if (rows.isEmpty()) {throw new RuntimeException("No client rows available to select.");}

            WebElement firstRow = rows.get(0);
            WebElement radio = firstRow.findElement(By.cssSelector("td input[type='radio']"));
            radio.click();
            System.out.println("First client row selected successfully.");
            } 
       catch (Exception e) {throw new RuntimeException("Failed to select first client row.", e);}
            }

// Click Create button. Returns true if it was enabled when clicked.  
    public boolean verifyCreateButtonEnabledAndClick() {
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(createButton));

        boolean enabled = btn.isEnabled() && btn.getDomAttribute("disabled") == null;
        System.out.println("Create button enabled? " + enabled);
        if (enabled) {btn.click();
        System.out.println("Clicked Create button.");
        }
        return enabled;
    }
}
