class Solution {
    public int[] vowelStrings(String[] words, int[][] queries) {
        // boolean arr[] = new boolean[words.length];
        // for(int i=0;i<words.length;i++){
        //     String ch = words[i];
        //     if(("aeiou".indexOf(ch.charAt(0))!=-1) && ("aeiou".indexOf(ch.charAt(ch.length()-1))!=-1)){
        //         arr[i] = true;
        //     }
        // }
        // System.out.println(Arrays.toString(arr));
        // int res[] = new int[queries.length];
        // int ind =0;
        // for(int[] a:queries){
        //     int st = a[0];
        //     int end = a[1];
        //     int count = 0;
        //     while(st<=end){
        //         if(arr[st]){
        //             count++;
        //         }
        //         st++;
        //     }
        //     res[ind++] = count;
        // }
        // return res;
        int n = words.length;
        int[] prefix = new int[n + 1];
        String vowels = "aeiou";

        for (int i = 0; i < n; i++) {
            String w = words[i];
            boolean isVowelString = vowels.indexOf(w.charAt(0)) != -1 
                                 && vowels.indexOf(w.charAt(w.length() - 1)) != -1;
            
            prefix[i + 1] = prefix[i] + (isVowelString ? 1 : 0);
        }

        int[] res = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int st = queries[i][0];
            int end = queries[i][1];
            res[i] = prefix[end + 1] - prefix[st];
        }

        return res;
    }
}