class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes,(a,b)->Integer.compare(b[1],a[1]));
       
        int res = 0;
        for(int[] ar:boxTypes){
            int no = ar[0];
            int unit = ar[1];
            if(no<=truckSize){
                truckSize-=no;
                res+=(no*unit);
            }
            else{
                res+=(truckSize*unit);
                break;
            }
        }
        return res;
        
    }
}