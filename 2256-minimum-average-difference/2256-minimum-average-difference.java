class Solution {
    public int minimumAverageDifference(int[] nums) {
    int n = nums.length;
    long min = Integer.MAX_VALUE;
    long prefix[] = new long[n];
    long sum = 0;
    for(int i=0;i<n;i++){
        sum += nums[i];
        prefix[i] = sum;
    }
    System.out.println(Arrays.toString(prefix));
    sum = 0;
    int res = 0;
    for(int i=0;i<n;i++){
        long d1 = prefix[i]/(i+1);
        long  v = (prefix[n-1]-prefix[i]);
        long d2 =(n-1-i)==0? 0:v/(n-1-i);
        if(Math.abs(d1-d2)<min){
            min = Math.abs(d1-d2);
            res = i;
        }
    }
    return res;


    }
}