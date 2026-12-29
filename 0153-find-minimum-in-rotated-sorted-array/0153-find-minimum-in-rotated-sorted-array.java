class Solution {
    public int findMin(int[] nums) {
        int n= nums.length;
        int i=0;
        int j=nums.length-1;
        int p1=Integer.MAX_VALUE;
        
        
        while(i <= j)
        {
            int mid= (i+j)/2;
            
            if( nums[mid] >= nums[i])
            {
                p1=Math.min(p1, nums[i]);
                i=mid +1;
                

            }
            else
            {
                p1=Math.min(p1 , nums[mid]);

                j=mid -1;
                
            }
        }
        return p1;


        
        
    }
}