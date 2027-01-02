class Solution {
    public int secondHighest(String s) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                int v  = ch-'0';
                 if (v > largest) {
                secondLargest = largest;
                largest = v;
            }
            else if (v > secondLargest && v != largest) {
                secondLargest = v;
            }

            }
        }
        return secondLargest==Integer.MIN_VALUE?-1:secondLargest;
    }
}