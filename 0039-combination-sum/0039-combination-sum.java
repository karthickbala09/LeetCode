class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
         List<List<Integer>> mainlist = new ArrayList<>();
         List<Integer> sublist = new ArrayList<>();
         comb(0,target,candidates,mainlist,sublist,candidates.length);
         return mainlist;
    }
    public static void comb(int index,int target,int[] nums, List<List<Integer>> mainlist, List<Integer> sublist, int size){
        if(index>=size){
            if(target==0){
                mainlist.add(new ArrayList<>(sublist));
                return;
            }
            return;
        }
        if(nums[index]<=target){
            sublist.add(nums[index]);
            comb(index,target-nums[index],nums,mainlist,sublist,size);
            sublist.remove(sublist.size()-1);
        }
        comb(index+1,target,nums,mainlist,sublist,size);
    }
}