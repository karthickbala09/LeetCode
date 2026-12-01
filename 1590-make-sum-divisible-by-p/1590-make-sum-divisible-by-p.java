class Solution {
    public int minSubarray(int[] nums, int p) {
        int tot =0;
        for(int n:nums){
            tot = (tot+n)%p;
        }
        int rem  = tot;
        if(rem==0) return 0;
        int minres = nums.length;
        int sum =0;
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        for(int i=0;i<nums.length;i++){
           sum = (sum+nums[i])%p;
           int tar = (sum-rem+p)%p;
           if(map.containsKey(tar)){
            minres = Math.min(minres,i-map.get(tar));
           }
           map.put(sum,i);
        }
        return minres==nums.length?-1:minres;
    }
}