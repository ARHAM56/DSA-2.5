
class Solution {

    private void dfs(char[][] grid, int i, int j) {

        int n = grid.length;
        int m = grid[0].length;

    
        if(i < 0 || i >= n || j < 0 || j >= m) {
            return;
        }

    
        if(grid[i][j] != 'O') {
            return;
        }

        
        grid[i][j] = '#';

        
        dfs(grid, i, j + 1); 
        dfs(grid, i + 1, j); 
        dfs(grid, i, j - 1); 
        dfs(grid, i - 1, j); 
    }

    public void solve(char[][] board) {

        int n = board.length;

        if(n == 0) {
            return;
        }

        int m = board[0].length;


        for(int i = 0; i < n; i++) {

            if(board[i][0] == 'O') {
                dfs(board, i, 0);
            }

            if(board[i][m - 1] == 'O') {
                dfs(board, i, m - 1);
            }
        }

        for(int j = 0; j < m; j++) {

            if(board[0][j] == 'O') {
                dfs(board, 0, j);
            }

            if(board[n - 1][j] == 'O') {
                dfs(board, n - 1, j);
            }
        }

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {

                if(board[i][j] == 'O') {
                    board[i][j] = 'X';
                }

                else if(board[i][j] == '#') {
                    board[i][j] = 'O';
                }
            }
        }
    }
}
