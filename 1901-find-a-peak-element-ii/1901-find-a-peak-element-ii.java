
class Solution {
    public int[] findPeakGrid(int[][] nums) {

        int n = nums.length;
        int m = nums[0].length;

        // Only one row
        if(n == 1)
        {
            for(int j = 0; j < m; j++)
            {
                if((j == 0 || nums[0][j-1] < nums[0][j]) &&
                   (j == m-1 || nums[0][j+1] < nums[0][j]))
                {
                    return new int[]{0,j};
                }
            }
        }

        // Only one column
        if(m == 1)
        {
            for(int i = 0; i < n; i++)
            {
                if((i == 0 || nums[i-1][0] < nums[i][0]) &&
                   (i == n-1 || nums[i+1][0] < nums[i][0]))
                {
                    return new int[]{i,0};
                }
            }
        }

        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < m; j++)
            {
                if(i == 0 && j == 0)
                {
                    if(nums[i+1][j] < nums[i][j] &&
                       nums[i][j+1] < nums[i][j])
                        return new int[]{i,j};
                }
                else if(i == 0 && j == m-1)
                {
                    if(nums[i+1][j] < nums[i][j] &&
                       nums[i][j-1] < nums[i][j])
                        return new int[]{i,j};
                }
                else if(i == n-1 && j == 0)
                {
                    if(nums[i-1][j] < nums[i][j] &&
                       nums[i][j+1] < nums[i][j])
                        return new int[]{i,j};
                }
                else if(i == n-1 && j == m-1)
                {
                    if(nums[i-1][j] < nums[i][j] &&
                       nums[i][j-1] < nums[i][j])
                        return new int[]{i,j};
                }
                else if(i == 0)
                {
                    if(nums[i+1][j] < nums[i][j] &&
                       nums[i][j-1] < nums[i][j] &&
                       nums[i][j+1] < nums[i][j])
                        return new int[]{i,j};
                }
                else if(j == 0)
                {
                    if(nums[i-1][j] < nums[i][j] &&
                       nums[i+1][j] < nums[i][j] &&
                       nums[i][j+1] < nums[i][j])
                        return new int[]{i,j};
                }
                else if(j == m-1)
                {
                    if(nums[i-1][j] < nums[i][j] &&
                       nums[i+1][j] < nums[i][j] &&
                       nums[i][j-1] < nums[i][j])
                        return new int[]{i,j};
                }
                else if(i == n-1)
                {
                    if(nums[i-1][j] < nums[i][j] &&
                       nums[i][j-1] < nums[i][j] &&
                       nums[i][j+1] < nums[i][j])
                        return new int[]{i,j};
                }
                else
                {
                    if(nums[i-1][j] < nums[i][j] &&
                       nums[i+1][j] < nums[i][j] &&
                       nums[i][j-1] < nums[i][j] &&
                       nums[i][j+1] < nums[i][j])
                        return new int[]{i,j};
                }
            }
        }

        return new int[]{-1,-1};
    }
}
