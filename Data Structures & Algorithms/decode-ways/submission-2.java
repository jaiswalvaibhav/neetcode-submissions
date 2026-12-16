class Solution {
    public int numDecodings(String s) {
        if(s.charAt(0)=='0')
            return 0;

        // HashMap<Character, Integer> map = new HashMap<>();
        // int i=1;
        // for(char c = 'A'; c<='Z'; c++){
        //     map.put(c, i);
        //     i++;
        // }

        int n = s.length();
        int[] dp = new int[n+1];
        dp[0]=1;
        dp[1]=1;
        for(int i=2; i<=n; i++){
            // does the new number add a fixed number or combine with the previous digit
            // 12672090

            if(s.charAt(i-1)=='0'){
                // becomes valid i.e. 10, 2010, 10, 
                if(s.charAt(i-2)-'0'==1 || s.charAt(i-2)-'0'==2){
                    dp[i]=dp[i-2];
                }
                else{// becomes obselete
                    return 0;
                }

            }
            else if(s.charAt(i-2)=='0'){
                dp[i]=dp[i-1];
            }
            // fixed number e.g 12 and then 7. So, dp[i-1] was = 2 as 1,2 and 12; 7 makes it: 1,2,7 and 12,7
            // So, no change in the count
            else if((s.charAt(i-2)-'0'==2 && s.charAt(i-1)-'0'>6) || s.charAt(i-2)-'0'>2){
                dp[i]=dp[i-1];
            }
            else{ // char at i combines with the previous digit
                // example after 12, 2 comes i.e. dp[i-1] was 1,2 and 12 now it is 1,2,2; 12, 2; 1,22
                dp[i]=dp[i-1]+dp[i-2];

            }
        }
        return dp[n];
    }
}
