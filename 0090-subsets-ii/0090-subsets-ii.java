class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> mainlist = new HashSet<>();
        sub(0,nums,nums.length,mainlist,new ArrayList<>());
        return new ArrayList<>(mainlist);
        
    }
    public static void sub(int index,int[] nums,int size,Set<List<Integer>> mainlist,List<Integer> sublist){
        if(index>=size){
            mainlist.add(new ArrayList<>(sublist));
            return;
        }
        sublist.add(nums[index]);
        sub(index+1,nums,size,mainlist,sublist);
        sublist.remove(sublist.size()-1);
        sub(index+1,nums,size,mainlist,sublist);
    } 
}