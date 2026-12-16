class Solution {

    private int expand(int l, int r, String s){
        while(l>=0 && r<=s.length()-1 && s.charAt(l)==s.charAt(r)){
            l--;
            r++;
        }
        return r-l-1;
    }

    public String longestPalindrome(String s) {

    /*
        // one approach is to expand around the center of each char to find palindrome.
        // The t.c. will be O(n)*O(n)
        // example: "ababd"
        //           01234
        int n = s.length();//5
        int len, maxLen=0, l=0, start=0;
        for(int i=0; i<n;i++){
            // check for odd and even length string
            len = Math.max(expand(i,i,s),expand(i,i+1,s));
            if(maxLen<len){
                maxLen=len;
                start = i - (len-1)/2;
            }
        }
        return s.substring(start,start+maxLen);
    
    */


        // Another approach is dp
        // dp[i] palindromic substring with max length between index i and j; it should be the best answer till this prefix and not a state of a last element
        // How is ith state decided given I should have dp[i+1, j-1] then I see if i, j can be selected or not
        // Ask what do I need to know about the past?” instead of “what did I do in the past?”

        // dp[i][j]= dp[i+1][j-1]+2 if s[i]==s[j]
        
        //base case: dp[i][i]=1;

        int n = s.length();
        boolean[] dp = new boolean[n];

        int maxLen=0, start=0;
        for(int i=n-1;i>=0;i--){
            for(int j=n-1;j>=i;j--){
                if(s.charAt(i)==s.charAt(j)){
                    if(j-i+1>2)
                        dp[j]=dp[j-1];
                    else
                        dp[j]=true;
                }
                else{
                    dp[j]=false;
                }
                if(dp[j] && (j-i+1>maxLen)){
                    start=i;
                    maxLen = j-i+1;
                }
            }
        }

        return s.substring(start, start+maxLen);
    }


}
