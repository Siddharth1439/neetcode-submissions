class Solution {
    public int orangesRotting(int[][] grid) {
        int[][] dirs = {{-1,0} , {1,0} , {0,1} , {0, -1}};
        int n = grid.length;
        int m = grid[0].length;
        int fresh = 0;
        Queue<int[]> q = new LinkedList<>();
        int time = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j] == 2){
                    q.offer(new int[] {i,j});
                }
                if(grid[i][j] == 1) fresh++;
            }
        }
        while(!q.isEmpty() && fresh > 0){
            int size = q.size();
            for(int k=0;k<size;k++){
            int[] cell = q.poll();
            int i = cell[0];
            int j = cell[1];
            

            for(int[] dir:dirs){
                int r = i + dir[0];
                int c = j + dir[1];
                

                if(r < 0 || c < 0 || r >= n || c >= m ||
                grid[r][c] != 1) continue; 

                grid[r][c] = 2;
                fresh--;
                q.offer(new int[] {r,c});
            }
            }time++;
        }
        if(fresh == 0) return time;
        else return -1;

    }
}
