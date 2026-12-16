class Solution {
    public List<String> generateParenthesis(int n) {
        StringBuilder curr = new StringBuilder();
        List<String> tempAns = new ArrayList<String>();
        generate(curr, tempAns, 0, 0, n);
        return tempAns;
    }

    private void generate(StringBuilder curr, List<String> ans, int open, int close, int n){
        //base case
        if(curr.length()==2*n){
            ans.add(curr.toString());
            return;
        }

        //add ( then backtrack
        if(open<n){
            curr.append('(');
            generate(curr, ans, open+1, close, n);
            curr.setLength(curr.length()-1);
        }

        //add ) after ( then backtrack
        if(close<open){
            curr.append(')');
            generate(curr, ans, open, close+1, n);
            curr.setLength(curr.length()-1);
        }

    }
}
