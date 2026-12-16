class Solution {
    public int jump(int[] nums) {
        if(nums.length<=1) return 0;
       int cur = 0;
       int max = 0;
       int jumps =0;
       for(int i=0;i<nums.length;i++){
        max = Math.max(max,nums[i]+i);
        if(i==cur){
            jumps++;
            cur = max;
            if(max>=nums.length-1){
                break;
            }
        }
       } 
       return jumps;

    }
}