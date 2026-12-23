class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return rec(nums.length-1,target,nums);
    }
    public static int rec(int index, int target,int[] nums){
        if(index==0){
            int c=0;
            if(nums[index]+target==0) c++;
            if(target-nums[index]==0) c++;
            return c;
        }
        int plus = rec(index-1,target+nums[index],nums);
        int minus = rec(index-1,target-nums[index],nums);
        return plus+minus;
    }
}