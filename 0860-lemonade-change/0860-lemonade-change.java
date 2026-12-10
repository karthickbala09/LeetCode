class Solution {
    public boolean lemonadeChange(int[] bills) {
        int fc=0,tc=0,twc=0;
        for(int n:bills){
           if(n==5){
            fc++;
           }
           else if(n==10 && fc>=1){
            tc++;
            fc--;
           }
           else if(n==20 && fc>=1 && tc>=1){
            twc++;
            fc--;
            tc--;
           }
           else if(n==20 && fc>=3){
            twc++;
            fc-=3;
           }
           else{
            return false;
           }
        
        }
        return true;
    }
}