class Solution {
    private void dfs(char[][] grid,int i,int j,boolean[][] visit){
        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length ||
         visit[i][j] == true || grid[i][j] == '0') return;

         visit[i][j] = true;
         dfs(grid,i+1,j,visit);
         dfs(grid,i-1,j,visit);
         dfs(grid,i,j+1,visit);
         dfs(grid,i,j-1,visit);

    }
    public int numIslands(char[][] grid) {
        int count = 0;
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        for(int i = 0; i < n;i++){
            for(int j=0; j < m ;j++){
                if(!visited[i][j] && grid[i][j] == '1'){
                    dfs(grid,i,j,visited);
                    count++;
                }
            }
        }
        return count;
        
    }
}
