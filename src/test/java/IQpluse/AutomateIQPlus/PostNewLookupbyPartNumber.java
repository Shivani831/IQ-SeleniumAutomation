package IQpluse.AutomateIQPlus;

public class PostNewLookupbyPartNumber {

    public static void main(String[] args) {

        System.out.println("Starting...");

        try {
            // 1) Launch browser
            browserManagement.LaunchBrowser();
            System.out.println("Browser launched successfully.");

            // 2) Login + spinner + popup + logo
            loginIQPlus login = new loginIQPlus(browserManagement.driver);
            login.loginAndPrepareHomePage();
            System.out.println("Login & HomePage validation completed.");

            // 3) New Quote + Select Client flow 
            NewQuoteAndClientSelection newQuoteFlow = new NewQuoteAndClientSelection(browserManagement.driver);
	            // 3.1 Click New Quote
	            newQuoteFlow.clickNewQuote();
	            System.out.println("New Quote page loaded.");
	
	            // 3.2 Open "Select a client" dialog
	            newQuoteFlow.openSelectClientDialog();
	            System.out.println("Select Client dialog opened.");
	
	            // 3.3 Dealer number priority: DirectShip → CrossDock → Verified
	            DealerPriorityDealerNumber dealerPriority = new DealerPriorityDealerNumber(newQuoteFlow);
	            dealerPriority.searchDealersInPriorityOrder();
	            System.out.println("Dealer search completed in priority order.");
	
	            // 3.4 Select first client row
	            newQuoteFlow.selectFirstClientRowRadio();
	            System.out.println("Client row selected.");
	
	            // 3.5 Click Create
	            boolean created = newQuoteFlow.verifyCreateButtonEnabledAndClick();
	            if (!created) {throw new RuntimeException("Create button was not enabled. Cannot proceed to Quote Details.");}
	            System.out.println("Create button clicked. Navigating to Quote Details page.");

            // 4) Quote Details
            QuoteDetailsPage quoteDetails = new QuoteDetailsPage(browserManagement.driver);
            quoteDetails.fillEditDetailsFormAndSave();
            System.out.println("Quote Details saved successfully.");

            // 5) Customer tab – select and apply customer
            QuoteCustomerPage customerPage = new QuoteCustomerPage(browserManagement.driver);

	            // 5.1 Go to Customer tab beside Quote Details
	            customerPage.goToCustomerTabBesideQuoteDetails();
	
	            // 5.2 Select first customer and apply
	            customerPage.selectFirstCustomerAndApply();
	            System.out.println("Customer selection & apply completed.");

            // 6) Line Items – FULL Lookup By Part Number flow
            Lineitems lineitems = new Lineitems(browserManagement.driver);
            lineitems.startLookupByPartNumberFlow("0102016");
            System.out.println("Line Items – Lookup By Part Number flow completed.");

        } catch (Exception e) {e.printStackTrace();} 
        
        finally {
            browserManagement.tearDown();
            System.out.println("Browser closed");
        }
    }
}
