class Solution {
    public int minCostClimbingStairs(int[] cost) {
        

        //recursion
        // to reach step i, I can come from i-1 or i-2
        // So, cost to reach i = min[(cost to reach i-1 + cost at i-1), (cost to reach i-2 + cost at i-2)]

        // dp[i] is min cost to reach till step i

        // base case dp[0]=cost[0]; and dp[1]=cost[1];
        int n = cost.length;
        int dp1=0, dp2=0;

        for(int i=2;i<=n;i++){
            int temp=Math.min((dp2+cost[i-1]),(dp1+cost[i-2]));
            dp1=dp2;
            dp2=temp;
        }

        return dp2;
    }
}
