class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> mainlist = new ArrayList<>();
        comb(0, candidates, target, mainlist, new ArrayList<>());
        return mainlist;
    }

    public static void comb(int index, int[] nums, int target, List<List<Integer>> mainlist, List<Integer> sublist) {
        if (target == 0) {
            mainlist.add(new ArrayList<>(sublist));
            return;
        }

        for (int i = index; i < nums.length; i++) {
            // Same level-la duplicate element vandhaa skip pannidalam
            if (i > index && nums[i] == nums[i - 1]) continue;
            
            // Sorted array naala, current number target-ah vida perusa irundhaa mela poga thevai illa
            if (nums[i] > target) break;

            sublist.add(nums[i]);
            comb(i + 1, nums, target - nums[i], mainlist, sublist);
            sublist.remove(sublist.size() - 1);
        }
    }
}