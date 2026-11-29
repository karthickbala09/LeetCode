class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int sum=0;
        int res = 0;
        for(int i=0;i<k;i++){
            sum+=cardPoints[i];
        }
        res = sum;
        int j = cardPoints.length-1;
        for(int i=k-1;i>=0;i--){
              sum-=cardPoints[i];
              sum+=cardPoints[j];
              res = Math.max(res,sum);
              j--;
        }
        return res;
    }
}