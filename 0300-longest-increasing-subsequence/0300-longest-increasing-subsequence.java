class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int dp[][] = new int[n][n+1];
        for(int r[]:dp){
             Arrays.fill(r,-1);
        }
        return rec(0,-1,nums,dp);
    }
    public static int rec(int index,int prev,int[] nums, int[][] dp){
        if(index==nums.length) return 0;
        if(dp[index][prev+1]!=-1) return dp[index][prev+1];
        int np = 0 + rec(index+1,prev,nums,dp);
        int p =0;
        if(prev==-1 || nums[index]>nums[prev])  p = 1 + rec(index+1,index,nums,dp);

        return dp[index][prev+1] = Math.max(np,p);
    }
}