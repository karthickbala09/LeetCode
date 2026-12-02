class Solution {
    public boolean isAnagram(String s, String t) {
     int f1[] = new int[26];
     int f2[] = new int[26];
     for(int i=0;i<s.length();i++){
        f1[s.charAt(i)-'a']++;
     }
      for(int i=0;i<t.length();i++){
        f2[t.charAt(i)-'a']++;
     }
     System.out.println(Arrays.toString(f1));
          System.out.println(Arrays.toString(f2));


     return Arrays.equals(f1,f2);
    }
}