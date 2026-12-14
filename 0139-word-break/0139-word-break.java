class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> set = new HashSet<>(wordDict);
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true; // Base case: empty string

        // i represents length of prefix (1 to s.length())
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                // 0..j-1 valid-ah irunthu AND j..i-1 dict-la iruntha
                if (dp[j] && set.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break; // Oru valid split kidaicha pothum, next i-ku polaam
                }
            }
        }
        return dp[s.length()];
    }
}