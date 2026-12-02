class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        int left = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum = 0;
        int res = 0;
        for(int right = 0;right<nums.length;right++){
          while(map.containsKey(nums[right])){
            res = Math.max(res,sum);
            sum-=nums[left];
            map.put(nums[left],map.get(nums[left])-1);
            if(map.get(nums[left])==0) map.remove(nums[left]);
            left++;
          }
          sum+=nums[right];
          map.put(nums[right],map.getOrDefault(nums[right],0)+1);
        }
        return Math.max(res,sum);
    }
}