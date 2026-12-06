class Solution {
    public int findMinArrowShots(int[][] points) {
     Arrays.sort(points,(a,b)->Integer.compare(a[1],b[1]));
     int end = points[0][1];
     int res = 1;
     for(int i=1;i<points.length;i++){
         int st = points[i][0];
         int curend = points[i][1];
         if( !(end>=st&&end<=curend)){
            res++;
            end = curend;
         }
     }
     return res;
    }
}