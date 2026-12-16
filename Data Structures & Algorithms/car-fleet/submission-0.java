class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        double[][] sortedArray = new double[n][2];
        for(int i=0; i<n;i++){
            sortedArray[i][0]=position[i];
            sortedArray[i][1]=(double) (target-position[i])/speed[i];
        }

        Arrays.sort(sortedArray, (a,b)->Double.compare(a[0],b[0]));

        Deque<Double> stack = new ArrayDeque<>();
        stack.addFirst(sortedArray[n-1][1]);
        for(int i=n-2;i>=0;i--){
            if(stack.peekFirst()<sortedArray[i][1]){
                stack.addFirst(sortedArray[i][1]);
            }
        }

        return stack.size();
    }
}
