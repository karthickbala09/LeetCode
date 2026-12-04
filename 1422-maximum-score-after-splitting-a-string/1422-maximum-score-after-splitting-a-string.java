class Solution {
    public int maxScore(String s) {
        int one = 0;
        int res = 0;
        int zero = 0;
        for(char ch : s.toCharArray()){
            if(ch=='1') one++;
        }
       for (int i = 0; i < s.length()-1; i++) {
    char ch = s.charAt(i);
    if (ch == '0') {
        zero++;
    } else if (ch == '1') {
        one--;
    }
    res = Math.max(res, one + zero);
}
        return res;
    }
}