package IQpluse.AutomateIQPlus;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class authentication {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators for Authentication
    private final By emailLabel = By.xpath("//label[contains(text(),'Email')]");
    private final By emailInput = By.xpath("//input[@id='username']");
    private final By nextButton = By.xpath("//button//span[text()='Next']");
    private final By passwordLabel = By.xpath("//label[@for='password']");
    private final By passwordInput = By.xpath("//input[@id='password']");
    private final By signInButton = By.xpath("//span[text()='Sign In']");

    public authentication(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void authenticate(String username, String password) {

        if (username == null || password == null) {throw new RuntimeException("Username or password is null!");}

        // Username - enter at the email field
        if (!isElementVisible(emailLabel)) {throw new RuntimeException("Email label not found!");}
        WebElement emailField = waitUntilClickable(emailInput);
        emailField.click();
        emailField.clear();
        emailField.sendKeys(username);

        //Click on  Next button
        WebElement nextBtn = waitUntilClickable(nextButton);
        nextBtn.click();

        //Enter Password
        if (!isElementVisible(passwordLabel)) {throw new RuntimeException("Password label not displayed after clicking Next!");}
        WebElement pwdField = waitUntilClickable(passwordInput);
        pwdField.click();
        pwdField.clear();
        pwdField.sendKeys(password);

        //Click on Sign In button
        WebElement signInBtn = waitUntilClickable(signInButton);
        signInBtn.click();

        System.out.println("Credentials submitted, waiting for IQ+ home to load...");
    }

    //read credentials from config and call authenticate()
    public void loginWithConfigCredentials() {
        String username = configReader.get("username");
        String password = configReader.get("password");

        if (username == null || password == null) {throw new RuntimeException("Username/password not found in config.properties");}
        authenticate(username, password);
        System.out.println("IQ+ web app logged in using config credentials.");
    }

    // --- Helper Methods ---
    private boolean isElementVisible(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;} 
        catch (Exception e) {return false;}
            }

    private WebElement waitUntilClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
}
