class Solution {
    public String reorganizeString(String s) {
        int freq[] = new int[26];
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(b[1],a[1]));
        for(int i=0;i<26;i++){
            if(freq[i]>=1)
            pq.add( new int[]{i+'a',freq[i]});
        }
        StringBuilder sb = new StringBuilder();
        while(pq.size()>=2){
            int first[] = pq.poll();
            int second[] = pq.poll();
            char fc = (char) first[0];
            char sc = (char) second[0];
            sb.append(fc);
            sb.append(sc);
            int ff = first[1];
            int sf = second[1];
            ff--;
            sf--;
            if(ff>0)
            pq.add(new int[]{first[0],ff});
            if(sf>0)
            pq.add(new int[]{second[0],sf});
        }
        while(!pq.isEmpty()){
            int last[] = pq.poll();
            if(last[1]>1) return "";
            sb.append((char)last[0]);
        }
        return sb.toString();
    }
}