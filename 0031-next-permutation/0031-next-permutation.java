class Solution {
    public void nextPermutation(int[] nums) {

        int n =nums.length;
        int index=-1;

        for(int i= n-1 ; i>0 ; i--) // i = n-2
        {
            if(nums[i] > nums[i-1])  // nums[i] last 2  
                                     // nums[i+1] last  nums[ n -2 + 1] = nums[n-1];
            {
                index = i-1;
                break;



            }
        }
        if(index==-1)
        {
            int i=0;
            int j=n-1;
            while(i < j)
            {
                int temp= nums[i];
                nums[i]= nums[j];
                nums[j]= temp;

                i++;
                j--;

            }

        }
        else
        {
            for(int i= n-1 ; i>= index ; i--)
            {
                if(nums[i]> nums[index])
                {
                    int temp= nums[i];
                    nums[i]= nums[index];
                    nums[index]= temp;
                    break;

                }

            }
            int i=index+1;
            int j=n-1;
            while(i < j)
            {
                int temp= nums[i];
                nums[i]= nums[j];
                nums[j]= temp;

                i++;
                j--;

            }


        }
        return ;
        
    }
}
