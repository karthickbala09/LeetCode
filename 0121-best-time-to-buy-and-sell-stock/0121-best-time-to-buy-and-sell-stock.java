class Solution {
    public int maxProfit(int[] prices) {
        int stock = prices[0];
        int profit = 0;
        for(int i=1;i<prices.length;i++){
            stock = Math.min(stock,prices[i]);
            profit = Math.max(profit,prices[i]-stock);
        }
        return profit;
        
    }
}