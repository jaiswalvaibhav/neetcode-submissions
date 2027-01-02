class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] prevCostFromSrc = new int[n];
        int[] currCostFromSrc = new int[n];
        for(int i=0; i<n;i++){
            prevCostFromSrc[i]=Integer.MAX_VALUE;
        }
        // mark src's cost as 0 then start calculating cost to reach airport i using Bellman ford algo; This algo finds the distance (from source) of v vertices in v-1 iteration

        // k stops means k+1 edges or k+2 vertices, so k+1 iterations as each iteration adds at most 1 edge
        prevCostFromSrc[src]=0;


        for(int i=0;i<=k;i++){
            currCostFromSrc = Arrays.copyOf(prevCostFromSrc, n);
            for(int[] f: flights){
                int from = f[0];
                int to = f[1];
                int cost = f[2];
                if(prevCostFromSrc[from]!=Integer.MAX_VALUE && prevCostFromSrc[from]+cost<currCostFromSrc[to]){
                    currCostFromSrc[to]=prevCostFromSrc[from]+cost;
                }
            }
            prevCostFromSrc= currCostFromSrc;
        }

        return (currCostFromSrc[dst]==Integer.MAX_VALUE)? -1:currCostFromSrc[dst];
    }
}
