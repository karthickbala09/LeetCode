class Solution {
    public String[] findRelativeRanks(int[] score) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(b[0],a[0]));
        for(int i=0;i<score.length;i++){
            pq.add(new int[]{score[i],i});
        }
        String arr[] = new String[score.length];
        int sc = 0;
        while(!pq.isEmpty()){
            int cur[] = pq.poll();
            int ind = cur[1];
            sc++;
            if(sc==1){
                arr[ind] = "Gold Medal";
            }
            else if(sc==2){
                arr[ind] = "Silver Medal";
            }
            else if(sc==3){
                arr[ind] = "Bronze Medal";
            }
            else{
                arr[ind] = String.valueOf(sc);
            }
        }
        return arr;
    }
}