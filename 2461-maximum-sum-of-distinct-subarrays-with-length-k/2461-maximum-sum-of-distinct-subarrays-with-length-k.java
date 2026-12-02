class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
      HashMap<Integer, Integer> map = new HashMap<>();
        int left = 0;
        long sum = 0; // Fix 1: use long
        long res = 0; // Fix 1: use long

        for (int right = 0; right < nums.length; right++) {
            // 1. Add the current element to the window first
            sum += nums[right];
            map.put(nums[right], map.getOrDefault(nums[right], 0) + 1);

            // 2. Shrink from left if window size exceeds k OR if nums[right] is a duplicate
            while (right - left + 1 > k || map.get(nums[right]) > 1) {
                sum -= nums[left];
                map.put(nums[left], map.get(nums[left]) - 1);
                if (map.get(nums[left]) == 0) {
                    map.remove(nums[left]);
                }
                left++;
            }

            // 3. Now all elements in [left..right] are guaranteed distinct; check if size == k
            if (right - left + 1 == k) {
                res = Math.max(res, sum);
            }
        }
        return res;
    }
}