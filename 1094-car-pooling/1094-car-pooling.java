class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int stop[] = new int[1001];
        for(int [] trip :trips){
            int passenger = trip[0];
            int from = trip[1];
            int to = trip[2];
            stop[from]  += passenger;
            stop[to] -=passenger;
        }
        int res = 0;
        for(int n :stop){
            res += n;
            if(res > capacity){
                return false;
            }
        }
        return true;
    }
}