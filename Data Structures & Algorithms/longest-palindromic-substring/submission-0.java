class Solution {
    public String longestPalindrome(String s) {
        // one approach is to expand around the center of each char to find palindrome.
        // The t.c. will be O(n)*O(n)
        // example: "ababd"
        //           01234
        int n = s.length();//5
        int ansl=0, ansr=0, len=0, l, r;
        for(int i=0; i<n;i++){
            // check for odd length string
            l=i;
            r=i;
            while(l-1>=0 && r+1<=n-1 && s.charAt(l-1)==s.charAt(r+1)){
                l--;
                r++;
            }
            if(l>=0 && r<=n-1 && len<r-l+1){
                len=r-l+1;
                ansl=l;
                ansr=r;
            }

            // check for even length string
            l=i;
            r=i+1;
            while(l>=0 && r<=n-1 && s.charAt(l)==s.charAt(r)){
                l--;
                r++;
            }
            l++;
            r--;
            if(l>=0 && r<=n-1 && len<r-l+1){
                len=r-l+1;
                ansl=l;
                ansr=r;
            }
        }
        return s.substring(ansl,ansr+1);

        // Another approach is dp
        // dp[i] palindromic substring with max length till index i; it should be the best answer till this prefix and not a state of a last element
        // How is ith state decided given I have dp[i-1] i.e. Think in decisions at the current element, not in links to earlier ones;
        // Ask what do I need to know about the past?” instead of “what did I do in the past?”

    }
}
