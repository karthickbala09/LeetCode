class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int prefix[] = new int[arr.length];
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            prefix[i] = sum;
        }
        int sum2=0;
        for(int lp=0;lp<arr.length;lp++){
            for(int rp=lp;rp<arr.length;rp++){
                if((rp-lp+1)%2!=0){
                    int l = (lp==0)?0:prefix[lp-1];
                    int r = prefix[rp];
                    sum2+=(r-l);
                }
            }
        }
        return sum2;
    }
}