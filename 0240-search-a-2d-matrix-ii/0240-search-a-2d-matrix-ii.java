class Solution {
    public boolean searchMatrix(int[][] nums, int target) {
        int n=nums.length;
        int m= nums[0].length;
        for(int i=0 ; i< n ; i++)
        {
            int j=0;
            int k=m-1;
            while(j<=k)
            {
                int mid= (j+k)/2;

                if(nums[i][mid] == target)
                {
                    return true;
                }
                if(nums[i][mid] < target )
                {
                    j=mid+1;

                }
                else
                {
                    k=mid-1;
                }
            }
            
        }
        return false;
        
    }
}