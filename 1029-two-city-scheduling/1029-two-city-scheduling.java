class Solution {
    public int twoCitySchedCost(int[][] costs) {
        Arrays.sort(costs,(a,b)->Integer.compare(a[0]-a[1],b[0]-b[1]));
        int n = costs.length/2;
        int tot=0;
        for(int[] ar:costs){
            if(n>0){
                tot+=ar[0];
                n--;
            }
            else{
                tot+=ar[1];
            }
        }
        return tot;
    }
}