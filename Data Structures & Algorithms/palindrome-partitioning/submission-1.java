class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> curr = new ArrayList<>();
        recurse(0, 0, s, curr, ans);

        return ans;
    }

    private void recurse(int from, int index, String s, List<String> curr, List<List<String>> ans){

        //base case: add to ans
        if(from==s.length()){
            ans.add(new ArrayList<>(curr));
            return;
        }
        // if(index==s.length()-1){
        //     String t = s.substring(from, index+1);
        //     if(isPalindrome(t)){
        //         curr.add(t);
        //         ans.add(new ArrayList<>(curr));
        //         curr.remove(curr.size()-1);
        //     }
        //     return;
        // }
        if(index==s.length()){
            return;
        }

        
        //combine with next
        recurse(from, index+1, s, curr, ans);
        //backtrack

        //partition from next
        String temp = s.substring(from, index+1);
        if(isPalindrome(temp)){
            curr.add(temp);
            recurse(index+1, index+1, s, curr, ans);
            curr.remove(curr.size()-1);
        }
    }

    private boolean isPalindrome(String s){
        int i=0, j=s.length()-1;
        while(i<j){
            if(s.charAt(i++)!=s.charAt(j--)){
                return false;
            }
        }
        return true;
    }
}
