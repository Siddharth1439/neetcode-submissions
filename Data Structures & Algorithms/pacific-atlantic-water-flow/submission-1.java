class Solution {

    private void dfs(int[][] height,boolean[][] ocean, int row,int col){
        if(row < 0 || col < 0 || row >= ocean.length 
        || col >= ocean[0].length || ocean[row][col]) return;

        ocean[row][col] = true;
        //Right
        if(col+1 < ocean[0].length && height[row][col] <= height[row][col+1]){
            dfs(height,ocean,row,col+1);
        }
        //Down
        if(row+1 < ocean.length && height[row][col] <= height[row+1][col]){
            dfs(height,ocean,row+1,col);
        }
        //Left
         if(col-1 >= 0 && height[row][col] <= height[row][col-1]){
            dfs(height,ocean,row,col-1);
        }
        //UP
         if(row-1 >= 0 && height[row][col] <= height[row-1][col]){
            dfs(height,ocean,row-1,col);
        }
    }
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> list = new ArrayList<>();
        int n = heights.length;
        int m = heights[0].length;
        boolean[][] pacific = new boolean[n][m];
        boolean[][] atlantic = new boolean[n][m];


        for(int i=0;i<m;i++){ // 00 , 01, 02, 03, 04, 05 // pacific
            dfs(heights,pacific,0,i);
        }
        for(int i=0; i < n;i++){ // 00 , 10 , 20, 30, 40,50 // pacific
            dfs(heights,pacific,i , 0);
        }
        for(int i=0 ; i< m; i++){ // 30 , 31 ,32, 33, 34, 35 // atlantic // n-1
            dfs(heights,atlantic,n-1,i);
        }
        for(int i=0;i< n;i++){
            dfs(heights, atlantic , i , m-1);
        }

        for(int i=0;i<n;i++){
            for(int j = 0 ; j< m ;j++){
                if(pacific[i][j] && atlantic[i][j]){
                    list.add(Arrays.asList(i,j));
                }
            }
        }
        return list;
    }
}
