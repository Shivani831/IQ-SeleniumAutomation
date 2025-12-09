package assertions;
import org.testng.Assert;

public class IqPluseAssertion {
	
	//---------- Generic helpers ----------//
    public static void assertTrue(boolean condition, String message) {Assert.assertTrue(condition, message);}
    public static void assertEquals(String actual, String expected, String message) {Assert.assertEquals(actual, expected, message); }
    public static void assertGreaterThan(int actual, int min, String message) {Assert.assertTrue(actual > min,message + " | Actual: " + actual + ", Expected > " + min);}

    
    // ----------IQ+ Home page----------
    public static void assertHomeLogoVisible(boolean isVisible) {Assert.assertTrue(isVisible, "Home page logo is not visible after login!");}
    
    //NewQuote Button in MyQuotes page
    public static void assertNewQuoteHeaderVisible(boolean isVisible) {Assert.assertTrue(isVisible, "New Quote header is not visible after clicking New Quote button!");}
    
    //Select client in NewQutote    
    public static void assertSelectClientDialogVisible(boolean isVisible) { Assert.assertTrue(isVisible, "Select Client dialog header is not visible!");}
    public static void assertRowsReturnedForDealer(int rowCount, String dealerNumber) {Assert.assertTrue(rowCount > 0,"No rows returned after searching for dealer number: " + dealerNumber);}
    public static void assertDealerNumberMatches(String actualNumber, String expectedDealer) {Assert.assertEquals(actualNumber, expectedDealer,"Number column value does not match searched dealer number.");}
    public static void assertShippingContainsDealer(String shippingText, String dealerNumber) {Assert.assertTrue(shippingText.contains(dealerNumber),"Shipping column does not contain dealer number: " + dealerNumber + " | Actual shipping text: " + shippingText);}
    public static void assertCreateButtonEnabled(boolean enabled) {Assert.assertTrue(enabled, "Create button is NOT enabled after selecting client!");}}
