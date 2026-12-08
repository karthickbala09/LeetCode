class Solution {
    public int[] rearrangeBarcodes(int[] barcodes) {
        if(barcodes.length==1) return barcodes;

        int res[] = new int[barcodes.length];
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int n:barcodes){
            map.put(n,map.getOrDefault(n,0)+1);
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(b[1],a[1]));
        for(int key:map.keySet()){
            pq.add(new int[]{key,map.get(key)});
        }
        int ind=0;
        while(pq.size()>=2){
            int first[] = pq.poll();
            int second[] = pq.poll();
            res[ind++] = first[0];
            res[ind++] = second[0];
            if(--first[1]>0) pq.add(first);
            if(--second[1]>0)pq.add(second);
        }
        if(!pq.isEmpty()){
            int cur[] = pq.poll();
            res[ind++] = cur[0];
        }
       return res;
    }
}