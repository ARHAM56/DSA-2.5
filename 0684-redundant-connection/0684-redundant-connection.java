class Solution { 

    private boolean dfs(int a , int b , HashSet<Integer> path , ArrayList<Integer> [] graph )
    {
        if(a==b)
        {
            return true;

        }
        path.add(a);
        for(int x : graph[a])
        {
            if(!path.contains(x))
            {
                if (dfs( x , b , path, graph)) {
                    return true;
                }
            }
        }


        return false;


    }
    public int[] findRedundantConnection(int[][] edges) {
        int n=edges.length;
    
        
        ArrayList<Integer> [] graph = new ArrayList[n+1];
        for(int i=0 ; i<= n ; i++)
        {
            graph[i] = new ArrayList<>();
        }
        

        for(int i=0 ; i<n ; i++)
        {
            int a=edges[i][0];
            int b=edges[i][1];
            HashSet<Integer> path = new HashSet<>();
            if(dfs(a , b , path , graph ))
            {
                return edges[i];
            }

            graph[a].add(b);
            graph[b].add(a);



        }
        return new int[0];
        
        
    }
}