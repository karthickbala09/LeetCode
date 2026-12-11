class Solution {
    public int[][] merge(int[][] intervals) {
     Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
     int end = intervals[0][1];
     int st = intervals[0][0];
     List<int[]> res = new ArrayList<>();
     for(int i=1;i<intervals.length;i++){
        int curst = intervals[i][0];
        int curend = intervals[i][1];
        if(end>=curst){
            end = Math.max(curend,end);
        }
        else{
            res.add(new int[]{st,end});
            st=curst;
            end = curend;
        }
     }   
     res.add(new int[]{st,end});
     return res.toArray(new int[res.size()][]);
    }
}