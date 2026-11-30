class Solution {
    public int[] leftRightDifference(int[] nums) {
        int prefix[] = new int[nums.length];
        int suf[] = new int[nums.length];
        int ind = 1;
        for(int i=1;i<nums.length;i++){
            prefix[ind++] = prefix[i-1]+nums[i-1];
        }
        System.out.println(Arrays.toString(prefix));
       for (int i = nums.length - 2; i >= 0; i--) {
       suf[i] = suf[i + 1] + nums[i + 1];
       }
       for(int i=0;i<nums.length;i++){
        nums[i] = Math.abs(prefix[i]-suf[i]);
       }
        return nums;
    }
}