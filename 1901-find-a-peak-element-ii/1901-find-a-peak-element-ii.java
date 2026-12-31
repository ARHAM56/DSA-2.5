class Solution {
    private int maxmm(int[][] nums , int n  , int m , int mid )
    {
        int maxm=Integer.MIN_VALUE;
        int index=0;
        for(int i=0 ; i<n ; i++)
        {

            if(nums[i][mid] > maxm)
            {
                maxm=Math.max(maxm , nums[i][mid]);
                index=i;
            }
        }
        return index;
    }
    public int[] findPeakGrid(int[][] nums) {
        int n= nums.length ;
        int m= nums[0].length;
        int i=0 ;
        int j=m-1;
        while(i<=j)
        {
            int mid=(i+j)/2;
            int maxrowindex=maxmm(nums , n , m , mid);
            int left=0;
            int right=0;
            if(mid-1 >= 0)
            {
                left=nums[maxrowindex][mid-1];

            }
            else
            {
                left=-1;
            }
            if(mid+1 < m)
            {
                right=nums[maxrowindex][mid+1];

            }
            else
            {
                right=-1;

            }
            if(nums[maxrowindex][mid] > left && nums[maxrowindex][mid] > right)
            {
                return new int[]{maxrowindex ,mid };
            }
            else if(nums[maxrowindex][mid] < left)
            {
                j=mid-1;
            }
            else
            {
                i=mid+1;
            }

        }
        return new int[]{-1, -1};

        
    }
}