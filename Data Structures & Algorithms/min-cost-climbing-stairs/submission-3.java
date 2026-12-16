class Solution {
    public int minCostClimbingStairs(int[] cost) {
        

        //recursion
        // to reach step i, I can come from i-1 or i-2
        // So, cost to reach i = min[(cost to reach i-1 + cost at i-1), (cost to reach i-2 + cost at i-2)]

        // dp[i] is min cost to reach till step i

        // base case dp[0]=cost[0]; and dp[1]=cost[1];
        int n = cost.length;
        if(n==1)
            return cost[0];
        if(n==2)
            return Math.min(cost[0],cost[1]);
        int[] dp = new int[n];
        dp[0]=0;
        dp[1]=0;

        for(int i=2;i<n;i++){
            dp[i]=Math.min((dp[i-1]+cost[i-1]),(dp[i-2]+cost[i-2]));
        }

        return Math.min(cost[n-1]+ dp[n-1], cost[n-2]+dp[n-2]);
    }
}
