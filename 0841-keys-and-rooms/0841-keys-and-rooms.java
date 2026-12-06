class Solution {
    private void dfs(List<List<Integer>> rooms , int i  , int[] visited )
    {
        visited[i]=1;
        for(int room : rooms.get(i))
        {
            if(visited[room]==0)
            {
                dfs(rooms , room , visited );

            }
            

        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n= rooms.size();        
        int[] visited = new int[n];
        
        dfs(rooms , 0 , visited );

        for(int i=0 ; i< n ; i++)
        {
            if(visited[i]==0)
            {
                return false;
            }
        }
        return true;
        
    }
}