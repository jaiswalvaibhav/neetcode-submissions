class Solution {
    public boolean exist(char[][] board, String word) {
        //base case: when the index reaches from 0 to length of the word

        /*
            Iterate thru all the elements of 2d array and find the match of 1st char and store it in the StringBuilder curr, and call recurse method from that element.
            Then create a recurse method,  then add the left element to curr and then call recurse method. Then in next line backtrack to delete last element. Then do the same for top, right, down and backtrack. etc
            Keep marking the elements visited already as "#" so that same value is not visited again.
            Thus, it is like a dfs along with backtracking
        */
        for(int r =0; r<board.length;r++){
            for(int c =0; c< board[0].length; c++){
                if(board[r][c]==word.charAt(0)){
                    if(dfs(board, word, r, c, 0))
                        return true;
                }      
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int r, int c, int index){
        //basecase
        if(index==word.length()){
            return true;
        }
        if(r<0 || c<0 || r>board.length-1 || c>board[0].length-1 || word.charAt(index)!=board[r][c]){
            return false;
        }
        char ch = board[r][c];
        //dfs
        board[r][c]='#';

        boolean check = dfs(board, word, r+1, c, index+1) || dfs(board, word, r, c+1, index+1) || dfs(board, word, r-1, c, index+1) || dfs(board, word, r, c-1, index+1);

        board[r][c]=ch;
        return check;
        
    }
}
