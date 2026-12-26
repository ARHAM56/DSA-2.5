class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> st = new HashSet<>();
        for(int i=0 ; i< nums.length ; i++)
        {
            st.add(nums[i]);

        }
        
        int maxm=0;
        
        for(int num : st)
        {
            if(!st.contains(num-1))
            {
                int count =1;
                int current= num;
                while(st.contains(current + 1))
                {
                    count++;
                    current++;
                }
                maxm= Math.max(count , maxm);

            }
            
        }
        return maxm;
        
    }
}