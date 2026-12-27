class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] dirs = {{1,0}, {-1,0} , {0,1}, {0,-1}};
        Queue<int[]> q = new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j] == 0){
                q.offer(new int[] {i,j});}
            }
        }
        while(!q.isEmpty()){
            int[] cell = q.poll();
            int i = cell[0];
            int j = cell[1];

            for(int[] dir:dirs){
                int r = i + dir[0];
                int c = j + dir[1];

                if(r < 0 || c < 0 || r >= n || c >= m || grid[r][c] != Integer.MAX_VALUE) continue;

                grid[r][c] = 1 + grid[i][j];

                q.offer(new int[] {r,c});
            }
            
        } 
    }
}
