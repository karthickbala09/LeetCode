class Solution {
    public long mostPoints(int[][] questions) {
        int n = questions.length;
        long dp[] = new long[n+1];
        for(int i=n-1;i>=0;i--){
            long p = questions[i][0];
            int next = questions[i][1] + i +1;
            long take = p + (next<n?dp[next]:0);
            long skip = dp[i+1];
            dp[i] = Math.max(take,skip);
        }
        return dp[0];
    }
}