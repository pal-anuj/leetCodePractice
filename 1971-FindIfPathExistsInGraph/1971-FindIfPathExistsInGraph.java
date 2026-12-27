// Last updated: 27/12/2026, 12:48:54
class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if(edges.length==0) return true;
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        Queue<Integer> q = new LinkedList<>();
        boolean[] vis = new boolean[n];

        q.offer(source);
        vis[source] = true;

        while (!q.isEmpty()) {

            int u = q.poll();
            for (int v : graph.get(u)) {
                if (v == destination)
                    return true;
                if (!vis[v]) {
                    vis[v] = true;
                    q.offer(v);
                }
            }
        }
        return false;
    }
}