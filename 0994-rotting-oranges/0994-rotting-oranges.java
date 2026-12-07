class Solution {

    private void dfs( int[][] grid , int i , int j , int min)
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
        if(grid[i][j]== 0)
        {
            return ;

        }
        if(grid[i][j] > 1 && grid[i][j] < min)
        {
            return ;
        }
        grid[i][j]=min;
        dfs(grid , i , j+1 , min + 1);
        dfs(grid , i+1 , j , min + 1);
        dfs(grid , i , j-1 , min + 1);
        dfs(grid , i-1 , j , min + 1);
    }
    public int orangesRotting(int[][] grid) {
        int min=2;
        int n= grid.length;

        if(grid.length == 0)
        {
            return -1;
        }
        for(int i=0 ; i< n ; i++)
        {
            for(int j =0 ; j<grid[0].length ; j++)
            {
                if(grid[i][j] == 2)
                {
                    dfs(grid , i , j , min);
                    
                }

            }
            
        }
        for(int i=0 ; i< n ; i++)
        {
            for(int j=0 ; j<grid[0].length ; j++ )

            {
                if(grid[i][j]==1)
                {
                    return -1;
                }

                min= Math.max(grid[i][j] , min);

            } 

        }           
        return min-2;

        
    }
}