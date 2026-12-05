class Solution {
    public int buyChoco(int[] prices, int money) {
        int res  = money;
        Arrays.sort(prices);
        int bought  = 0;
        for(int i=0;i<prices.length;i++){

            if(prices[i]<=res){
                bought++;
                res-=prices[i];
            }
            if(bought==2){
                return res;
            }
        }
        return money;
    }
}