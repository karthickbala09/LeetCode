class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[1],b[1]));

        int end = intervals[0][1];
        int count =0;
        for(int i=1;i<intervals.length;i++){
            int curst = intervals[i][0];
            int curend = intervals[i][1];
            if(curst>=end){
                end = curend;
            }
            else{
                count++;
            }
        }
        return count;
    }
}