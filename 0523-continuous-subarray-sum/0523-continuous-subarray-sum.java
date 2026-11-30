class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum=0;
        map.put(0,-1);
        for(int i=0;i<nums.length;i++){
          sum+=nums[i];
          int needed = sum%k;
          if(map.containsKey(needed)){
             if(i -map.get(needed) >=2){
                return true;
             }
          }
           else map.put(needed,i);
        }
        return false;
    }
}