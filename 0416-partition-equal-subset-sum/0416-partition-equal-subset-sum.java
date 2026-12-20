class Solution {
    public boolean canPartition(int[] nums) {
        int sum=0;
        for(int v:nums) sum+=v;
        if(sum%2!=0) return false;
        int n = nums.length;
        int target = sum/2;
        int[][] dp = new int[n][target+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return rec(n-1,target,nums,dp)==1;
    }
    public static int rec(int index,int target,int[] nums,int[][] dp){
        if(target==0) return 1;
        if(index==0) return nums[0]==target ? 1:0;
        if(dp[index][target]!=-1) return dp[index][target];
        int np = rec(index-1,target,nums,dp);
        int p = 0;
        if(nums[index]<=target) p = rec(index-1,target-nums[index],nums,dp);
        return dp[index][target] = (np==1||p==1)?1:0;

    }
}