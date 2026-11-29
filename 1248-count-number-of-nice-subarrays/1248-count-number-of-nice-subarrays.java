class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return atmost(nums,k) - atmost(nums,k-1);
    }
    public int atmost(int[] nums,int k){
        if(k<0) return 0;
        int left=0;
        int oddc=0;
        int res = 0;
        for(int right=0;right<nums.length;right++){
            if(nums[right]%2!=0){
                oddc++;
            }
            while(oddc>k){
                if(nums[left]%2!=0){
                    oddc--;
                }
                left++;
            }
            res += right-left+1;

        }
        return res;
    }
}