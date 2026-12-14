class Solution {
    private boolean dfs(int[][] graph , int[] color , int i , int index  )
    {
        color[i]=index;
        for(int nbn : graph[i])
        {
            if(color[nbn] == -1)
            {
                if (dfs(graph, color, nbn, 1 - index) == false) {
                    return false;
                }
            }
            else if (color[nbn] == color[i]) {
                return false;
            }
        }
        return true;
    }
    public boolean isBipartite(int[][] graph) {

        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color, -1);

        for (int i = 0; i < n; i++) 
        {
            if(color[i]==-1)
            {
               if( dfs( graph , color , i , 0) == false)
               {
                    return false;
               }

            }

        }
        return true;

        
    }
}