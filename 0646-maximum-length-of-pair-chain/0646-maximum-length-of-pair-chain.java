class Solution {
    public int findLongestChain(int[][] pairs) {
        int res = 1;
        Arrays.sort(pairs,(a,b)->Integer.compare(a[1],b[1]));
        int b = pairs[0][1];
        for(int i=1;i<pairs.length;i++){
            int c = pairs[i][0];
            if(b<c){
                res++;
                b =pairs[i][1];
            }
        }
        return res;
    }
}