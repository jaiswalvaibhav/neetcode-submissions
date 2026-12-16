class Solution {
    public int[][] kClosest(int[][] points, int k) {
        
        // PriorityQueue<Integer> pq = new PriorityQueue<>();
        int[][] ans = new int[points.length][3];

        int i=0;
        for(int[] point: points){
            ans[i][0]=(point[0]*point[0]+point[1]*point[1]);
            ans[i][1]=point[0];
            ans[i][2]=point[1];
            i++;
        }

        Arrays.sort(ans, (a,b)->Integer.compare(a[0],b[0]));

        int[][] res = new int[k][2];
        for(i=0;i<k;i++){
            res[i][0]=ans[i][1];
            res[i][1]=ans[i][2];
        }
        return res;

    }
}
