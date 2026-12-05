class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int gass=0;
        int costt=0;
        int n = gas.length;
        int m = cost.length;
        for(int i=0 ; i< n ; i++)
        {
            gass= gass + gas[i];


        }
        for(int i=0 ; i<m ; i++ )
        {
            costt= costt + cost[i];

        } 
        if(gass - costt < 0)
        {
            return -1;

        }
        int costsum=0;
        int start=0;
        
        
        for(int i=0 ; i<n ; i++)
        {
            costsum+=gas[i] - cost[i];
            if(costsum < 0)
            {
                start=i+1;
                costsum=0;
            }

            
        }
        return start;

        
    }
}