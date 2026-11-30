class Solution {
    public int[] distinctDifferenceArray(int[] nums) {
       HashSet<Integer> prefix = new HashSet<>();
       HashSet<Integer> suff = new HashSet<>();
       for(int i=0;i<nums.length;i++){
        prefix.add(nums[i]);
        for(int j=i+1;j<nums.length;j++){
            suff.add(nums[j]);
        }
        nums[i] = prefix.size() - suff.size();
        suff.clear();
       }
       return nums;


    }
}