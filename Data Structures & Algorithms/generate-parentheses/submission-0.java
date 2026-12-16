class Solution {
    char char1 = '(';
    char char2 = ')';

    public List<String> generateParenthesis(int n) {
        StringBuilder curr = new StringBuilder();
        Set<String> tempAns = new HashSet<String>();
        generate(curr, tempAns, 0, 0, n);
        return new ArrayList<>(tempAns);
    }

    private void generate(StringBuilder curr, Set<String> ans, int open, int close, int n){
        //base case
        if(curr.length()==2*n){
            ans.add(curr.toString());
            return;
        }

        //add ( then backtrack
        if(open<n){
            curr.append(char1);
            generate(curr, ans, open+1, close, n);
            curr.setLength(curr.length()-1);
        }

        //add ) after ( then backtrack
        if(close<open){
            curr.append(char2);
            generate(curr, ans, open, close+1, n);
            curr.setLength(curr.length()-1);
        }

    }
}
