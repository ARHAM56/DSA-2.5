class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        if (nums == null || nums.length == 0) {
            return nums;
        }

        Map<Integer , Integer > hs = new HashMap<>();
        for(int i=0 ; i<n ; i++ )
        {
            if(hs.containsKey(target -nums[i]))
            {
                return new int[]{ hs.get(target - nums[i]) , i };
            }
            hs.put(nums[i] , i);
        }
        return new int[]{-1 , -1};
        
    }
}