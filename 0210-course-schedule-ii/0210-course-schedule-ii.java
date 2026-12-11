
class Solution {

    ArrayList<Integer> arr = new ArrayList<>();

    private boolean dfs(ArrayList<Integer>[] graph,
                        boolean[] Visited,
                        HashSet<Integer> path,
                        int i) {

        for (int nbn : graph[i]) {

            if (Visited[nbn] == false) {

                Visited[nbn] = true;
                path.add(nbn);

                if (dfs(graph, Visited, path, nbn)) {
                    return true;
                }

                path.remove(nbn);
            }

            else if (path.contains(nbn)) {
                return true;
            }
        }

        arr.add(i);
        path.remove(i);

        return false;
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {

        int v = numCourses;

        ArrayList<Integer>[] graph = new ArrayList[v];

        for (int i = 0; i < v; i++) {
            graph[i] = new ArrayList<>();
        }

     
        for (int i = 0; i < prerequisites.length; i++) {

            int a = prerequisites[i][0];
            int b = prerequisites[i][1];

            graph[b].add(a);
        }

        boolean[] Visited = new boolean[v];

        for (int i = 0; i < v; i++) {

            if (Visited[i] == false) {

                Visited[i] = true;

                HashSet<Integer> path = new HashSet<>();
                path.add(i);

                if (dfs(graph, Visited, path, i)) {
                    return new int[0];
                }
            }
        }

        Collections.reverse(arr);

        int[] ans = new int[v];

        for (int i = 0; i < v; i++) {
            ans[i] = arr.get(i);
        }

        return ans;
    }
}
