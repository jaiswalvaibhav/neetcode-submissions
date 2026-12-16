class Solution {
    public int countSubstrings(String s) {

    /*
        // 1st approach as count is needed: dp
        int n = s.length();
        boolean[][] dp = new boolean[n][n];

        // dp state: dp[i][j] depends s[i]==s[j] and on dp[i+1][j-1]
        // build the dp states ground up and keep counting the palindromes
        // Start from last index of i so that when dp[2][5] needs dp[3][4], then we have the values
        // there is meaning of dp[3][2] so j shouldn'r be <i
        // if  s[i]==s[j] and length of the string i.e. j-i+1 <=2 then set the state as true
        // once dp[i][j] is set to true is calculated, then check max len and update

        int count =0;
        for(int i=n-1;i>=0;i--){
            for(int j=n-1;j>=i;j--){
                if(s.charAt(i)==s.charAt(j)){
                    if(j-i+1>2){
                        dp[i][j]=dp[i+1][j-1];
                    }
                    else{
                        dp[i][j]=true;
                    }
                }
                if(dp[i][j]){
                    count++;
                }

            }
        }
        
        return count;
    */

        // 2nd approach can be expand around center as we need to count individual values
        int n = s.length();
        int count=0;
        for(int i=0; i<n;i++){
            count+=expand(i,i,s);
            count+=expand(i,i+1,s);
        }
        return count;

    }

    private int expand(int i, int j, String s){
        int count =0;
        while(i>=0 && j<=s.length()-1 && s.charAt(i)==s.charAt(j)){
            i--;
            j++;
            count++;
        }

        return count;

    }
}
