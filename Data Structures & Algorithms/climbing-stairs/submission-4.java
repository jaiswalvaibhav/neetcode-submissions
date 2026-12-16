class Solution {
    public int climbStairs(int n) {
        if(n<=2)
            return n;

        int dp1=1, dp2=2;
        for(int i=3;i<=n;i++){
            int temp = dp1+dp2;
            dp1=dp2;
            dp2=temp;
        }
        return dp2;
    }
}
