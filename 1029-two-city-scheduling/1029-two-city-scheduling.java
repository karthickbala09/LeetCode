class Solution {
    public int twoCitySchedCost(int[][] costs) {
        Arrays.sort(costs,(a,b) -> Integer.compare(a[0]-a[1],b[0]-b[1]));
       System.out.println(Arrays.deepToString(costs));
        int n = costs.length/2;
        int res = 0;
        for(int i=0;i<costs.length;i++){
            int st = costs[i][0];
            int end = costs[i][1];
            if(i<n){
                res+=st;
            }
            else{
                res+=end;
            }
        }
        return res;
    }
}