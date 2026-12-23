class Solution {
    public int coinChange(int[] coins, int amount) {
        long dp[][] = new long[coins.length][amount+1];
        for(long r[]:dp) Arrays.fill(r,-1);
        int res = (int)rec(coins.length-1,amount,coins,dp);
        return res==Integer.MAX_VALUE?-1:res;
    }
    public static long rec(int index,int amount,int[] coins,long dp[][]){
        if(index==0){
            if(amount%coins[0]==0) return (int)(amount/coins[0]);
            return Integer.MAX_VALUE;
        }
        if(dp[index][amount]!=-1) return dp[index][amount];
        long np = 0 + rec(index-1,amount,coins,dp);
        long p = Integer.MAX_VALUE;
        if(coins[index]<=amount) p =1 + rec(index,amount-coins[index],coins,dp);
        return dp[index][amount] = Math.min(p,np);
    }
}