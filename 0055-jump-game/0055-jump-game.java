class Solution {
    public boolean canJump(int[] nums) {
        int maxc=0;
        int current=0;
        for(int i=0 ; i<nums.length ; i++)
        {

            
            if(current < i)
            {
                return false;
            }
            current= Math.max(current , i + nums[i]);
            if(current > nums.length-1)
            {
                return true;
            }
            

        }
        return true;
        
    }
}