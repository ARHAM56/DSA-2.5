class Solution {
    public int[][] updateMatrix(int[][] mat) {

        int n= mat.length;
        int m= mat[0].length;
        int[][] matrix= new int[n][m];
        for(int i=0 ; i<n ; i++)
        {
            for(int j=0 ; j< m ; j++)
            {
                if(mat[i][j]==0)
                {
                    matrix[i][j]=0;
                    continue;
                }
                int min=Integer.MAX_VALUE; //0
                for(int k=0 ; k<n ; k++)
                {
                    for(int x=0 ; x<m ; x++ )
                    {
                        if(mat[k][x] == 0)
                        {
                            int dis=Math.abs(i-k) + Math.abs(j-x);
                            min=Math.min(min , dis);


                        }
                        
                    }

                }

                matrix[i][j]=min;
            }
        
        }
        return matrix;
        
    }
}