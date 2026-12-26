class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet <Integer> st=new HashSet<>();
        for(int i=0 ; i< nums.length ; i++)
        {
            st.add(nums[i]);
        }
        int ans=0 ;
        for(int x : st)
        {
            if(st.contains(x - 1))
                continue;

            int curr = x;
            int count = 1;

            while(st.contains(curr + 1))
            {
                curr++;
                count++;
            }

            ans = Math.max(ans, count);
        } 
        return ans; 
    }
}