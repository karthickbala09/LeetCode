class Solution {
    public String strWithout3a3b(int a, int b) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((aa, bb) -> Integer.compare(bb[1], aa[1]));
        
        // Fix 1: Count > 0 iruntha mattum add pannunga
        if (a > 0) pq.add(new int[]{'a', a});
        if (b > 0) pq.add(new int[]{'b', b});
        
        StringBuilder sb = new StringBuilder();
        
        while (pq.size() >= 2) {
            int[] first = pq.poll();
            int[] sec = pq.poll();
            
            char ch1 = (char) first[0];
            if (first[1] >= 2) {
                sb.append(ch1).append(ch1);
                first[1] -= 2;
            } else {
                sb.append(ch1);
                first[1]--;
            }
            
            // Fix 2: sec-ah separator-ah 1 character mattum podunga 
            // (or first-oda remaining freq-ah vida sec adhigama iruntha 2 podalam)
            char ch2 = (char) sec[0];
            if (sec[1] >= 2 && sec[1] > first[1]) {
                sb.append(ch2).append(ch2);
                sec[1] -= 2;
            } else {
                sb.append(ch2);
                sec[1]--;
            }
            
            if (first[1] > 0) pq.add(first);
            if (sec[1] > 0) pq.add(sec);
        }
        
        if (!pq.isEmpty()) {
            int[] cur = pq.poll();
            while (cur[1]-- > 0) {
                sb.append((char) cur[0]);
            }
        }
        
        return sb.toString();
    }
}