class Solution {

    private boolean dfs(int source , int destination  , ArrayList<Integer>[] graph , boolean[] visited)
    {
        if(source == destination )
        {
            return true ;
        }
        visited[source]=true;
        for(int nbn : graph[source])

        {
            if(visited[nbn] == false)

            {
                if(dfs(nbn , destination , graph , visited) == true)
                {
                    return true;
                }

            }
            
        }
        return false;
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {


        ArrayList<Integer>[] graph = new  ArrayList[n];

        for(int i=0 ; i<n ; i++ )
        {
            graph[i]= new ArrayList<>();

        }
        
        for(int i=0 ; i<edges.length ; i++)
        {
            int a= edges[i][0];
            int b= edges[i][1];

            graph[a].add(b);
            graph[b].add(a);

        }    
        boolean[] visited = new boolean[n];
        if(dfs(source , destination , graph , visited))
        {
            return true;
        }
        return false;

    }
}