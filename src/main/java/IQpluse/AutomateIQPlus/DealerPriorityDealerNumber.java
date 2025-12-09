package IQpluse.AutomateIQPlus;

public class DealerPriorityDealerNumber {

    private final NewQuoteAndClientSelection newQuotePage;
    public DealerPriorityDealerNumber(NewQuoteAndClientSelection newQuotePage) {
        this.newQuotePage = newQuotePage;
        
    }

//----------------- Read dealers from config and search ----------

    public int searchDirectShipDealer() {
        String dealerNumber = configReader.get("DirectShipDealer");
        if (dealerNumber == null || dealerNumber.isBlank()){throw new RuntimeException("DirectShipDealer not configured!");}
        System.out.println("Searching DirectShip dealer: " + dealerNumber);
        return newQuotePage.searchClientByDealerNumber(dealerNumber);
    }

    public int searchCrossDockDealer() {
        String dealerNumber = configReader.get("CrossDockDealer");
        if (dealerNumber == null || dealerNumber.isBlank()) {throw new RuntimeException("CrossDockDealer not configured!");}
        System.out.println("Searching CrossDock dealer: " + dealerNumber);
        return newQuotePage.searchClientByDealerNumber(dealerNumber);
    }

    public int searchVerifiedDealer() {
        String dealerNumber = configReader.get("DealerVerified");
        if (dealerNumber == null || dealerNumber.isBlank()) {throw new RuntimeException("DealerVerified not configured!");}
        System.out.println("Searching Verified dealer: " + dealerNumber);
        return newQuotePage.searchClientByDealerNumber(dealerNumber);
    }

    
//------------ Dealer number priority: DirectShip → CrossDock → Verified ----------

    public void searchDealersInPriorityOrder() {

        System.out.println("Searching DirectShip dealer");
        try {
            searchDirectShipDealer();
            System.out.println("Direct Ship dealer searched.");
            return;}
        catch (Exception e) {System.out.println("DirectShip dealer search failed. Trying CrossDock dealer");}
        System.out.println("Searching CrossDock dealer");
        
        
        try {
            searchCrossDockDealer();
            System.out.println("Cross Dock dealer searched.");
            return;} 
        catch (Exception e) {System.out.println("CrossDock dealer search failed. Trying Verified dealer");}
        System.out.println("Searching DealerVerified dealer");
        
        
        try {
            searchVerifiedDealer();
            System.out.println("Verified dealer searched.");} 
        catch (Exception e) {throw new RuntimeException("No dealers searched successfully in priority order!", e);}
    }
}
