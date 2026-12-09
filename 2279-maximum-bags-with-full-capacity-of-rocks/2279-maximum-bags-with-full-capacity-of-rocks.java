class Solution {
    public int maximumBags(int[] capacity, int[] rocks, int additionalRocks) {
        int i=0;
        int need[] = new int[rocks.length];
        while(i<rocks.length){
            int nee = capacity[i] - rocks[i];
            need[i] = nee;
            i++;
        }
        Arrays.sort(need);
        int j = 0;
        while(j<need.length && additionalRocks >0){
            if(additionalRocks<need[j]) break;
            additionalRocks-=need[j];
            j++;
        }
        return j;
    }
}