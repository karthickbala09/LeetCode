class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int sum=0 , tot = 0;
        int start =0;
        for(int i=0;i<gas.length;i++){
            int cur = gas[i] - cost[i];
            tot+=cur;
            sum+=cur;
            if(sum<0){
                start = i+1;
                sum=0;
            }
        }
        return tot<0?-1:start;
    }
}