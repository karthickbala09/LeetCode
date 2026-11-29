class Solution {
    public int minimumRecolors(String blocks, int k) {
      int left = 0;
      int res = 0;
      int fr  = blocks.length();
      for(int right=0;right<blocks.length();right++){

        if(blocks.charAt(right)=='W'){
            res++;
        }
          
          if(right-left+1>k){
            if(blocks.charAt(left)=='W'){
                res--;
            }
            left++;
          }
          if(right-left+1==k){
              fr = Math.min(fr,res);
          }

      }
      return fr;
    }

}