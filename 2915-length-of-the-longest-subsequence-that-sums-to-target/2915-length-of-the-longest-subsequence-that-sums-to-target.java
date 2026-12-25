class Solution {
    public int lengthOfLongestSubsequence(List<Integer> nums, int target) {
        int n = nums.size();
        int dp[][] =  new int[n][target+1];
        for(int r[]:dp) Arrays.fill(r,-1);
        int ans = rec(n-1,target,nums,dp);
        return ans<=0?-1:ans;
    }
    public static int rec(int index,int target,List<Integer>nums,int[][] dp){
        if(target==0) return 0;
        if(index<0) return Integer.MIN_VALUE;
        if(dp[index][target]!=-1)  return dp[index][target];
        int np = rec(index-1,target,nums,dp);
        int p =Integer.MIN_VALUE ;
        if(nums.get(index)<=target) p = 1 + rec(index-1,target-nums.get(index),nums,dp);

        return dp[index][target] = Math.max(np,p);
    }
}