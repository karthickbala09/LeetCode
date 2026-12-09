class Solution {
    public int minPatches(int[] nums, int n) {
       long ov = 1;
       int count = 0;
       int i = 0;
       while(ov<=n){
        if(i<nums.length && ov>=nums[i]){
            ov+=nums[i];
            i++;
        }
        else{
            count++;
            ov+=ov;
        }
       } 
       return count;
    }
}