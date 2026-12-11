class NumArray {
    int res[];
    public NumArray(int[] nums) {
        res = new int[nums.length];
        res = Arrays.copyOf(nums,nums.length);
     
      
        
        
    }
    
    public int sumRange(int left, int right) {
        int sum = 0;
        while(left<=right){
            sum+=res[left++];
        }
        return sum;
        
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */