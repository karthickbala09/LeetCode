class Solution {
    public int minimumDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int dif = Integer.MAX_VALUE;
        for(int i=0;i<=nums.length-k;i++){
            int min = nums[i+k-1]-nums[i];
            dif = Math.min(dif,min);
        }
        return dif;
       
    }
}