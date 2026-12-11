class Solution {
    public int pivotIndex(int[] nums) {
        int prefix[]  = new int[nums.length];
        int sum = 0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            prefix[i] = sum;
        }
    
        for(int i=0;i<nums.length;i++){
            int left=0,right=0;
            if(i!=0) left = prefix[i-1];
            right = prefix[prefix.length-1]-prefix[i];
            if(left ==  right) return i;
        }
        return -1;
    }
}