class Solution {
    public String longestPalindrome(String s) {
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

        // Another approach is dp
        // dp[i] palindromic substring with max length till index i; it should be the best answer till this prefix and not a state of a last element
        // How is ith state decided given I have dp[i-1] i.e. Think in decisions at the current element, not in links to earlier ones;
        // Ask what do I need to know about the past?” instead of “what did I do in the past?”

    }

    private int expand(int l, int r, String s){
        while(l>=0 && r<=s.length()-1 && s.charAt(l)==s.charAt(r)){
            l--;
            r++;
        }
        return r-l-1;
    }
}
