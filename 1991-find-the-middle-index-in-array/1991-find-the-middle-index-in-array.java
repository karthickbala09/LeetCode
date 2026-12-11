class Solution {
    public int findMiddleIndex(int[] nums) {
        int prefix[] = new int[nums.length];
        int sum = 0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            prefix[i] = sum;
        }
        for(int i=0;i<nums.length;i++){
            int left = (i==0)?0:prefix[i-1];
            int right = prefix[nums.length-1] - prefix[i];
            if(left==right) return i;
        }
        return -1;
    }
}