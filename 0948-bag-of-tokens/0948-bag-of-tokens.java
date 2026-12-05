class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        int score = 0;
        Arrays.sort(tokens);
         int maxsc = 0;
         int ind = 1;
        for(int i=0;i<tokens.length;i++){
            if(tokens[i]<=power){
                power-=tokens[i];
                score++;
            }
            else if(score>=1){
              score--;
              power += tokens[tokens.length-ind++];
               if(tokens[i]<=power){
                power-=tokens[i];
                score++;
            }
            }
            maxsc = Math.max(maxsc,score);
        }
        return maxsc;
    }
}