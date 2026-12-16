class Solution {
    public int[][] kClosest(int[][] points, int k) {
        
        // PriorityQueue<Integer> pq = new PriorityQueue<>();
        double[][] ans = new double[points.length][3];

        int i=0;
        for(int[] point: points){
            ans[i][0]=(Math.sqrt(point[0]*point[0]+point[1]*point[1]));
            ans[i][1]=point[0];
            ans[i][2]=point[1];
            i++;
        }

        Arrays.sort(ans, (a,b)->Double.compare(a[0],b[0]));

        int[][] res = new int[k][2];
        for(i=0;i<k;i++){
            res[i][0]=(int) ans[i][1];
            res[i][1]=(int) ans[i][2];
        }
        return res;

    }
}
