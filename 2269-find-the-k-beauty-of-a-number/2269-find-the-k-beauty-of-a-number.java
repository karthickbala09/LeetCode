class Solution {
    public int divisorSubstrings(int num, int k) {
      String s = String.valueOf(num);
      int left = 0;
      int count =0;
      for(int right = 0;right<s.length();right++){
        if((right-left+1)>k){
            left++;
        }
        if(right-left+1 == k){
             int div = Integer.parseInt(s.substring(left,right+1));
             if(div>0){
            if((num%div)==0){
                count++;
            }
             }
        }
      }
      return count;
    }
}