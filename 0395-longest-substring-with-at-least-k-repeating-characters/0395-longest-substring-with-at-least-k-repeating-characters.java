class Solution {
    public int longestSubstring(String s, int k) {
        int[] freq = new int[26];
        int maxlen = 0;
        for(int targetunique = 1;targetunique<=26;targetunique++){
            Arrays.fill(freq,0);
            int left = 0, right = 0;
            int unique =0,atleastk=0;

            while(right<s.length()){
                int ri = s.charAt(right) - 'a';
                if(freq[ri]==0) unique++;
                freq[ri]++;
                if(freq[ri]==k) atleastk++;
                right++;
                
            while(unique > targetunique){
                int li = s.charAt(left) - 'a';
                if(freq[li]==k) atleastk--;
                freq[li]--;
                if(freq[li]==0) unique--;
                left++;
            }
            
            if(unique==targetunique && atleastk==unique){
                maxlen = Math.max(maxlen,right-left);
            }
            }
        }
        return maxlen;
    }
}