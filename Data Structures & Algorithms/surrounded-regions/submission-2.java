class Solution {
    int l, b;
    int[][] dirs = {{0,1}, {0,-1}, {1,0}, {-1,0}};
    ArrayDeque<int[]> stack;
    public void solve(char[][] board) {
        // traverse thru all the elements of the array and run DFS on all 'O'
        // if any of the DFS element is encountered as border element, then dont mark the 'O's to 'X'
        l = board.length;
        b = board[0].length;
        stack = new ArrayDeque<>();

        for(int i=0;i<l;i++){
            if(board[i][0]=='O'){
                board[i][0]='Y';
                stack.push(new int[]{i,0});
                dfs(board);
            }
            if((board[i][b-1])=='O'){
                board[i][b-1]='Y';
                stack.push(new int[]{i,b-1});
                dfs(board);
            }
        }
        for(int j=0; j<b; j++){
            if(board[0][j]=='O'){
                board[0][j]='Y';
                stack.push(new int[]{0,j});
                dfs(board);
            }
            if((board[l-1][j])=='O'){
                board[l-1][j]='Y';
                stack.push(new int[]{l-1,j});
                dfs(board);
            }
        }
        // for(int i=1; i<l-1;i++){
        //     for(int j=1;j<b-1;j++){
        //         if(board[i][j]=='O'){
        //             board[i][j]='X';
        //             dfs(board, i, j, 'X');
        //         }
        //     }
        // }
        for(int i=0; i<l;i++){
            for(int j=0;j<b;j++){
                if(board[i][j]=='O')
                    board[i][j]='X';
            }
        }

        for(int i=0; i<l;i++){
            for(int j=0;j<b;j++){
                if(board[i][j]=='Y'){
                    board[i][j]='O';
                }
            }
        }
        return;
    }

    private void dfs(char[][] board){
        while(!stack.isEmpty()){
            int[] pop = stack.pop();
            for(int[] dir: dirs){
                int row = pop[0]+dir[0];
                int col = pop[1]+dir[1];
                if(row>=0 && col >=0 && row<l && col<b && board[row][col]=='O'){
                        board[row][col]='Y';
                        stack.push(new int[]{row, col});
                }
            }
        }
    }

}
