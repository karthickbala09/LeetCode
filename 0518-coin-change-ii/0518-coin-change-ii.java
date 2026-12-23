class Solution {
    public int change(int amount, int[] coins) {
        
      long dp[][] = new long[coins.length][amount+1];
        for(long r[]:dp) Arrays.fill(r,-1);
        int res = (int)rec(coins.length-1,amount,coins,dp);
        return res;
    }
    public static long rec(int index,int amount,int[] coins,long dp[][]){
        if(index==0){
            if(amount%coins[0]==0) return 1;
            return 0;
        }
        
        if(dp[index][amount]!=-1) return dp[index][amount];
        long np = rec(index-1,amount,coins,dp);
        long p = 0;
        if(coins[index]<=amount) p = rec(index,amount-coins[index],coins,dp);
        return dp[index][amount] = np+p;
    }
}