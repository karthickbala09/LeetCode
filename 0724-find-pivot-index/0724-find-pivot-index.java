class Solution {
    public int pivotIndex(int[] nums) {
        int prefixsum[] = new int[nums.length];
        int sum=0;
        for(int i=0;i<nums.length;i++){
           sum+=nums[i];
           prefixsum[i] = sum;
        }
        int ans =-1;
        for(int i =0;i<nums.length;i++){
            int left = 0,right =0;
            if(i!=0){
                left = prefixsum[i-1];
            }
            right = prefixsum[nums.length-1] - prefixsum[i];
            if(left==right){
                ans= i;
                break;
            }
        }
        return ans;
        

        
    }
}