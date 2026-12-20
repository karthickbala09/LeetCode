class Solution {
    public boolean canPartition(int[] nums) {
        int sum=0;
        for(int v:nums) sum+=v;
        if(sum%2!=0) return false;
        int n = nums.length;
        int target = sum/2;
        boolean[][] dp = new boolean[n][target+1];
        dp[0][0]  = true;
        for(int i=1;i<n;i++){
            dp[i][0] = true;
            for(int j=1;j<=target;j++){
            boolean np = dp[i-1][j];
            boolean p = (j >= nums[i]) && dp[i - 1][j - nums[i]];
                dp[i][j] = np||p;
            }
        }
        return dp[n-1][target];
       
    }
    // public static int rec(int index,int target,int[] nums,int[][] dp){
    //     if(target==0) return 1;
    //     if(index==0) return nums[0]==target ? 1:0;
    //     if(dp[index][target]!=-1) return dp[index][target];
    //     int np = rec(index-1,target,nums,dp);
    //     int p = 0;
    //     if(nums[index]<=target) p = rec(index-1,target-nums[index],nums,dp);
    //     return dp[index][target] = (np==1||p==1)?1:0;

    // }
}