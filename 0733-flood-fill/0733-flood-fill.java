class Solution { 


    private void dfs(int[][] grid , int i, int j,int oldColor ,  int color)
    {
        
        int n=grid.length;
        if(i<0 || i >= n)
        {
            return ;
        }
        if(j<0 || j >= grid[0].length)
        {
            return ;
        }
        
        if (grid[i][j] != oldColor) {
            return;
        }
        
        grid[i][j] = color;
        
        dfs(grid , i , j+1 ,oldColor , color);
        dfs(grid , i+1 , j , oldColor , color);
        dfs(grid , i , j-1 , oldColor ,color);
        dfs(grid , i-1 , j , oldColor ,color);

    }
    public int[][] floodFill(int[][] grid, int sr, int sc, int color) {
        int count=0;
        int n= grid.length;

        if(grid.length == 0)
        {
            return grid;
        }
        int oldColor = grid[sr][sc];

        
        if (oldColor == color) {
            return grid;
        }
       
        dfs(grid , sr , sc ,oldColor ,  color);
                    
        

        
        return grid;
        
    }
}