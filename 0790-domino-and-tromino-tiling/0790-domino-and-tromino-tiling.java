class Solution {
    public int numTilings(int n) {
    if(n<=1) return n;
    int mod = 1000000007;
    long dp[] = new long[n+1];
    dp[0] = 1;
    dp[1] = 1;
    dp[2] = 2;
    for(int i=3;i<=n;i++){
        dp[i] = ((dp[i-1]*2) + (dp[i-3]))%mod;
    }
    System.out.println(Arrays.toString(dp));
    return (int)dp[n];
    }
}