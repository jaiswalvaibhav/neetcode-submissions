class Solution {
    public int[] countBits(int n) {
        /*
        0 --> 0
        1 --> 1
        2 --> 10
        3 --> 11
        4 --> 100
        5 --> 101
        6 --> 110
        7 --> 111
        8 --> 1000
        9 --> 1001

        Observe that adding 1 bit to 2 (10) makes it 4 (100) and adding 1 to it makes it 5 (101)
        Similarly, adding 1 bit to 3 (11) makes it 6 (110) and adding 1 to it makes it 7 (111)

        Other way to look at it is given i, if we remove the last set bit, we get the parent
        So, count of set bits = Set bits after removing last bit of i +  1 (if last bit of i is set)
        */

        int[] dp = new int[n+1];
        dp[0]=0;
        
        for(int i = 1; i<=n; i++){
            dp[i]= dp[i>>1]+ (i&1);
        }

        return dp;

    }
}
