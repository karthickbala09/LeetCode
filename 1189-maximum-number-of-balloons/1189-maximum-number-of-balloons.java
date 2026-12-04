class Solution {
    public int maxNumberOfBalloons(String text) {
        int freq[] = new int[26];
        for(int i=0;i<text.length();i++){
            freq[text.charAt(i)-'a']++;
        }
        int count = 0;
        while(freq['b'-'a']>=1 && freq['a'-'a']>=1 && freq['l'-'a']>=2 && freq['o'-'a']>=2 && freq['n'-'a']>=1){
            count++;
            freq['b'-'a']--;
            freq['a'-'a']--;
            freq['l'-'a']-=2;
            freq['o'-'a']-=2;
            freq['n'-'a']--;

        }
        return count;
    }
}