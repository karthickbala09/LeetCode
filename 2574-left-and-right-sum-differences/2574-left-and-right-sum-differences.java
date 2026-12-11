class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n = nums.length;
        int prefix[] = new int[n];
        prefix[0] = 0;
        for(int i=1;i<nums.length;i++){
            prefix[i] = prefix[i-1]+nums[i-1];
        }
        int suf[] = new int[n];
        suf[n-1] = 0;
        for(int i=n-2;i>=0;i--){
            suf[i] = suf[i+1] +nums[i+1];
        }
        for(int i=0;i<n;i++){
            nums[i] = Math.abs(prefix[i]-suf[i]);
        }
        return nums;
    }
}