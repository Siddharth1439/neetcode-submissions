class Solution {
    private int dfs(int[][] grid, int i ,int j, boolean[][] visit ,int area){
        if( i<0 || j < 0 || i >= grid.length || j >= grid[0].length 
        || visit[i][j] || grid[i][j] == 0) return 0;
        visit[i][j] = true;
        return 1 +
        dfs(grid,i+1,j,visit,area) +
        dfs(grid,i-1,j,visit,area) +
        dfs(grid,i,j-1,visit,area) +
        dfs(grid,i,j+1,visit,area);
        

        
    }
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        int maxArea = 0;
        int area = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(!visited[i][j] && grid[i][j] == 1){
                    int a = dfs(grid,i,j,visited,0);
                    maxArea = Math.max(maxArea,a);
                }
            }
        }
        return maxArea;
    }
}
