class Solution {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int n:piles){
            pq.add(n);
        }
        while(k>0){
            int cur = pq.poll();
            int sub = (int)Math.floor(cur/2);
            pq.add(cur-sub);
            k--;
        }
        int sum = 0;
        while(!pq.isEmpty()){
         sum+=pq.poll();
        }
        return sum;

    }
}