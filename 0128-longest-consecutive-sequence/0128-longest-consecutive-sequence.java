class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> hs= new HashSet<>();
        for(int i=0 ; i< nums.length ; i++)
        {
            hs.add(nums[i]);

        }
       
        int maxm=0;
        for(int num : hs)
        {
            if(!hs.contains(num -1))
            {
                int count=1;
                int current = num;
                while(hs.contains(current + 1))
                {
                
                    count++;
                    current++;

                }
                maxm=Math.max(maxm , count );

            }

        }
        return maxm ;
        
    }
}