class Solution {
    public boolean isSubsequence(String s, String t) {
        if(s.length()==0) return true;
        if(t.length()==0) return false;
        int left = 0;
        int right = t.length()-1;
        int pointer=0;
        while(left<t.length() && pointer< s.length()){
          if(s.charAt(pointer)==t.charAt(left)){
            pointer++;
          }
          left++;
        }
        return (pointer>=s.length())?true:false;
    }
}