class Solution {
    public int findPeakElement(int[] nums) {

        int n= nums.length ;
        int i=0 ;
        int j = n-1;
        int p1=0;
        while(i <= j)
        {

            int mid = (i + j) / 2;
            if(( mid==0 || nums[mid-1] < nums[mid]) && (mid==n-1 || nums[mid] > nums[mid+1]) )
            {
                p1=mid;
            }

            if(mid < n-1 && nums[mid] <  nums[mid + 1 ])
            {
                i= mid +1;
                

            }
            else
            {
                j= mid -1;
                
            }

        }
        return p1;
        
    }
}