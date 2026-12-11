class Solution {
    public int minMoves(int[] nums) {
        int res = 0;
        int min = Integer.MAX_VALUE;
        for(int n:nums){
            if(n<min){
                min = n;
            }
        }
        for(int i=0;i<nums.length;i++){
            res+=nums[i]-min;
        }
        return res;
        
    }
}