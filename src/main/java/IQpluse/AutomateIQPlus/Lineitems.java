package IQpluse.AutomateIQPlus;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Lineitems {

    private final WebDriver driver;
    private final WebDriverWait wait;

    //--------- Locators ---------
    private final By partNumberInputLocator = By.xpath("//div[@data-pdm-question-text='Enter Part Number Here']//input[contains(@class,'form-control')]");
    private final By lookupHeaderLocator = By.xpath("//h4[contains(normalize-space(),'General Part Lookup')]");

    public Lineitems(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    private void waitForSpinnerToDisappear() {
        try {wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.wts-spinner, .spinner, .loading-spinner")));
        } catch (Exception ignored) {}
    }

    // Safe click: normal click first, JS fallback
    private void safeClick(WebElement element) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
        } catch (Exception e) {
            System.out.println("Normal click failed, using JS click. Reason: " + e.getMessage());
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    // 1) Line Items tab
    public void clickLineItemsTab() {
        waitForSpinnerToDisappear();

        By lineItemsTabLocator = By.cssSelector("a[data-qa='quoteNavTabs__lineItems']");
        WebElement lineItemsTab = wait.until(ExpectedConditions.elementToBeClickable(lineItemsTabLocator));
        System.out.println("Line Items tab text: " + lineItemsTab.getText().trim());

        safeClick(lineItemsTab);
        waitForSpinnerToDisappear();
    }

    // 2) New Line Item
    public void clickNewLineItemButton() {
        waitForSpinnerToDisappear();

        By newLineItemBtnLocator = By.cssSelector("a[data-qa='lineItems__newLineItemButton']");
        WebElement newLineItemBtn = wait.until(ExpectedConditions.elementToBeClickable(newLineItemBtnLocator));
        safeClick(newLineItemBtn);

        // Wait for Product Family tiles to appear
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".product-select-list-item")));
    }

    // 3) All Parts
    public void clickAllPartsOnProductFamilyPage() {
        waitForSpinnerToDisappear();

        By allPartsLocator =By.cssSelector(".product-select-list-item a[href*='/product-list/PartsAccessories']");
        WebElement allPartsLink = wait.until(ExpectedConditions.elementToBeClickable(allPartsLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", allPartsLink);
        safeClick(allPartsLink);

        waitForSpinnerToDisappear();
        // Ensure Product Line tiles are visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".product-select-tile")));
    }

    // 4) Lookup By Part Number tile
    public void clickLookupByPartNumberTileOnSelectProductLinePage() {
        waitForSpinnerToDisappear();
        System.out.println("Clicking 'Lookup By Part Number' tile on Select Product Line page...");

        // Title element for the tile
        By tileTitle = By.xpath("//h5[normalize-space()='Lookup By Part Number']");
        
        // Image inside that tile
        By tileImage = By.xpath("//h5[normalize-space()='Lookup By Part Number']" +"/ancestor::div[contains(@class,'product-select-tile')]//img"
        );

        int attempts = 0;

        while (attempts < 3) {
            attempts++;
            System.out.println("Attempt " + attempts + " to click Lookup By Part Number tile...");

            try {
                WebElement clickablePart;

                // Prefer clicking image; if not clickable, fall back to title
                try {
                    clickablePart = wait.until(
                            ExpectedConditions.elementToBeClickable(tileImage));
                } catch (Exception e) {
                    clickablePart = wait.until(
                            ExpectedConditions.elementToBeClickable(tileTitle));
                }

                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].scrollIntoView({block:'center'});", clickablePart);
                safeClick(clickablePart);

                System.out.println("Clicked Lookup By Part Number tile.");

                // After click, wait for the part-number input on next page
                WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(8));
                shortWait.until(ExpectedConditions.visibilityOfElementLocated(partNumberInputLocator));

                System.out.println("✅ Lookup page loaded: 'Enter Part Number Here' field is visible.");
                waitForSpinnerToDisappear();
                return; // success

            } catch (TimeoutException e) {
                System.out.println("Part-number input not visible yet after click attempt " + attempts + ".");
                // loop will retry if attempts remain
            }
        }

        throw new RuntimeException(
                "Failed to open Lookup By Part Number page after multiple click attempts.");
    }

    // 5)Header check – not used in flow now
    public void verifyLookupHeader() {
        WebElement header = wait.until(
                ExpectedConditions.visibilityOfElementLocated(lookupHeaderLocator));
        System.out.println("Lookup Header: " + header.getText());
    }

    // 6) Enter part number
    public void enterPartNumber(String partNumber) {
        waitForSpinnerToDisappear();

        WebElement partNumberInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(partNumberInputLocator));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", partNumberInput);
        partNumberInput.click();
        partNumberInput.clear();
        partNumberInput.sendKeys(partNumber);

        System.out.println("Entered part number: " + partNumber);
    }

    // 7) Trigger lookup
    public void clickSomewhereToTriggerLookup() {
        By headerAreaLocator = By.cssSelector("div.productName-arrow");
        WebElement headerArea = wait.until(
                ExpectedConditions.visibilityOfElementLocated(headerAreaLocator));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", headerArea);
        waitForSpinnerToDisappear();
    }

    // 8) Product Information button
    public void clickProductInformationButton() {
        By productInfoBtnLocator = By.id("nextStep");
        WebElement productInfoBtn = wait.until(
                ExpectedConditions.elementToBeClickable(productInfoBtnLocator));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", productInfoBtn);
        safeClick(productInfoBtn);

        waitForSpinnerToDisappear();
    }

    // 9) Add to Quote button
    public void clickAddToQuote() {
        By addToQuoteBtnLocator = By.id("configurator__add");
        WebElement addToQuoteBtn = wait.until(
                ExpectedConditions.elementToBeClickable(addToQuoteBtnLocator));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addToQuoteBtn);
        safeClick(addToQuoteBtn);

        waitForSpinnerToDisappear();
    }

    // 10) Submit Order on Line Items screen
    public void clickSubmitOrderFromLineItems() {
        waitForSpinnerToDisappear();

        By submitOrderBtnLocator = By.id("line-items__submit-quote");
        WebElement submitOrderBtn = wait.until(
                ExpectedConditions.elementToBeClickable(submitOrderBtnLocator));

        safeClick(submitOrderBtn);

        waitForSpinnerToDisappear();
    }

    // 11) Handle Order Validation
    public void handleOrderValidationIfPresent() {
        waitForSpinnerToDisappear();

        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(4));

        try {
            WebElement header = shortWait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//h1[normalize-space()='Order Validation']")));
            System.out.println("Order Validation page appeared.");

            By continueBtnLocator = By.xpath(
                    "//button[.//span[normalize-space()='Continue'] or normalize-space()='Continue']");
            try {
                WebElement continueBtn = shortWait.until(
                        ExpectedConditions.elementToBeClickable(continueBtnLocator));
                safeClick(continueBtn);
            } catch (Exception ignored) {}

            By finalSubmitOrder = By.xpath(
                    "//button[@type='button' and .//span[normalize-space()='Submit Order']]");

            WebElement finalSubmitBtn = shortWait.until(
                    ExpectedConditions.elementToBeClickable(finalSubmitOrder));
            safeClick(finalSubmitBtn);

            waitForSpinnerToDisappear();

        } catch (TimeoutException e) {
            System.out.println("Order Validation did not appear. Continuing...");
        }
    }
    
 // 13) Verify Order Submitted Toast (Toastify)
    public void waitForOrderSubmittedToast() {
        System.out.println("Waiting for Order Submitted toast message...");

        By toastLocator = By.cssSelector("div.Toastify");

        try {
            WebDriverWait toastWait = new WebDriverWait(driver, Duration.ofSeconds(8));
            WebElement toastContainer = toastWait.until(
                    ExpectedConditions.visibilityOfElementLocated(toastLocator));

            System.out.println("✅ Order Submitted toast displayed.");
        } catch (TimeoutException e) {
            System.out.println("❌ Order Submitted toast NOT displayed within timeout.");
            throw new RuntimeException("Order Submitted confirmation not shown.");
        }
    }


    // 12) FULL FLOW
    public void startLookupByPartNumberFlow(String partNumber) {
        clickLineItemsTab();
        clickNewLineItemButton();
        clickAllPartsOnProductFamilyPage();
        clickLookupByPartNumberTileOnSelectProductLinePage();
        verifyLookupHeader();
        enterPartNumber(partNumber);
        clickSomewhereToTriggerLookup();
        clickProductInformationButton();
        clickAddToQuote();
        clickSubmitOrderFromLineItems();
        handleOrderValidationIfPresent();
        waitForOrderSubmittedToast();
    }
}
