class Solution {
    public boolean canMakeSubsequence(String s, String t) {
       int n = s.length(), m = t.length();
        if (n > m) return false;

        // pref[i] = t[0...i] varaikkum s-oda left-la irundhu evlo chars match aagudhu
        int[] pref = new int[m];
        int j = 0;
        for (int i = 0; i < m; i++) {
            if (j < n && s.charAt(j) == t.charAt(i)) {
                j++;
            }
            pref[i] = j;
        }
        if (j == n) return true; // 0 replacements needed

        // suff[i] = t[i...m-1] varaikkum s-oda right-la irundhu evlo chars match aagudhu
        int[] suff = new int[m];
        int k = n - 1;
        for (int i = m - 1; i >= 0; i--) {
            if (k >= 0 && s.charAt(k) == t.charAt(i)) {
                k--;
            }
            suff[i] = n - 1 - k;
        }

        // Try matching the 1 replaced character at every index i of t
        for (int i = 0; i < m; i++) {
            int leftMatched = (i == 0) ? 0 : pref[i - 1];
            int rightMatched = (i == m - 1) ? 0 : suff[i + 1];
            
            // leftMatched + 1 (replaced char at t[i]) + rightMatched >= n
            if (leftMatched + 1 + rightMatched >= n) {
                return true;
            }
        }

        return false;

    }
}