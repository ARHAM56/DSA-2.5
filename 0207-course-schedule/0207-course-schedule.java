
class Solution {

    boolean isCycle = false;

    private void dfs(ArrayList<Integer>[] graph,
                     boolean[] Visited,
                     HashSet<Integer> path,
                     int i) {

        for (int nbn : graph[i]) {

            if (Visited[nbn] == false) {

                Visited[nbn] = true;
                path.add(nbn);

                dfs(graph, Visited, path, nbn);

                path.remove(nbn);
            }
            else if (path.contains(nbn)) {

                isCycle = true;
                return;
            }

            if (isCycle) return;
        }
    }

    public boolean canFinish(int numCourses, int[][] prerequisites) {

        int v = numCourses;

        ArrayList<Integer>[] graph = new ArrayList[v];

        for (int i = 0; i < v; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < prerequisites.length; i++) {

            int a = prerequisites[i][0];
            int b = prerequisites[i][1];

            graph[a].add(b);
        }

        HashSet<Integer> path = new HashSet<>();

        boolean[] Visited = new boolean[v];

        for (int i = 0; i < v; i++) {

            if (Visited[i] == false) {

                Visited[i] = true;
                path.add(i);

                dfs(graph, Visited, path, i);

                path.remove(i);

                if (isCycle) return false;
            }
        }

        return true;
    }
}
