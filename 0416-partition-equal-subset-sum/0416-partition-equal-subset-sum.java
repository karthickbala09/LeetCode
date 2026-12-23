class Solution {
    public boolean canPartition(int[] nums) {
        int sum =0;
        for(int v:nums) sum+=v;
        if(sum%2!=0) return false;
        int s = sum/2;
        int dp[][] = new int[nums.length][s+1];
        for(int r[]:dp){
            Arrays.fill(r,-1);
        }
        return rec(nums.length-1,s,nums,dp)==1;
       
    }
    public static int rec(int index,int sum,int[] nums,int[][] dp){
        if(index==0){
            if(nums[0]==sum) return 1;
            else return 0;
        }
        if(dp[index][sum]!=-1) return dp[index][sum];
        int np = rec(index-1,sum,nums,dp);
        int p = 0;
        if(nums[index]<=sum)  p = rec(index-1,sum-nums[index],nums,dp);
        return  dp[index][sum] = (np==1||p==1)?1:0; 

    }
   
}