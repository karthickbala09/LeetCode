class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int res[] = new int[n];
        for(int[] seat :bookings){
            int start = seat[0];
            int end = seat[1];
            int val = seat[2];
            while(start<=end){
            res[start-1]+=val;
            start++;
            }
        }
        return res;
    }
}