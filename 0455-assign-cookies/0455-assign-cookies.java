class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int j=0;
        int i=0;
        int count = 0;
        Arrays.sort(g);
        Arrays.sort(s);
        while(j<s.length && i<g.length){
            if(s[j]<g[i]){
                j++;
            }else{
                count++;
                i++;
                j++;
            }
            
        }
        return count;
    }
}