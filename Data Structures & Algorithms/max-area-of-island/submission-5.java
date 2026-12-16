class Solution {
    int r, c;
    int[][] dirs = {{1,0},{-1,0}, {0,1}, {0,-1}};
    boolean[][] visited;
    public int maxAreaOfIsland(int[][] grid) {
        /*
        Find number of connected components by dfs on entire graph
        Then get area max from each new dfs
        */

        r = grid.length;
        c = grid[0].length;
        visited = new boolean[r][c];
        int max =0;
        for(int i=0;i<r;i++){
            for(int j=0; j<c;j++){
                if(!visited[i][j] && grid[i][j]==1){
                    max=Math.max(max, dfs(i,j, grid));
                }
            }
        }

        return max;


    }

    private int dfs(int l, int m, int[][] grid){
        int area=0;
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        stack.push(l*c+m);
        visited[l][m]=true;

        while(!stack.isEmpty()){
            int pop = stack.pop();
            int i=pop/c;
            int j=pop%c;
            area++;
            for(int[] dir:dirs){
                int c1 = i+dir[0];
                int c2 = j+dir[1];
                if(c1<0 || c2<0 || c1>=r || c2>=c || visited[c1][c2] || grid[c1][c2]==0){
                    continue;
                }
                else {// if(grid[c1][c2]==1){
                    stack.push(c1*c+c2);
                    visited[c1][c2]=true;
                }
            }         
        }

        return area;

        // dfs(i-1,j, grid);//up
        // dfs(i+1,j, grid);//down
        // dfs(i,j+1, grid);//right
        // dfs(i,j-1, grid);//left
    }
}
