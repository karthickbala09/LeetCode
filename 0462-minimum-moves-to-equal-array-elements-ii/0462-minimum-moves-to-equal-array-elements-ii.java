class Solution {
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int mid =nums[n/2];
        int res = 0;
        for(int i=0;i<n;i++){
            if(nums[i]<=mid){
                res+=(mid-nums[i]);
            }
            else{
                res+=(nums[i]-mid);
            }
           // res+=Math.abs(nums[i]-mid);
        }
        return res;
    }
}