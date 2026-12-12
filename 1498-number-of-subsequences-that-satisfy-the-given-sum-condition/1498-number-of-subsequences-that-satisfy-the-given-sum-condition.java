class Solution {
    public int numSubseq(int[] nums, int target) {
      Arrays.sort(nums);
      int mod = 1_000_000_007;
     int[] pow = new int[nums.length];
    pow[0] = 1;
     for (int i = 1; i < nums.length; i++) {
          pow[i] = (pow[i - 1] * 2) % mod;
    }
    int count = 0;
      int left = 0;
      int right = nums.length-1;
      while(left<=right){
        if(nums[left]+nums[right]<=target){
           count = (count+pow[(right-left)])%mod;
            left++;
        }
        else{
            right--;
        }
      }
      return count;
    }
    // public static int rec(int index,int[] nums,int target,int max,int min,List<Integer> sublist,int mod){
    //     if(index>=nums.length){
    //         if((max+min)<=target){
    //         return 1;
    //     }
    //     return 0;
    //     }
    //     sublist.add(nums[index]);
    //     int left = rec(index+1,nums,target,Math.max(max,nums[index]),Math.min(min,nums[index]),sublist,mod);
    //     sublist.remove(sublist.size()-1);
    //     int right = rec(index+1,nums,target,max,min,sublist,mod);
    //     return (left+right)%mod;
    // }
}