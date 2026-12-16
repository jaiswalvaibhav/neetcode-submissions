class Solution {
    public int climbStairs(int n) {
        int[] dp = new int[n+1];
        return(recurse(dp, n));
    }

    private int recurse(int[] dp, int n){

        if(n<=2)
            return n;
        if(dp[n]!=0)
            return dp[n];

        dp[n]= recurse(dp,n-1)+recurse(dp,n-2);

        return dp[n];
    }
}
