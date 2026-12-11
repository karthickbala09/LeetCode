class Solution {
    public int removeCoveredIntervals(int[][] intervals) {
        if(intervals.length==1) return 1;
        Arrays.sort(intervals, (x, y) -> x[0] == y[0] ? Integer.compare(y[1], x[1]) : Integer.compare(x[0], y[0]));
        int a = intervals[0][0];
        int b = intervals[0][1];
        int count =0;
        for(int i=1;i<intervals.length;i++){
            int c = intervals[i][0];
            int d = intervals[i][1];
            if(a<=c && b>=d){
                count++;
            }
            else{
            a=c;
            b=d;
            }
        }
        System.out.println(count);
        return intervals.length-count;

    }
}