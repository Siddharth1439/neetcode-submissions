class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        char[][] board = new char[n][n];
        for(char[] c: board) Arrays.fill(c,'.');

        boolean[] col = new boolean[n];
        boolean[] diag1 = new boolean[2*n-1];
        boolean[] diag2 = new boolean[2*n-1];
        dfs(board,res,col,diag1,diag2,0,n);
        return res;
    }
    private void dfs(char[][] board,List<List<String>> res,boolean[] col, boolean[] diag1,boolean[] diag2,int row,int n ){
        if(row == n){
            List<String> list = new ArrayList<>();
            for(char[] c: board){
                list.add(new String(c));

            }
            res.add(list);
            return;
        }
        for(int j=0;j<n;j++){
            int d1 = row - j + n -1;
            int d2 = row + j;
            if(col[j] || diag1[d1] || diag2[d2]) continue;

            board[row][j] = 'Q';
            col[j] = diag1[d1] = diag2[d2] = true;

            dfs(board,res,col,diag1,diag2,row + 1,n);

            board[row][j] = '.';
            col[j] = diag1[d1] = diag2[d2] = false;

        }
    }
}
