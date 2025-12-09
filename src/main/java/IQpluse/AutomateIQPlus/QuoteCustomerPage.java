package IQpluse.AutomateIQPlus;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class QuoteCustomerPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public QuoteCustomerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

// ----------------- Locators -----------------
    private final By quoteNavCustomerTab =By.xpath("//ul[@id='quote-tabs']//a[contains(@href,'/customer') and .//span[normalize-space()='Customer']]");
    private final By globalSpinnerIcons =By.cssSelector(".spinner .fa-circle-notch");
    private final By selectCustomerButton =By.xpath("//a[.//span[normalize-space()='Select Customer']]");
    private final By customerTableHeaderName =By.xpath("//table//thead//th[normalize-space()='Name']");
    private final By firstCustomerRow =By.xpath("(//table[contains(@class,'table')]/tbody/tr)[1]");
    private final By rowSelectButtonRel =By.cssSelector("td button[data-qa='cs_select-row-select-btn']");
    private final By applyCustomerModalTitle =By.xpath("//div[contains(@class,'modal-title') and normalize-space()='Apply customer to quote']");
    private final By applyButtonInModal =By.xpath("//div[contains(@class,'modal-footer')]//button[normalize-space()='Apply']");
    private final By modalDialog =By.cssSelector("div.modal-dialog");
    private final By assignedCustomerNameLabel =By.xpath("//h2[contains(@class,'h4')]");
    private final By hiddenCustomerIdField = By.cssSelector("input[name='CustomerId']");

// ----------------- Helpers -----------------
    // Wait for all visible page-level spinners (circle-notch icons) to disappear.
    private void waitForPageSpinnersToDisappear() {
       wait.until(d -> {
            List<WebElement> spinners = d.findElements(globalSpinnerIcons);
            if (spinners.isEmpty()) {
                return true; }
            for (WebElement s : spinners) {
                try {if (s.isDisplayed()) {return false;}} 
                catch (StaleElementReferenceException ignored) {}
            }
            return true;
        });
        System.out.println("All visible page-level spinners have disappeared.");
    }

    // Safe click helper
    private void safeClick(WebElement element) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
        } catch (Exception e) {((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    
    
    // Click the Customer tab beside Quote Details and wait for the Customer page to load.
    public void goToCustomerTabBesideQuoteDetails() {
        try {
            waitForPageSpinnersToDisappear();

            WebElement tab =wait.until(ExpectedConditions.visibilityOfElementLocated(quoteNavCustomerTab));
            safeClick(tab);
            System.out.println("Customer tab clicked");
            wait.until(ExpectedConditions.urlContains("/customer"));
            waitForPageSpinnersToDisappear();

        } catch (TimeoutException e) {throw new RuntimeException("Customer tab did not become clickable or load in time!", e);
        } catch (Exception e) {throw new RuntimeException("Unexpected error while navigating to Customer tab.", e);
        }
    }

    public void selectFirstCustomerAndApply() {
        try {
            // 1) Ensure page is stable
            waitForPageSpinnersToDisappear();

            // 2) Click "Select Customer" button
            WebElement selectBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(selectCustomerButton));
            safeClick(selectBtn);
            System.out.println("Select Customer button clicked");

            // 3) Wait for table to load (header "Name" must be present)
            waitForPageSpinnersToDisappear();
            wait.until(ExpectedConditions.visibilityOfElementLocated(customerTableHeaderName));
            System.out.println("Customer selection table header is visible");

            // 4) Get first row and its customer name
            WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(firstCustomerRow));
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.size() < 2) {throw new RuntimeException("First customer row does not have expected columns.");
            }
            String selectedCustomerName = cells.get(1).getText().trim();
            System.out.println("Selected customer name from grid: " + selectedCustomerName);

            // 5) Click "Select" button inside that row
            WebElement rowSelectBtn = row.findElement(rowSelectButtonRel);
            safeClick(rowSelectBtn);
            System.out.println("Clicked Select on first customer row.");

            // 6) Wait for "Apply customer to quote" popup
            wait.until(ExpectedConditions.visibilityOfElementLocated(applyCustomerModalTitle));
            System.out.println("Apply customer to quote popup is displayed.");

            // 7) Scroll to and click Apply button
            WebElement applyBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(applyButtonInModal));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", applyBtn);
            safeClick(applyBtn);
            System.out.println("Clicked Apply button in popup.");

            // 8) Wait for popup to close
            wait.until(ExpectedConditions.invisibilityOfElementLocated(modalDialog));
            System.out.println("Apply popup closed.");

            // 9) Ensure spinners are gone after Apply
            waitForPageSpinnersToDisappear();
            System.out.println("Spinners disappeared after Apply.");

        } catch (Exception e) {
            throw new RuntimeException("Failed during Customer selection & apply flow.", e);
        }
    }

    public void goToCustomerTab() {
        goToCustomerTabBesideQuoteDetails();
    }
}
