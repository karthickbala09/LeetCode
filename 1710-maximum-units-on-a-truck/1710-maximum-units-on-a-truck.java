class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes,(a,b) -> Integer.compare(a[1],b[1]));
        int res = 0;
        for(int i=boxTypes.length-1;i>=0;i--){
            int bs = boxTypes[i][0];
            int unit = boxTypes[i][1];
            if(bs<=truckSize){
                res += (bs*unit);
                truckSize-=bs;
            }
            else{
                res += truckSize * unit;
                break;
            }
        }
        return res;
    }
}