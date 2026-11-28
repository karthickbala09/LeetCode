class Solution {
    public int trap(int[] height) {
    int lmax =0;
    int rmax =0;
    int i=0;
    int j=height.length-1;
    int res=0;
    while(i<j){
        if(height[i]<height[j]){
            if(height[i]>=lmax){
                lmax = height[i];
            }
            else{
                res += lmax - height[i];
            }
            i++;
        }
        else{
            if(height[j]>=rmax){
                rmax = height[j];
            }
            else{
                res+=rmax-height[j];
            }
            j--;
        }
    }
    return res;
    }
}