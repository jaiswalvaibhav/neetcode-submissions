class Solution {
    public int rob(int[] nums) {
        // dp[i] max robbery till i i.e. best total till i
        // dp[i] = max(dp[i-1], nums[i]+dp[i-2]);

        // base case dp[0]=nums[0], dp[1]=max(nums[0], nums[1]);

        // Now in this question, the range is circular i.e. first and last houses are connected
        // If 1st is selected, then last can't be. And vice-versa
        // So we solve for both scenarios separately. Coz if we decide greedily that whether 1st should be selected or not, then the it might exclude best plan of robbery
        int n = nums.length;
        
        if(n==1)
            return nums[0];
        if(n==2)
            return Math.max(nums[0], nums[1]);
            
        int[] dp = new int[n];
        

        // Case 1: 1st index is included
        dp[0]=nums[0];
        dp[1]=Math.max(nums[0], nums[1]);
        for(int i=2;i<n-1;i++){
            dp[i] = Math.max(dp[i-1], nums[i]+dp[i-2]);
        }
        int ans1 = dp[n-2];

        // Case 2: 1st is excluded
        Arrays.fill(dp,0);
        // dp[0]=nums[0];
        dp[1]= nums[1];
        // dp[2]= Math.max(nums[1], nums[2]);
        for(int i=2;i<n;i++){
            dp[i] = Math.max(dp[i-1], nums[i]+dp[i-2]);
        }
        int ans2 = dp[n-1];
        return Math.max(ans1, ans2);
    }
}
