class Solution {
    public int maxProfit(int[] prices) {
        int min_price = prices[0];
        int n = prices.length;
        int profit = 0;

        for(int j=1;j<n;j++){
           
            int diff = prices[j]-min_price;
           
            if(prices[j]<min_price){
                min_price=prices[j];
            }

            
            if(diff>profit){
                profit=diff;
            }
        }
        return profit;
    }
}