class Solution {
    private void dfs(char[][] grid , int i , int j )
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
        if(grid[i][j]=='0')
        {
            return ;

        }
        grid[i][j]='0';
        dfs(grid , i , j+1);
        dfs(grid , i+1 , j);
        dfs(grid , i , j-1);
        dfs(grid , i-1 , j);

        

    }
    public int numIslands(char[][] grid) {
        int count=0;
        int n= grid.length;

        if(grid.length == 0)
        {
            return 0;
        }

        for(int i=0 ; i< n ; i++)
        {
            for(int j =0 ; j<grid[0].length ; j++)
            {
                if(grid[i][j] =='1')
                {
                    dfs(grid , i , j);
                    count++;
                }

            }
            
        }
        return count;

        




        
    }
}