class Solution {
    public int minDominoRotations(int[] tops, int[] bottoms) {
        int tcTop = 0, tcBot = 0; // Rotations to make top or bottom all tt
        int bcTop = 0, bcBot = 0; // Rotations to make top or bottom all bt
        
        int tt = tops[0];
        int bt = bottoms[0];
        boolean istop = true;
        boolean isbot = true;

        for (int i = 0; i < tops.length; i++) {
            if (tops[i] != tt && bottoms[i] != tt) {
                istop = false;
            }
            if (tops[i] != bt && bottoms[i] != bt) {
                isbot = false;
            }
            if (!isbot && !istop) return -1;

            if (istop) {
                if (tops[i] != tt) tcTop++;    // Bring tt to top
                if (bottoms[i] != tt) tcBot++; // Bring tt to bottom
            }
            if (isbot) {
                if (tops[i] != bt) bcTop++;    // Bring bt to top
                if (bottoms[i] != bt) bcBot++; // Bring bt to bottom
            }
        }

        int ans = Integer.MAX_VALUE;
        if (istop) {
            ans = Math.min(ans, Math.min(tcTop, tcBot));
        }
        if (isbot) {
            ans = Math.min(ans, Math.min(bcTop, bcBot));
        }

        return ans;
    }
}