class Solution {
    public void moveZeroes(int[] nums) {
        if(nums.length==1) return;
    int z = 0;
    for(int i=0;i<nums.length;i++){
        if(nums[i]!=0){
            nums[z] = nums[i];
            z++;
        }
    }
    while(z<nums.length){
        nums[z]=0;
        z++;
    }

    
    }
}