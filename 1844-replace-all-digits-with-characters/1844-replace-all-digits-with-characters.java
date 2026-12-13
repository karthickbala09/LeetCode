class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(i%2==0){
                sb.append(s.charAt(i));
            }
            else{
                int a = (int)s.charAt(i-1);
                int b = s.charAt(i)-'0';
                sb.append((char)(a+b));
            }
        }
        return sb.toString();
    }
}