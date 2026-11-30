class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
      int n = arr.length;
        int prefix[] = new int[n];
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
            prefix[i] = sum;
        }
        
        int sum2 = 0;
        
        // Ovvoru starting index 'leftp'-kum loop run pannanum
        for (int leftp = 0; leftp < n; leftp++) {
            for (int rightp = leftp; rightp < n; rightp++) {
                if ((rightp - leftp + 1) % 2 == 1) {
                    int left = (leftp == 0) ? 0 : prefix[leftp - 1];
                    int right = prefix[rightp]; // Uncommented!
                    
                    sum2 += (right - left);
                }
            }
        }
        return sum2;
    }
}