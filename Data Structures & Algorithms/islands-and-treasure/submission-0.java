class Solution {

    int[][] dirs = {{-1,0},{1,0}, {0,1}, {0,-1}};
    public void islandsAndTreasure(int[][] grid) {
        // 1st thought navigate through all the zeroes using DFS 
        // Thus, DFS will give a rank to each land as it goes deeper
        // Then 2nd zero will start and give the rank to its neighbors, and if it is already visited, it assigns the min value
        // But this way, there is no control or limit on the number of times a cell is visited, hence the T.C. will > O(mn)
        // It will find the solution but might not be optimal

        // Thus, we try to find an approach which visits each cell only once
        // Here, multi-source BFS comes into picture. All zeroes are inputed into the queue and then they are processed one by one
        // Processing each zero goes into the depth of 1 and adds the distance 1 in its neighbors, and then adds all the 1 distance neighbors to q
        // Then 2nd zero is processed and 1 distance neighbors are marked and they are added to q
        // And each time, we firstly check if the neighbor is already processed or not. If yes, then it already has the min distance assigned. Coz current assignment of distance would be higher.
        // Like this, by processing each distance (0, 1, 2...) until the q is processed
        // The cells which are not reachable remain with same 2^31-1 value; //2147483647

        int r= grid.length;
        int c = grid[0].length;
        ArrayDeque<Integer> q = new ArrayDeque<>();
        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                if(grid[i][j]==0)
                    q.offer(i*c+j);
            }
        }

        boolean[][] visited = new boolean[r][c];
        while(!q.isEmpty()){
            int poll = q.poll();
            int i=poll/c;
            int j=poll%c;
            for(int[] dir:dirs){
                int l = i+dir[0];
                int m = j+dir[1];
                if(l<0 || m<0 || l>=r || m>=c || visited[l][m] || grid[l][m]==-1 || grid[l][m]==0){
                    continue;
                }
                else{
                    grid[l][m]=grid[i][j]+1;
                    q.add(l*c+m);
                    visited[l][m]=true;
                }
            }
        }
    }
}
