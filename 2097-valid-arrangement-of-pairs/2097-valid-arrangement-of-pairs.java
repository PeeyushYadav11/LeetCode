
class Solution {
    List<Integer> path = new ArrayList<>();
    Map<Integer, List<Integer>> graph = new HashMap<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> degree = new HashMap<>();

        // Build graph and calculate degrees
        for (int[] pair : pairs) {
            graph.computeIfAbsent(pair[0], k -> new ArrayList<>()).add(pair[1]);

            degree.put(pair[0], degree.getOrDefault(pair[0], 0) + 1);
            degree.put(pair[1], degree.getOrDefault(pair[1], 0) - 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // DFS
        dfs(start);

        // Reverse path
        Collections.reverse(path);

        // Convert path into pairs
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }

    void dfs(int node) {

        List<Integer> neighbours = graph.get(node);

        while (neighbours != null && !neighbours.isEmpty()) {

            int next = neighbours.remove(neighbours.size() - 1);

            dfs(next);
        }

        path.add(node);
    }
}
