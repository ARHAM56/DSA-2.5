class Solution {
    public int findMin(int[] nums) {
        
        int j=nums.length;
        int min = Integer.MAX_VALUE;
        for(int i=0 ; i<j ; i++)
        {
            if(min > nums[i])
            {
                min=nums[i];

            }


        }
        return min;
        
        
    }
}