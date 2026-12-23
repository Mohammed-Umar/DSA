class Solution {
    public int accountBalanceAfterPurchase(int purchaseAmount) {
    int roundedAmount = 0; 
    //Checks

    if(purchaseAmount % 10 == 0) {
        roundedAmount = purchaseAmount;
    }
    else if(purchaseAmount % 10 < 5) {
        roundedAmount = purchaseAmount - (purchaseAmount % 10);
    }
    else {
        roundedAmount = purchaseAmount - (purchaseAmount % 10) + 10;
    }


    return 100 - roundedAmount;

    }
}