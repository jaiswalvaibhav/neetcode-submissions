class Solution {
    public int rob(int[] nums) {

        // dp[i] max total robbery from houses 0th till ith house
        // dp[i] decides whether ith house is robbed or not
        // dp[i] = max(dp[i-1], nums[i]+ dp[i-2]);

        // base case: dp[0]=nums[0]; dp[1]=max(nums[0], nums[1]); dp[2]=max(nums[2]+ dp[0], dp[1]);
        int n = nums.length;
        if(n==1){
            return nums[0];
        }
        int[] dp = new int[n];
        dp[0]=nums[0];
        dp[1]=Math.max(nums[0], nums[1]);

        for(int i=2; i<n; i++){
            // if dp[i-1] is more i.e. i isn't picked else i is picked
            dp[i] = Math.max(dp[i-1], nums[i]+ dp[i-2]);
        }

        return dp[n-1];

    }
}
