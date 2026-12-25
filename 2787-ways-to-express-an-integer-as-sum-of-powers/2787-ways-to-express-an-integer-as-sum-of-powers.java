class Solution {
     static final  int mod = 1000000007;
    public int numberOfWays(int n, int x) {
        
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=1;i<=n;i++){
            if((int)Math.pow(i,x)<=n){
                list.add((int)Math.pow(i,x));
            }
            else break;
        }
        System.out.println(list);
        int dp[][] = new int[list.size()][n+1];
        for(int r[]:dp){
            Arrays.fill(r,-1);
        }
        return rec(list.size()-1,list,n,dp);
    }
    public static int rec(int index,ArrayList<Integer> list,int target, int[][] dp){
        if(target==0) return 1;
        if(index==0){
            int c =0;
            if(list.get(0)==target) c++;
           // if(target == 0) c++;
            return c;    
            
        }
        if(dp[index][target]!=-1) return dp[index][target];
        int np = rec(index-1,list,target,dp);
        int p = 0;
        if(list.get(index)<=target) p = rec(index-1,list,target-list.get(index),dp);
        return dp[index][target] = (p + np)%mod;
    }
}