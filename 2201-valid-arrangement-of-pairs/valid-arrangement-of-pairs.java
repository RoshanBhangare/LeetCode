import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> outMinusIn = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0], v = p[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            outMinusIn.put(u, outMinusIn.getOrDefault(u, 0) + 1);
            outMinusIn.put(v, outMinusIn.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : outMinusIn.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }

        List<Integer> order = new ArrayList<>();
        dfs(start, adj, order);
        Collections.reverse(order);

        int[][] result = new int[pairs.length][2];
        for (int i = 0; i < order.size() - 1; i++) {
            result[i][0] = order.get(i);
            result[i][1] = order.get(i + 1);
        }
        return result;
    }

    private void dfs(int u, Map<Integer, Deque<Integer>> adj, List<Integer> order) {
        Deque<Integer> neighbors = adj.get(u);
        while (neighbors != null && !neighbors.isEmpty()) {
            int v = neighbors.pollFirst();
            dfs(v, adj, order);
        }
        order.add(u);
    }
}