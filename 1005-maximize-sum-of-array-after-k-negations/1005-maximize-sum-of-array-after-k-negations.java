class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
      PriorityQueue<Integer> pq = new PriorityQueue<>();
      for(int n:nums) pq.add(n);
      while(k>0){
        pq.add(-1*pq.poll());
        k--;
      }
      int sum = 0;
      while(!pq.isEmpty()){
        sum+=pq.poll();
      }
      return sum;
    }
}