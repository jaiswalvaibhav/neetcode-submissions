class Solution {
    int rows, cols;
    public int orangesRotting(int[][] grid) {
        // BFS from rotten bananas and for avoiding bactracking same node, dont visit rotten nodes.
        // But what if there are more than one rotten bananas? Where node do I then start from?
        // Put all the rotten bananas in q and then process the neighbors of each one, one by one
        // count the min time by counting each level till the q is empty
        // Then check the entire array is there is any fresh banana, or if there are no bananas then return -1
        rows = grid.length;
        cols = grid[0].length;
        ArrayDeque<Integer> q = new ArrayDeque<>();

        int count=0;
        for(int i=0; i<rows;i++){
            for(int j =0; j<cols; j++){
                if(grid[i][j]==2){
                    q.add(i*cols+j);
                    count++;
                }
                else if(grid[i][j]==1){
                    count++;
                }
            }
        }
        if(count==0) // no bananas in the grid
            return 0;

        int[][] dirs = {{1,0}, {-1,0}, {0,1}, {0,-1}};

        // BFS level by level
        int ans=0;
        while(!q.isEmpty()){
            int len = q.size();
            ans++;
            for(int i=0;i<len;i++){
                int poll = q.remove();
                count--;
                int r = poll/cols;
                int c = poll%cols;
                for(int[] dir: dirs){
                    int row = r+dir[0];
                    int col = c+dir[1];
                    if(row>=0 && col>=0 && row<rows && col<cols && grid[row][col]==1){
                        q.add(row*cols+col);
                        grid[row][col]=2;
                    }
                }
            }
        }

        if(count!=0)
            return -1;
        
        return ans-1;
    }
}
