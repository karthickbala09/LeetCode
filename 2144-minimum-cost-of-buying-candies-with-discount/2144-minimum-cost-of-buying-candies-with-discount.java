class Solution {
    public int minimumCost(int[] cost) {
        if(cost.length==1) return cost[0];
        if(cost.length==2) return cost[0]+cost[1];
        Arrays.sort(cost);
        int i= cost.length-1;
        int res=0;
        while(i>0){
            int tot = cost[i]+cost[i-1];
            res+=tot;
            i-=3;
        }
        if(i==0) res+=cost[i];
        return res;
    }
}