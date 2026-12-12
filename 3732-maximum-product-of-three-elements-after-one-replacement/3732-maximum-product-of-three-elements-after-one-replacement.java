class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        long a = 100000L;
        int n = nums.length;
        long pair1 = ((long) nums[0] * nums[1] > 0) ? (long) nums[0] * nums[1] * a : (long) nums[0] * nums[1] * -a;
        long pair2 = ((long) nums[n - 1] * nums[n - 2] > 0) ? (long) nums[n - 1] * nums[n - 2] * a : (long) nums[n - 1] * nums[n - 2] * -a;
        long pair3 = ((long) nums[0] * nums[n - 1] > 0) ? (long) nums[0] * nums[n - 1] * a : (long) nums[0] * nums[n - 1] * -a;
        return Math.max(pair1,Math.max(pair2,pair3));
    }
}