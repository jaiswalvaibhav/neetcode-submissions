class Solution {
    public boolean isPalindrome(String s) {
        int i=0, j = s.length()-1;
        while(i<j){
            while(i<j && !isAlphaNumeric(s.charAt(i))){
                i++;
            }
            while(i<j && !isAlphaNumeric(s.charAt(j))){
                j--;
            }

            if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))) {
                return false;
            }
            else{
                i++;
                j--;
            }
                
        }

        return true;
        
    }

    private boolean isAlphaNumeric(char ch){
        return ((ch >= '0' && ch <= '9') || (ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z'));
    }
}
