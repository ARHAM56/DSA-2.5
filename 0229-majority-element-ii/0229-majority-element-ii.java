class Solution {
    public List<Integer> majorityElement(int[] nums) {

        int n= nums.length;
        int[] arr = new int[n];
        int count1=0;
        int cand1 =0;
        int count2=0;
        int cand2 =0;
        for(int i=0 ; i<n ; i++)
        {
            if(count1==0 && nums[i] != cand2)
            {
                cand1=nums[i];

                
            }
            if(count2==0 && nums[i] != cand1)
            {
                cand2=nums[i];

                
            }
            if(nums[i]==cand1)
            {
                count1++;
            }
            else if(nums[i]==cand2)
            {
                count2++;
            }
            else
            {
                count1--;
                count2--;
            }

            
        }
        count1 = 0;
        count2 = 0;

        for (int num : nums) {
            if (num == cand1) {
                count1++;
            }
            else if (num == cand2) {
                count2++;
            }
        }

        
        List<Integer> ans = new ArrayList<>();

        if (count1 > n / 3) {
            ans.add(cand1);
        }

        if (count2 > n / 3) {
            ans.add(cand2);
        }

        return ans;
        



    
        
    }
}