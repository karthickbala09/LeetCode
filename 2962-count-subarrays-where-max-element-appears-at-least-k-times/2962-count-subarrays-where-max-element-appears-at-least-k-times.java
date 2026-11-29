class Solution {
    public long countSubarrays(int[] nums, int k) {
        int left = 0;
        int maxno = 0;
       for(int n:nums){
        if(n>maxno){
            maxno = n;
        }
        }
        int kcount = 0;
        long res = 0;
        for(int right=0;right<nums.length;right++){
            if(nums[right]==maxno){
               kcount++;
            }
            while(kcount>=k){
                res+=nums.length-right;
                if(nums[left]==maxno){
                    kcount--;
                }
                left++;
            }
        }
        return res;
    }
}