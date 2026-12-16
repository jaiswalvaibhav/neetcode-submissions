class Solution {
    public int maxSubArray(int[] nums) {
        // Greedy Approach: keep track of sum till i,
        // next choice depends on sum[i], if it is negative, start fresh, else extend it

        int max =Integer.MIN_VALUE, sum=0;
        for(int n: nums){
            sum+=n;
            if(sum>max)
                max=sum;
            if(sum<0)
                sum=0;
        }

        return max;
    }
}
