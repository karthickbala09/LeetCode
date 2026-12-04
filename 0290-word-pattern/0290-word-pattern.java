class Solution {
    public boolean wordPattern(String pattern, String s) {
       String[] ar = s.split(" ");
        
        // 1. Lengths must match
        if (pattern.length() != ar.length) {
            return false;
        }
        
        HashMap<Character, String> map = new HashMap<>();
        HashSet<String> usedWords = new HashSet<>(); // Tracks words already mapped to a char
        
        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            String word = ar[i];
            
            if (map.containsKey(c)) {
                if (!map.get(c).equals(word)) {
                    return false;
                }
            } else {
                // 2. Ensure this word isn't already claimed by another character
                if (usedWords.contains(word)) {
                    return false;
                }
                map.put(c, word);
                usedWords.add(word);
            }
        }
        
        return true;
    }
}