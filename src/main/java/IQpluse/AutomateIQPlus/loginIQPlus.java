package IQpluse.AutomateIQPlus;

import org.openqa.selenium.WebDriver;

public class loginIQPlus {

    private final WebDriver driver;

    public loginIQPlus(WebDriver driver) {
        this.driver = driver;
    }

    public void loginAndPrepareHomePage() {

        // 1) Login with config credentials
        authentication auth = new authentication(driver);
        auth.loginWithConfigCredentials();
        System.out.println("IQ+ web app logged in using config credentials.");

        // 2) Home page loading: spinner, update popup, logo validation
        iQpluseHomePage homePage = new iQpluseHomePage(driver);
        homePage.IsHomePageReadyForCreatingQuote();

    }
}
